package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.ClientException;

public abstract class OSSFederationCredentialProvider implements OSSCredentialProvider {
    private volatile OSSFederationToken bna;

    @Override  // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public abstract OSSFederationToken xA() throws ClientException;

    public OSSFederationToken xB() throws ClientException {
    }

    public OSSFederationToken xC() {
    }
}

