package com.amazonaws.services.s3.internal;

import com.amazonaws.Request;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.AbstractAWSSigner;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.HttpUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class S3Signer extends AbstractAWSSigner {
    private final Set additionalQueryParamsToSign;
    private final String httpVerb;
    private static final Log log;
    private final String resourcePath;

    static {
        S3Signer.log = LogFactory.getLog(S3Signer.class);
    }

    public S3Signer() {
    }

    public S3Signer(String s, String s1) {
    }

    public S3Signer(String s, String s1, Collection collection0) {
        if(s1 != null) {
            this.httpVerb = s;
            this.resourcePath = s1;
            this.additionalQueryParamsToSign = collection0 == null ? null : Collections.unmodifiableSet(new HashSet(collection0));
            return;
        }
        throw new IllegalArgumentException("Parameter resourcePath is empty");
    }

    @Override  // com.amazonaws.auth.AbstractAWSSigner
    public void addSessionCredentials(Request request0, AWSSessionCredentials aWSSessionCredentials0) {
    }

    @Override  // com.amazonaws.auth.Signer
    public void sign(Request request0, AWSCredentials aWSCredentials0) {
    }

    void sign(Request request0, AWSCredentials aWSCredentials0, Date date0) {
        if(this.resourcePath != null) {
            if(aWSCredentials0 != null && aWSCredentials0.getAWSSecretKey() != null) {
                AWSCredentials aWSCredentials1 = this.sanitizeCredentials(aWSCredentials0);
                if((aWSCredentials1 instanceof AWSSessionCredentials)) {
                    this.addSessionCredentials(request0, ((AWSSessionCredentials)aWSCredentials1));
                }
                String s = HttpUtils.appendUri(request0.getEndpoint().getPath(), this.resourcePath, true);
                Date date1 = this.getSignatureDate(this.getTimeOffset(request0));
                if(date0 == null) {
                    date0 = date1;
                }
                request0.addHeader("Date", ServiceUtils.formatRfc822Date(date0));
                String s1 = RestUtils.makeS3CanonicalString(this.httpVerb, s, request0, null, this.additionalQueryParamsToSign);
                S3Signer.log.debug("Calculated string to sign:\n\"" + s1 + "\"");
                String s2 = super.signAndBase64Encode(s1, aWSCredentials1.getAWSSecretKey(), SigningAlgorithm.HmacSHA1);
                request0.addHeader("Authorization", "AWS " + aWSCredentials1.getAWSAccessKeyId() + ":" + s2);
                return;
            }
            S3Signer.log.debug("Canonical string will not be signed, as no AWS Secret Key was provided");
            return;
        }
        throw new UnsupportedOperationException("Cannot sign a request using a dummy S3Signer instance with no resource path");
    }
}

