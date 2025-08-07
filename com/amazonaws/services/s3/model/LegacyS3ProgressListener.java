package com.amazonaws.services.s3.model;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;

public class LegacyS3ProgressListener implements ProgressListener {
    private final com.amazonaws.services.s3.model.ProgressListener listener;

    public LegacyS3ProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
    }

    @Override  // com.amazonaws.event.ProgressListener
    public void progressChanged(ProgressEvent progressEvent0) {
    }

    private com.amazonaws.services.s3.model.ProgressEvent transform(ProgressEvent progressEvent0) {
    }

    public com.amazonaws.services.s3.model.ProgressListener unwrap() {
    }
}

