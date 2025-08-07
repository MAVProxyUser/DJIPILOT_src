package com.google.android.exoplayer.extractor.mp4;

import com.google.android.exoplayer.util.Assertions;

final class TrackSampleTable {
    public static final int NO_SAMPLE;
    public final int[] flags;
    public final int maximumSize;
    public final long[] offsets;
    public final int sampleCount;
    public final int[] sizes;
    public final long[] timestampsUs;

    TrackSampleTable(long[] arr_v, int[] arr_v1, int v, long[] arr_v2, int[] arr_v3) {
        boolean z = true;
        Assertions.checkArgument(arr_v1.length == arr_v2.length);
        Assertions.checkArgument(arr_v.length == arr_v2.length);
        if(arr_v3.length != arr_v2.length) {
            z = false;
        }
        Assertions.checkArgument(z);
        this.offsets = arr_v;
        this.sizes = arr_v1;
        this.maximumSize = v;
        this.timestampsUs = arr_v2;
        this.flags = arr_v3;
        this.sampleCount = arr_v.length;
    }

    public int getIndexOfEarlierOrEqualSynchronizationSample(long v) {
    }

    public int getIndexOfLaterOrEqualSynchronizationSample(long v) {
    }
}

