package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetRequestPaymentConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private RequestPaymentConfiguration configuration;

    public SetRequestPaymentConfigurationRequest(String s, RequestPaymentConfiguration requestPaymentConfiguration0) {
    }

    public String getBucketName() {
    }

    public RequestPaymentConfiguration getConfiguration() {
        return this.configuration;
    }

    public void setBucketName(String s) {
    }

    public void setConfiguration(RequestPaymentConfiguration requestPaymentConfiguration0) {
    }
}

