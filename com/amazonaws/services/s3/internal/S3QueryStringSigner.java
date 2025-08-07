package com.amazonaws.services.s3.internal;

import com.amazonaws.Request;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.AbstractAWSSigner;
import java.util.Date;

public class S3QueryStringSigner extends AbstractAWSSigner {
    private static final Long TIME_TO_SECONDS;
    private final Date expiration;
    private final String httpVerb;
    private final String resourcePath;

    static {
    }

    public S3QueryStringSigner(String s, String s1, Date date0) {
    }

    @Override  // com.amazonaws.auth.AbstractAWSSigner
    public void addSessionCredentials(Request request0, AWSSessionCredentials aWSSessionCredentials0) {
    }

    @Override  // com.amazonaws.auth.Signer
    public void sign(Request request0, AWSCredentials aWSCredentials0) {
    }
}

