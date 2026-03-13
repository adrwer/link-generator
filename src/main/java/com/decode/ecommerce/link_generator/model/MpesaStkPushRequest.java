package com.decode.ecommerce.link_generator.model;

public class MpesaStkPushRequest {

    private String sourceApp;
    private String amount;
    private String phoneNumber;
    private String partyB;
    private String quoteId;
    private String transactionType;
    private String merchantRequestID;

    public String getSourceApp() { return sourceApp; }
    public void setSourceApp(String sourceApp) { this.sourceApp = sourceApp; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getPartyB() { return partyB; }
    public void setPartyB(String partyB) { this.partyB = partyB; }

    public String getQuoteId() { return quoteId; }
    public void setQuoteId(String quoteId) { this.quoteId = quoteId; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public String getMerchantRequestID() { return merchantRequestID; }
    public void setMerchantRequestID(String merchantRequestID) { this.merchantRequestID = merchantRequestID; }
}
