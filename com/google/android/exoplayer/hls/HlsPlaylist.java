package com.google.android.exoplayer.hls;

public abstract class HlsPlaylist {
    public static final int TYPE_MASTER;
    public static final int TYPE_MEDIA;
    public final String baseUri;
    public final int type;

    protected HlsPlaylist(String s, int v) {
    }
}

