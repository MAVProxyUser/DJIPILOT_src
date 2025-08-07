package com.amazonaws.auth;

import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.util.AwsHostNameUtils;
import java.net.URI;
import java.util.Date;

public class AWS4Signer extends AbstractAWSSigner implements Presigner, RegionAwareSigner, ServiceAwareSigner {
    public static class HeaderSigningResult {
        private final String dateTime;
        private final byte[] kSigning;
        private final String scope;
        private final byte[] signature;

        public HeaderSigningResult(String s, String s1, byte[] arr_b, byte[] arr_b1) {
        }

        public String getDateTime() {
        }

        public byte[] getKSigning() {
            byte[] arr_b = new byte[this.kSigning.length];
            System.arraycopy(this.kSigning, 0, arr_b, 0, this.kSigning.length);
            return arr_b;
        }

        public String getScope() {
        }

        public byte[] getSignature() {
        }
    }

    protected static final String ALGORITHM;
    private static final String DATE_PATTERN;
    private static final long MAX_EXPIRATION_TIME_IN_SECONDS;
    private static final long MILLISEC;
    protected static final String TERMINATOR;
    private static final String TIME_PATTERN;
    protected boolean doubleUrlEncode;
    protected static final Log log;
    protected Date overriddenDate;
    protected String regionName;
    protected String serviceName;

    static {
    }

    public AWS4Signer() {
    }

    public AWS4Signer(boolean z) {
        this.doubleUrlEncode = z;
    }

    protected void addHostHeader(Request request0) {
    }

    @Override  // com.amazonaws.auth.AbstractAWSSigner
    protected void addSessionCredentials(Request request0, AWSSessionCredentials aWSSessionCredentials0) {
    }

    protected String calculateContentHash(Request request0) {
    }

    protected String calculateContentHashPresign(Request request0) {
    }

    protected final HeaderSigningResult computeSignature(Request request0, String s, String s1, String s2, String s3, AWSCredentials aWSCredentials0) {
    }

    protected String extractRegionName(URI uRI0) {
    }

    protected String extractServiceName(URI uRI0) {
        String s = this.serviceName;
        return s == null ? AwsHostNameUtils.parseServiceName(uRI0) : s;
    }

    protected String getCanonicalRequest(Request request0, String s) {
    }

    protected String getCanonicalizedHeaderString(Request request0) {
    }

    protected final long getDateFromRequest(Request request0) {
    }

    protected final String getDateStamp(long v) {
    }

    protected String getScope(Request request0, String s) {
    }

    protected String getSignedHeadersString(Request request0) {
    }

    protected String getStringToSign(String s, String s1, String s2, String s3) {
    }

    protected final String getTimeStamp(long v) {
    }

    boolean needsSign(String s) {
    }

    void overrideDate(Date date0) {
    }

    @Override  // com.amazonaws.auth.Presigner
    public void presignRequest(Request request0, AWSCredentials aWSCredentials0, Date date0) {
    }

    protected void processRequestPayload(Request request0, HeaderSigningResult aWS4Signer$HeaderSigningResult0) {
    }

    @Override  // com.amazonaws.auth.RegionAwareSigner
    public void setRegionName(String s) {
        this.regionName = s;
    }

    @Override  // com.amazonaws.auth.ServiceAwareSigner
    public void setServiceName(String s) {
        this.serviceName = s;
    }

    @Override  // com.amazonaws.auth.Signer
    public void sign(Request request0, AWSCredentials aWSCredentials0) {
    }
}

