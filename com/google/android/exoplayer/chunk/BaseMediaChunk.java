package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.DefaultTrackOutput;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;

public abstract class BaseMediaChunk extends MediaChunk {
    private int firstSampleIndex;
    public final boolean isMediaFormatFinal;
    private DefaultTrackOutput output;

    public BaseMediaChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, long v1, long v2, int v3, boolean z, int v4) {
    }

    public abstract DrmInitData getDrmInitData();

    public final int getFirstSampleIndex() {
    }

    public abstract MediaFormat getMediaFormat();

    protected final DefaultTrackOutput getOutput() {
    }

    public void init(DefaultTrackOutput defaultTrackOutput0) {
    }
}

