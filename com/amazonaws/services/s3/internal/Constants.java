package com.amazonaws.services.s3.internal;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.AmazonS3Client;

public class Constants {
    public static final int BUCKET_ACCESS_FORBIDDEN_STATUS_CODE;
    public static final int BUCKET_REDIRECT_STATUS_CODE;
    public static final String DEFAULT_ENCODING;
    public static final int DEFAULT_STREAM_BUFFER_SIZE;
    public static final int FAILED_PRECONDITION_STATUS_CODE;
    public static final long GB;
    public static final String HMAC_SHA1_ALGORITHM;
    public static final int KB;
    public static final String LOCAL_TESTING_ENDPOINT;
    public static final String LOCAL_TESTING_FLAG_NAME;
    public static final int MAXIMUM_UPLOAD_PARTS;
    public static final int MB;
    public static final int NO_SUCH_BUCKET_STATUS_CODE;
    public static final String NULL_VERSION_ID;
    public static final String REQUESTER_PAYS;
    public static final String S3_ACCELERATE_DUALSTACK_HOSTNAME;
    public static final String S3_ACCELERATE_HOSTNAME;
    public static final String S3_DUALSTACK_QUALIFIER;
    public static final String S3_ENDPOINT_PREFIX;
    public static final String S3_EXTERNAL_1_HOSTNAME;
    public static final String S3_HOSTNAME;
    public static final String S3_SERVICE_DISPLAY_NAME;
    public static final String SSE_AWS_KMS_ENCRYPTION_SCHEME;
    public static final String URL_ENCODING;
    public static final String XML_NAMESPACE;
    private static Log log;

    static {
        Constants.log = LogFactory.getLog(AmazonS3Client.class);
        Constants.SSE_AWS_KMS_ENCRYPTION_SCHEME = "aws:kms";
    }

    public static Integer getS3StreamBufferSize() {
    }

    public static int getStreamBufferSize() {
    }
}

