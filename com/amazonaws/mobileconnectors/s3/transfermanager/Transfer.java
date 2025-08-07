package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListener;

public interface Transfer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TransferState extends Enum {
        private static final TransferState[] $VALUES;
        public static final enum TransferState Canceled;
        public static final enum TransferState Completed;
        public static final enum TransferState Failed;
        public static final enum TransferState InProgress;
        public static final enum TransferState Waiting;

        static {
        }

        private TransferState(String s, int v) {
        }

        public static TransferState valueOf(String s) {
        }

        public static TransferState[] values() {
        }
    }

    void addProgressListener(ProgressListener arg1);

    void addProgressListener(com.amazonaws.services.s3.model.ProgressListener arg1);

    String getDescription();

    TransferProgress getProgress();

    TransferState getState();

    boolean isDone();

    void removeProgressListener(ProgressListener arg1);

    @Deprecated
    void removeProgressListener(com.amazonaws.services.s3.model.ProgressListener arg1);

    void waitForCompletion() throws AmazonClientException, AmazonServiceException, InterruptedException;

    AmazonClientException waitForException() throws InterruptedException;
}

