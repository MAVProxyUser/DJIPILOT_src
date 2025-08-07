package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.util.concurrent.Callable;

class UploadPartTask implements Callable {
    class UploadPartTaskProgressListener implements ProgressListener {
        private long bytesTransferredSoFar;
        private UploadTaskProgressListener uploadTaskProgressListener;

        public UploadPartTaskProgressListener(UploadPartTask uploadPartTask0, UploadTaskProgressListener uploadTask$UploadTaskProgressListener0) {
        }

        @Override  // com.amazonaws.event.ProgressListener
        public void progressChanged(ProgressEvent progressEvent0) {
        }
    }

    private static final Log LOGGER;
    private final TransferDBUtil dbUtil;
    private final AmazonS3 s3;
    private final UploadPartRequest uploadPartRequest;
    private final UploadPartTaskMetadata uploadPartTaskMetadata;
    private final UploadTaskProgressListener uploadTaskProgressListener;

    static {
    }

    public UploadPartTask(UploadPartTaskMetadata uploadTask$UploadPartTaskMetadata0, UploadTaskProgressListener uploadTask$UploadTaskProgressListener0, UploadPartRequest uploadPartRequest0, AmazonS3 amazonS30, TransferDBUtil transferDBUtil0) {
    }

    static Log access$000() {
    }

    static UploadPartRequest access$100(UploadPartTask uploadPartTask0) {
    }

    public Boolean call() throws Exception {
    }

    @Override
    public Object call() throws Exception {
        return this.call();
    }
}

