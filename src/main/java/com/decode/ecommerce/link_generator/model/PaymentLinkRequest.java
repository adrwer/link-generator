package com.decode.ecommerce.link_generator.model;

public class PaymentLinkRequest {

    private String sellerAddress;
    private String productId;
    private String productName;
    private String agentId;
    private String amount;   // KES amount e.g. "10"
    private String partyB;  // Merchant till/paybill e.g. "779006"

    public String getSellerAddress() { return sellerAddress; }
    public void setSellerAddress(String sellerAddress) { this.sellerAddress = sellerAddress; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getAgentId() { return agentId; }
    public void setAgentId(String agentId) { this.agentId = agentId; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getPartyB() { return partyB; }
    public void setPartyB(String partyB) { this.partyB = partyB; }
}
