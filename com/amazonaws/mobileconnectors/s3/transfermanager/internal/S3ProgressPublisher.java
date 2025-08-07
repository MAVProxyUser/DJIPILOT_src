package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer;
import java.util.concurrent.Future;

public class S3ProgressPublisher extends ProgressListenerCallbackExecutor {
    public static Future publishTransferPersistable(ProgressListener progressListener0, PersistableTransfer persistableTransfer0) {

        final class com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressPublisher.1 implements Runnable {
            final PersistableTransfer val$persistableTransfer;
            final S3ProgressListener val$s3listener;

            com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressPublisher.1(S3ProgressListener s3ProgressListener0, PersistableTransfer persistableTransfer0) {
            }

            @Override
            public void run() {
            }
        }

    }
}

