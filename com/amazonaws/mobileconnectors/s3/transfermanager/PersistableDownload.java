package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.services.s3.model.ResponseHeaderOverrides;

public final class PersistableDownload extends PersistableTransfer {
    static final String TYPE;
    private final String bucketName;
    private final String file;
    private final boolean isRequesterPays;
    private final String key;
    private final String pauseType;
    private final long[] range;
    private final ResponseHeaderOverrides responseHeaders;
    private final String versionId;

    public PersistableDownload() {
    }

    public PersistableDownload(String s, String s1, String s2, long[] arr_v, ResponseHeaderOverrides responseHeaderOverrides0, boolean z, String s3) {
    }

    String getBucketName() {
        return this.bucketName;
    }

    String getFile() {
    }

    String getKey() {
    }

    String getPauseType() {
    }

    long[] getRange() {
        return this.range == null ? null : ((long[])this.range.clone());
    }

    ResponseHeaderOverrides getResponseHeaders() {
    }

    String getVersionId() {
    }

    boolean isRequesterPays() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer
    public String serialize() {
    }
}

