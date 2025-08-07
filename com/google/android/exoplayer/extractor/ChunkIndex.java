package com.google.android.exoplayer.extractor;

public final class ChunkIndex implements SeekMap {
    public final long[] durationsUs;
    public final int length;
    public final long[] offsets;
    public final int[] sizes;
    public final long[] timesUs;

    public ChunkIndex(int[] arr_v, long[] arr_v1, long[] arr_v2, long[] arr_v3) {
    }

    public int getChunkIndex(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }
}

