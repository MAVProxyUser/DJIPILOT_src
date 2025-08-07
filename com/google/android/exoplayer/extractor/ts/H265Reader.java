package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;

final class H265Reader extends ElementaryStreamReader {
    static final class SampleReader {
        private static final int FIRST_SLICE_FLAG_OFFSET;
        private boolean firstSliceFlag;
        private boolean lookingForFirstSliceFlag;
        private int nalUnitBytesRead;
        private boolean nalUnitHasKeyframeData;
        private long nalUnitStartPosition;
        private long nalUnitTimeUs;
        private final TrackOutput output;
        private boolean readingSample;
        private boolean sampleIsKeyframe;
        private long samplePosition;
        private long sampleTimeUs;

        public SampleReader(TrackOutput trackOutput0) {
        }

        public void endNalUnit(long v, int v1) {
        }

        private void outputSample(int v) {
        }

        public void readNalUnitData(byte[] arr_b, int v, int v1) {
            if(this.lookingForFirstSliceFlag) {
                int v2 = this.nalUnitBytesRead;
                int v3 = v + 2 - v2;
                if(v3 < v1) {
                    this.firstSliceFlag = (arr_b[v3] & 0x80) != 0;
                    this.lookingForFirstSliceFlag = false;
                    return;
                }
                this.nalUnitBytesRead = v2 + (v1 - v);
            }
        }

        public void reset() {
        }

        public void startNalUnit(long v, int v1, int v2, long v3) {
        }
    }

    private static final int BLA_W_LP;
    private static final int CRA_NUT;
    private static final int PPS_NUT;
    private static final int PREFIX_SEI_NUT;
    private static final int RASL_R;
    private static final int SPS_NUT;
    private static final int SUFFIX_SEI_NUT;
    private static final String TAG;
    private static final int VPS_NUT;
    private boolean hasOutputFormat;
    private long pesTimeUs;
    private final NalUnitTargetBuffer pps;
    private final boolean[] prefixFlags;
    private final NalUnitTargetBuffer prefixSei;
    private final SampleReader sampleReader;
    private final SeiReader seiReader;
    private final ParsableByteArray seiWrapper;
    private final NalUnitTargetBuffer sps;
    private final NalUnitTargetBuffer suffixSei;
    private long totalBytesWritten;
    private final NalUnitTargetBuffer vps;

    public H265Reader(TrackOutput trackOutput0, SeiReader seiReader0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray0) {
    }

    private void endNalUnit(long v, int v1, int v2, long v3) {
    }

    private void nalUnitData(byte[] arr_b, int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long v, boolean z) {
        this.pesTimeUs = v;
    }

    private static MediaFormat parseMediaFormat(NalUnitTargetBuffer nalUnitTargetBuffer0, NalUnitTargetBuffer nalUnitTargetBuffer1, NalUnitTargetBuffer nalUnitTargetBuffer2) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
    }

    private static void skipScalingList(ParsableBitArray parsableBitArray0) {
    }

    private static void skipShortTermRefPicSets(ParsableBitArray parsableBitArray0) {
    }

    private void startNalUnit(long v, int v1, int v2, long v3) {
    }
}

