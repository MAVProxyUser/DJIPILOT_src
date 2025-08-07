package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;

public abstract class AbstractSSEHandler extends AbstractHandler implements ServerSideEncryptionResult {
    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final String getSSEAlgorithm() {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final String getSSECustomerAlgorithm() {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final String getSSECustomerKeyMd5() {
        ServerSideEncryptionResult serverSideEncryptionResult0 = this.sseResult();
        return serverSideEncryptionResult0 == null ? null : serverSideEncryptionResult0.getSSECustomerKeyMd5();
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final void setSSEAlgorithm(String s) {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerAlgorithm(String s) {
        ServerSideEncryptionResult serverSideEncryptionResult0 = this.sseResult();
        if(serverSideEncryptionResult0 != null) {
            serverSideEncryptionResult0.setSSECustomerAlgorithm(s);
        }
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerKeyMd5(String s) {
    }

    protected abstract ServerSideEncryptionResult sseResult();
}

