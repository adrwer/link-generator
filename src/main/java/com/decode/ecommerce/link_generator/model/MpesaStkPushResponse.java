package com.decode.ecommerce.link_generator.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MpesaStkPushResponse {

    private MpesaResponseHeader header;
    private MpesaResponseBody body;

    public MpesaResponseHeader getHeader() { return header; }
    public void setHeader(MpesaResponseHeader header) { this.header = header; }

    public MpesaResponseBody getBody() { return body; }
    public void setBody(MpesaResponseBody body) { this.body = body; }

    public static class MpesaResponseHeader {
        private int responseCode;
        private String responseMessage;
        private String customerMessage;
        private String timestamp;

        public int getResponseCode() { return responseCode; }
        public void setResponseCode(int responseCode) { this.responseCode = responseCode; }

        public String getResponseMessage() { return responseMessage; }
        public void setResponseMessage(String responseMessage) { this.responseMessage = responseMessage; }

        public String getCustomerMessage() { return customerMessage; }
        public void setCustomerMessage(String customerMessage) { this.customerMessage = customerMessage; }

        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }

    public static class MpesaResponseBody {

        @JsonProperty("MerchantRequestID")
        private String merchantRequestID;

        @JsonProperty("CheckoutRequestID")
        private String checkoutRequestID;

        @JsonProperty("ResponseCode")
        private String responseCode;

        @JsonProperty("ResponseDescription")
        private String responseDescription;

        @JsonProperty("CustomerMessage")
        private String customerMessage;

        public String getMerchantRequestID() { return merchantRequestID; }
        public void setMerchantRequestID(String merchantRequestID) { this.merchantRequestID = merchantRequestID; }

        public String getCheckoutRequestID() { return checkoutRequestID; }
        public void setCheckoutRequestID(String checkoutRequestID) { this.checkoutRequestID = checkoutRequestID; }

        public String getResponseCode() { return responseCode; }
        public void setResponseCode(String responseCode) { this.responseCode = responseCode; }

        public String getResponseDescription() { return responseDescription; }
        public void setResponseDescription(String responseDescription) { this.responseDescription = responseDescription; }

        public String getCustomerMessage() { return customerMessage; }
        public void setCustomerMessage(String customerMessage) { this.customerMessage = customerMessage; }
    }
}
