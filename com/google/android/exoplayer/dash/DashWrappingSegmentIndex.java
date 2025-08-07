package com.google.android.exoplayer.dash;

import com.google.android.exoplayer.dash.mpd.RangedUri;
import com.google.android.exoplayer.extractor.ChunkIndex;

final class DashWrappingSegmentIndex implements DashSegmentIndex {
    private final ChunkIndex chunkIndex;
    private final String uri;

    public DashWrappingSegmentIndex(ChunkIndex chunkIndex0, String s) {
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public long getDurationUs(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public int getFirstSegmentNum() {
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public int getLastSegmentNum(long v) {
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public int getSegmentNum(long v, long v1) {
        return this.chunkIndex.getChunkIndex(v);
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public RangedUri getSegmentUrl(int v) {
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public long getTimeUs(int v) {
    }

    @Override  // com.google.android.exoplayer.dash.DashSegmentIndex
    public boolean isExplicit() {
        return true;
    }
}

