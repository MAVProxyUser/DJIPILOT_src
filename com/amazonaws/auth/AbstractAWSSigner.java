package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.internal.SdkDigestInputStream;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.util.Date;
import java.util.Map;

public abstract class AbstractAWSSigner implements Signer {
    private static final int BUFFER_SIZE_MULTIPLIER;
    private static final int DEFAULT_BUFFER_SIZE;
    public static final String EMPTY_STRING_SHA256_HEX;
    private static final ThreadLocal SHA256_MESSAGE_DIGEST;
    private static final int TIME_MILLISEC;

    static {
    }

    protected abstract void addSessionCredentials(Request arg1, AWSSessionCredentials arg2);

    private static byte[] doHash(String s) {
    }

    protected byte[] getBinaryRequestPayload(Request request0) {
        if(HttpUtils.usePayloadForQueryParameters(request0)) {
            String s = HttpUtils.encodeParameters(request0);
            return s == null ? new byte[0] : s.getBytes(StringUtils.UTF8);
        }
        return this.getBinaryRequestPayloadWithoutQueryParams(request0);
    }

    protected InputStream getBinaryRequestPayloadStream(Request request0) {
        if(HttpUtils.usePayloadForQueryParameters(request0)) {
            String s = HttpUtils.encodeParameters(request0);
            return s == null ? new ByteArrayInputStream(new byte[0]) : new ByteArrayInputStream(s.getBytes(StringUtils.UTF8));
        }
        return this.getBinaryRequestPayloadStreamWithoutQueryParams(request0);
    }

    protected InputStream getBinaryRequestPayloadStreamWithoutQueryParams(Request request0) {
    }

    protected byte[] getBinaryRequestPayloadWithoutQueryParams(Request request0) {
    }

    protected String getCanonicalizedEndpoint(URI uRI0) {
    }

    protected String getCanonicalizedQueryString(Request request0) {
    }

    protected String getCanonicalizedQueryString(Map map0) {
    }

    protected String getCanonicalizedResourcePath(String s) {
    }

    protected String getCanonicalizedResourcePath(String s, boolean z) {
    }

    private static MessageDigest getMessageDigestInstance() {
    }

    protected String getRequestPayload(Request request0) {
        return this.newString(this.getBinaryRequestPayload(request0));
    }

    protected String getRequestPayloadWithoutQueryParams(Request request0) {
        return this.newString(this.getBinaryRequestPayloadWithoutQueryParams(request0));
    }

    protected Date getSignatureDate(int v) {
    }

    protected int getTimeOffset(Request request0) {
    }

    protected byte[] hash(InputStream inputStream0) {
        try {
            SdkDigestInputStream sdkDigestInputStream0 = new SdkDigestInputStream(inputStream0, AbstractAWSSigner.getMessageDigestInstance());
            while(sdkDigestInputStream0.read(new byte[0x400]) > -1) {
            }
            return sdkDigestInputStream0.getMessageDigest().digest();
        }
        catch(Exception exception0) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + exception0.getMessage(), exception0);
        }
    }

    public byte[] hash(String s) {
        return AbstractAWSSigner.doHash(s);
    }

    public byte[] hash(byte[] arr_b) {
    }

    protected String newString(byte[] arr_b) {
    }

    protected AWSCredentials sanitizeCredentials(AWSCredentials aWSCredentials0) {
    }

    public byte[] sign(String s, byte[] arr_b, SigningAlgorithm signingAlgorithm0) {
    }

    protected byte[] sign(byte[] arr_b, byte[] arr_b1, SigningAlgorithm signingAlgorithm0) {
    }

    protected String signAndBase64Encode(String s, String s1, SigningAlgorithm signingAlgorithm0) {
        return this.signAndBase64Encode(s.getBytes(StringUtils.UTF8), s1, signingAlgorithm0);
    }

    protected String signAndBase64Encode(byte[] arr_b, String s, SigningAlgorithm signingAlgorithm0) {
    }

    final class com.amazonaws.auth.AbstractAWSSigner.1 extends ThreadLocal {
        @Override
        protected Object initialValue() {
        }

        protected MessageDigest initialValue() {
        }
    }

}

