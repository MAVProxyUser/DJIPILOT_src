package com.google.android.exoplayer.drm;

import android.media.MediaCrypto;

public interface DrmSessionManager {
    public static final int STATE_CLOSED;
    public static final int STATE_ERROR;
    public static final int STATE_OPENED;
    public static final int STATE_OPENED_WITH_KEYS;
    public static final int STATE_OPENING;

    void close();

    Exception getError();

    MediaCrypto getMediaCrypto();

    int getState();

    void open(DrmInitData arg1);

    boolean requiresSecureDecoderComponent(String arg1);
}

