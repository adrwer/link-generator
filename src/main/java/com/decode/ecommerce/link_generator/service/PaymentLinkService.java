package com.decode.ecommerce.link_generator.service;

import com.decode.ecommerce.link_generator.model.PaymentApiResponse;
import com.decode.ecommerce.link_generator.model.PaymentLinkRequest;
import com.decode.ecommerce.link_generator.model.PaymentLinkResponse;

public interface PaymentLinkService {

    PaymentLinkResponse generatePaymentLink(PaymentLinkRequest request);

    PaymentApiResponse executePayment(String token, String phoneNumber);
}
