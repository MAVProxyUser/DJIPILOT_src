package com.amazonaws.retry;

import com.amazonaws.AmazonServiceException;

public class RetryUtils {
    public static boolean isClockSkewError(AmazonServiceException amazonServiceException0) {
        if(amazonServiceException0 == null) {
            return false;
        }
        String s = amazonServiceException0.getErrorCode();
        return ("RequestTimeTooSkewed".equals(s)) || ("RequestExpired".equals(s)) || ("InvalidSignatureException".equals(s)) || ("SignatureDoesNotMatch".equals(s));
    }

    public static boolean isInterrupted(Throwable throwable0) {
    }

    public static boolean isRequestEntityTooLargeException(AmazonServiceException amazonServiceException0) {
    }

    public static boolean isThrottlingException(AmazonServiceException amazonServiceException0) {
        if(amazonServiceException0 == null) {
            return false;
        }
        String s = amazonServiceException0.getErrorCode();
        return ("Throttling".equals(s)) || ("ThrottlingException".equals(s)) || ("ProvisionedThroughputExceededException".equals(s));
    }
}

