package com.google.android.exoplayer.extractor.mp4;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

final class TrackFragment {
    public long auxiliaryDataPosition;
    public long dataPosition;
    public boolean definesEncryptionData;
    public DefaultSampleValues header;
    public int length;
    public int[] sampleCompositionTimeOffsetTable;
    public long[] sampleDecodingTimeTable;
    public ParsableByteArray sampleEncryptionData;
    public int sampleEncryptionDataLength;
    public boolean sampleEncryptionDataNeedsFill;
    public boolean[] sampleHasSubsampleEncryptionTable;
    public boolean[] sampleIsSyncFrameTable;
    public int[] sampleSizeTable;

    public void fillEncryptionData(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    public void fillEncryptionData(ParsableByteArray parsableByteArray0) {
    }

    public long getSamplePresentationTime(int v) {
    }

    public void initEncryptionData(int v) {
        if(this.sampleEncryptionData == null || this.sampleEncryptionData.limit() < v) {
            this.sampleEncryptionData = new ParsableByteArray(v);
        }
        this.sampleEncryptionDataLength = v;
        this.definesEncryptionData = true;
        this.sampleEncryptionDataNeedsFill = true;
    }

    public void initTables(int v) {
    }

    public void reset() {
    }
}

