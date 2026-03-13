package com.decode.ecommerce.link_generator.model;

public class PaymentLinkResponse {

    private String token;
    private String paymentLink;
    private String productId;
    private String productName;
    private String amount;
    private String partyB;
    private String expiresAt;

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getPaymentLink() { return paymentLink; }
    public void setPaymentLink(String paymentLink) { this.paymentLink = paymentLink; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getPartyB() { return partyB; }
    public void setPartyB(String partyB) { this.partyB = partyB; }

    public String getExpiresAt() { return expiresAt; }
    public void setExpiresAt(String expiresAt) { this.expiresAt = expiresAt; }
}
