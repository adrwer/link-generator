package com.decode.ecommerce.link_generator.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.decode.ecommerce.link_generator.model.ExecutePaymentRequest;
import com.decode.ecommerce.link_generator.model.PaymentApiResponse;
import com.decode.ecommerce.link_generator.model.PaymentLinkRequest;
import com.decode.ecommerce.link_generator.model.PaymentLinkResponse;
import com.decode.ecommerce.link_generator.service.PaymentLinkService;

@RestController
@RequestMapping("/payment")
public class PaymentLinkController {

    private final PaymentLinkService paymentLinkService;

    public PaymentLinkController(PaymentLinkService paymentLinkService) {
        this.paymentLinkService = paymentLinkService;
    }

    @PostMapping("/generate-link")
    public PaymentLinkResponse generateLink(@RequestBody PaymentLinkRequest request) {
        return paymentLinkService.generatePaymentLink(request);
    }

    @PostMapping("/execute/{token}")
    public PaymentApiResponse executePayment(
            @PathVariable String token,
            @RequestBody ExecutePaymentRequest request) {
        return paymentLinkService.executePayment(token, request.getPhoneNumber());
    }
}
