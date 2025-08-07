package com.dji.diagnostic.log.manager.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UploadStatus extends Enum {
    public static final enum UploadStatus DOING;
    public static final enum UploadStatus DOWNLOAD_SUCCESS;
    public static final enum UploadStatus RETRY;
    public static final enum UploadStatus UNDO;
    public static final enum UploadStatus UPLOAD_SUCCESS;
    public static final enum UploadStatus WAIT;
    private static final UploadStatus[] bXW;
    private int status;

    static {
    }

    private UploadStatus(String s, int v, int v1) {
        super(s, v);
        this.status = v1;
    }

    public static UploadStatus find(int v) {
    }

    public int getStatus() {
    }

    public void setStatus(int v) {
    }

    public static UploadStatus valueOf(String s) {
    }

    public static UploadStatus[] values() {
        return (UploadStatus[])UploadStatus.bXW.clone();
    }
}

