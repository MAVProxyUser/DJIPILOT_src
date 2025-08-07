package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

final class OggSeeker {
    private static final int MATCH_RANGE;
    private long audioDataLength;
    private final ParsableByteArray headerArray;
    private final PageHeader pageHeader;
    private long totalSamples;

    public long getNextSeekPosition(long v, ExtractorInput extractorInput0) throws IOException, InterruptedException {
        int v1 = 1;
        Assertions.checkState(this.audioDataLength != -1L && this.totalSamples != 0L);
        OggUtil.populatePageHeader(extractorInput0, this.pageHeader, this.headerArray, false);
        long v2 = v - this.pageHeader.granulePosition;
        int v3 = Long.compare(v2, 0L);
        if(v3 > 0 && v2 <= 72000L) {
            extractorInput0.resetPeekPosition();
            return -1L;
        }
        int v4 = this.pageHeader.bodySize + this.pageHeader.headerSize;
        if(v3 <= 0) {
            v1 = 2;
        }
        return extractorInput0.getPosition() - ((long)(v4 * v1)) + v2 * this.audioDataLength / this.totalSamples;
    }

    public void reset() {
        this.pageHeader.reset();
        this.headerArray.reset();
    }

    public void setup(long v, long v1) {
        Assertions.checkArgument(v > 0L && v1 > 0L);
        this.audioDataLength = v;
        this.totalSamples = v1;
    }
}

