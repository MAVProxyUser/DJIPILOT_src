package com.amazonaws.services.s3.internal;

public interface ServerSideEncryptionResult {
    String getSSEAlgorithm();

    String getSSECustomerAlgorithm();

    String getSSECustomerKeyMd5();

    void setSSEAlgorithm(String arg1);

    void setSSECustomerAlgorithm(String arg1);

    void setSSECustomerKeyMd5(String arg1);
}

