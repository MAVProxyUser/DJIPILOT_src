package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.Credentials;
import com.amazonaws.util.StringUtils;

class CredentialsStaxMarshaller {
    private static CredentialsStaxMarshaller instance;

    public static CredentialsStaxMarshaller getInstance() {
    }

    public void marshall(Credentials credentials0, Request request0, String s) {
        if(credentials0.getAccessKeyId() != null) {
            request0.addParameter(s + "AccessKeyId", StringUtils.fromString(credentials0.getAccessKeyId()));
        }
        if(credentials0.getSecretAccessKey() != null) {
            request0.addParameter(s + "SecretAccessKey", StringUtils.fromString(credentials0.getSecretAccessKey()));
        }
        if(credentials0.getSessionToken() != null) {
            request0.addParameter(s + "SessionToken", StringUtils.fromString(credentials0.getSessionToken()));
        }
        if(credentials0.getExpiration() != null) {
            request0.addParameter(s + "Expiration", StringUtils.fromDate(credentials0.getExpiration()));
        }
    }
}

