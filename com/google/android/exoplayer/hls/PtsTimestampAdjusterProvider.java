package com.google.android.exoplayer.hls;

import android.util.SparseArray;
import com.google.android.exoplayer.extractor.ts.PtsTimestampAdjuster;

public final class PtsTimestampAdjusterProvider {
    private final SparseArray ptsTimestampAdjusters;

    public PtsTimestampAdjusterProvider() {
        this.ptsTimestampAdjusters = new SparseArray();
    }

    public PtsTimestampAdjuster getAdjuster(boolean z, int v, long v1) {
    }

    public void reset() {
    }
}

