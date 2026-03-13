package com.decode.ecommerce.link_generator.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.decode.ecommerce.link_generator.config.MpesaConfig;
import com.decode.ecommerce.link_generator.model.MpesaStkPushRequest;
import com.decode.ecommerce.link_generator.model.MpesaStkPushResponse;
import com.decode.ecommerce.link_generator.model.PaymentApiResponse;
import com.decode.ecommerce.link_generator.model.PaymentLinkData;
import com.decode.ecommerce.link_generator.model.PaymentLinkRequest;
import com.decode.ecommerce.link_generator.model.PaymentLinkResponse;
import com.decode.ecommerce.link_generator.service.PaymentLinkService;

@Service
public class PaymentLinkServiceImpl implements PaymentLinkService {

    private static final int LINK_EXPIRY_HOURS = 24;

    private final MpesaConfig mpesaConfig;
    private final RestTemplate restTemplate;

    private final ConcurrentHashMap<String, PaymentLinkData> linkStore = new ConcurrentHashMap<>();

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    public PaymentLinkServiceImpl(MpesaConfig mpesaConfig, RestTemplate restTemplate) {
        this.mpesaConfig = mpesaConfig;
        this.restTemplate = restTemplate;
    }

    @Override
    public PaymentLinkResponse generatePaymentLink(PaymentLinkRequest request) {
        String token = UUID.randomUUID().toString();
        LocalDateTime expiresAt = LocalDateTime.now().plusHours(LINK_EXPIRY_HOURS);

        PaymentLinkData data = new PaymentLinkData();
        data.setToken(token);
        data.setSellerAddress(request.getSellerAddress());
        data.setProductId(request.getProductId());
        data.setProductName(request.getProductName());
        data.setAgentId(request.getAgentId());
        data.setAmount(request.getAmount());
        data.setPartyB(request.getPartyB());
        data.setExpiresAt(expiresAt);
        data.setUsed(false);

        linkStore.put(token, data);

        PaymentLinkResponse response = new PaymentLinkResponse();
        response.setToken(token);
        response.setPaymentLink(baseUrl + "/payment/execute/" + token);
        response.setProductId(request.getProductId());
        response.setProductName(request.getProductName());
        response.setAmount(request.getAmount());
        response.setPartyB(request.getPartyB());
        response.setExpiresAt(expiresAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return response;
    }

    @Override
    public PaymentApiResponse executePayment(String token, String phoneNumber) {
        PaymentApiResponse response = new PaymentApiResponse();

        PaymentLinkData data = linkStore.get(token);

        if (data == null) {
            response.setStatus(404);
            response.setMessage("Payment link not found");
            return response;
        }

        if (data.isUsed()) {
            response.setStatus(400);
            response.setMessage("Payment link has already been used");
            return response;
        }

        if (LocalDateTime.now().isAfter(data.getExpiresAt())) {
            response.setStatus(400);
            response.setMessage("Payment link has expired");
            return response;
        }

        try {
            // Build M-Pesa STK push request
            MpesaStkPushRequest stkRequest = new MpesaStkPushRequest();
            stkRequest.setSourceApp(mpesaConfig.getSourceApp());
            stkRequest.setAmount(data.getAmount());
            stkRequest.setPhoneNumber(phoneNumber);
            stkRequest.setPartyB(data.getPartyB());
            stkRequest.setQuoteId(data.getProductId());
            stkRequest.setTransactionType(mpesaConfig.getTransactionType());
            stkRequest.setMerchantRequestID(UUID.randomUUID().toString());

            // Build headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Accept", MediaType.APPLICATION_JSON_VALUE);
            headers.set("x-source-system", mpesaConfig.getSourceSystem());
            headers.set("x-source-msisdn", mpesaConfig.getSourceMsisdn());
            headers.set("x-conversation-correlationID", UUID.randomUUID().toString());

            HttpEntity<MpesaStkPushRequest> entity = new HttpEntity<>(stkRequest, headers);

            MpesaStkPushResponse mpesaResponse = restTemplate.postForObject(
                    mpesaConfig.getBaseUrl(),
                    entity,
                    MpesaStkPushResponse.class);

            if (mpesaResponse == null || mpesaResponse.getBody() == null) {
                response.setStatus(502);
                response.setMessage("No response from M-Pesa API");
                return response;
            }

            if (!"0".equals(mpesaResponse.getBody().getResponseCode())) {
                response.setStatus(400);
                response.setMessage("M-Pesa STK push failed: " + mpesaResponse.getBody().getResponseDescription());
                return response;
            }

            data.setUsed(true);

            response.setStatus(200);
            response.setMessage(mpesaResponse.getBody().getCustomerMessage());
            response.setBody(mpesaResponse.getBody());

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
            response.setMessage("Payment failed: " + e.getMessage());
        }

        return response;
    }
}
