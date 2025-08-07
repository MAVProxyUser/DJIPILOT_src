package com.dji.utmisslib;

import com.dji.utmisslib.jni.JNIProguardKeepTag;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UploadStatus extends Enum implements JNIProguardKeepTag {
    private static final UploadStatus[] $VALUES;
    public static final enum UploadStatus CACHING;
    public static final enum UploadStatus IDLE;
    public static final enum UploadStatus LIVE_UPLOAD;
    public static final enum UploadStatus LOST;
    public static final enum UploadStatus UNKNOWN;
    private static final UploadStatus[] allValues;
    private int value;

    static {
    }

    private UploadStatus(String s, int v, int v1) {
    }

    public final boolean equals(int v) {
    }

    public static UploadStatus find(int v) {
        for(int v1 = 0; true; ++v1) {
            UploadStatus[] arr_uploadStatus = UploadStatus.allValues;
            if(v1 >= arr_uploadStatus.length) {
                break;
            }
            if(arr_uploadStatus[v1].equals(v)) {
                UploadStatus uploadStatus0 = UploadStatus.allValues[v1];
                return uploadStatus0 == null ? UploadStatus.UNKNOWN : uploadStatus0;
            }
        }
        return UploadStatus.UNKNOWN;
    }

    public final int value() {
    }

    public static UploadStatus valueOf(String s) {
    }

    public static UploadStatus[] values() {
    }
}

