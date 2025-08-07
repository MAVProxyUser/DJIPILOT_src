package com.google.android.exoplayer.drm;

public final class UnsupportedDrmException extends Exception {
    public static final int REASON_INSTANTIATION_ERROR;
    public static final int REASON_UNSUPPORTED_SCHEME;
    public final int reason;

    public UnsupportedDrmException(int v) {
    }

    public UnsupportedDrmException(int v, Exception exception0) {
    }
}

