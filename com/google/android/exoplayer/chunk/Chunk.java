package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import com.google.android.exoplayer.upstream.Loader.Loadable;

public abstract class Chunk implements Loadable {
    public static final int NO_PARENT_ID;
    public static final int TRIGGER_ADAPTIVE;
    public static final int TRIGGER_CUSTOM_BASE;
    public static final int TRIGGER_INITIAL;
    public static final int TRIGGER_MANUAL;
    public static final int TRIGGER_TRICK_PLAY;
    public static final int TRIGGER_UNSPECIFIED;
    public static final int TYPE_CUSTOM_BASE;
    public static final int TYPE_DRM;
    public static final int TYPE_MANIFEST;
    public static final int TYPE_MEDIA;
    public static final int TYPE_MEDIA_INITIALIZATION;
    public static final int TYPE_UNSPECIFIED;
    protected final DataSource dataSource;
    public final DataSpec dataSpec;
    public final Format format;
    public final int parentId;
    public final int trigger;
    public final int type;

    public Chunk(DataSource dataSource0, DataSpec dataSpec0, int v, int v1, Format format0, int v2) {
    }

    public abstract long bytesLoaded();
}

