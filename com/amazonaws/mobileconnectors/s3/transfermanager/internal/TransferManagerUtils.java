package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.s3.transfermanager.PauseStatus;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferManagerConfiguration;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import java.io.File;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

public class TransferManagerUtils {
    public static long calculateOptimalPartSize(PutObjectRequest putObjectRequest0, TransferManagerConfiguration transferManagerConfiguration0) {
    }

    public static long calculateOptimalPartSizeForCopy(CopyObjectRequest copyObjectRequest0, TransferManagerConfiguration transferManagerConfiguration0, long v) {
    }

    public static ThreadPoolExecutor createDefaultExecutorService() {

        final class com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferManagerUtils.1 implements ThreadFactory {
            private int threadCount;

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    public static PauseStatus determinePauseStatus(TransferState transfer$TransferState0, boolean z) {
    }

    public static long getContentLength(PutObjectRequest putObjectRequest0) {
    }

    public static File getRequestFile(PutObjectRequest putObjectRequest0) {
    }

    public static boolean isUploadParallelizable(PutObjectRequest putObjectRequest0, boolean z) {
    }

    public static boolean shouldUseMultipartUpload(PutObjectRequest putObjectRequest0, TransferManagerConfiguration transferManagerConfiguration0) {
    }
}

