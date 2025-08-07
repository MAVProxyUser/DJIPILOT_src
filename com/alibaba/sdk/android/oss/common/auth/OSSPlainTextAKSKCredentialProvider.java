package com.alibaba.sdk.android.oss.common.auth;

public class OSSPlainTextAKSKCredentialProvider implements OSSCredentialProvider {
    private String accessKeyId;
    private String bnf;

    public OSSPlainTextAKSKCredentialProvider(String s, String s1) {
        this.setAccessKeyId(s.trim());
        this.Llllllllllll(s1.trim());
    }

    public void Llllllllllll(String s) {
        this.bnf = s;
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public void setAccessKeyId(String s) {
    }

    @Override  // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public OSSFederationToken xA() {
    }

    public String xG() {
    }
}

