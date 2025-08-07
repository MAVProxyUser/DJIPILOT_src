package com.amazonaws.mobileconnectors.s3.transfermanager;

public final class PersistableUpload extends PersistableTransfer {
    static final String TYPE;
    private final String bucketName;
    private final String file;
    private final String key;
    private final String multipartUploadId;
    private final long mutlipartUploadThreshold;
    private final long partSize;
    private final String pauseType;

    public PersistableUpload() {
    }

    public PersistableUpload(String s, String s1, String s2, String s3, long v, long v1) {
    }

    String getBucketName() {
        return this.bucketName;
    }

    String getFile() {
    }

    String getKey() {
    }

    String getMultipartUploadId() {
    }

    long getMutlipartUploadThreshold() {
    }

    long getPartSize() {
    }

    String getPauseType() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer
    public String serialize() {
    }
}

