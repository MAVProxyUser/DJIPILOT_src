package com.google.android.exoplayer.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.NalUnitUtil.PpsData;
import com.google.android.exoplayer.util.NalUnitUtil.SpsData;
import com.google.android.exoplayer.util.NalUnitUtil;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;

final class H264Reader extends ElementaryStreamReader {
    static final class SampleReader {
        static final class SliceHeaderData {
            private static final int SLICE_TYPE_ALL_I;
            private static final int SLICE_TYPE_I;
            private boolean bottomFieldFlag;
            private boolean bottomFieldFlagPresent;
            private int deltaPicOrderCnt0;
            private int deltaPicOrderCnt1;
            private int deltaPicOrderCntBottom;
            private boolean fieldPicFlag;
            private int frameNum;
            private boolean hasSliceType;
            private boolean idrPicFlag;
            private int idrPicId;
            private boolean isComplete;
            private int nalRefIdc;
            private int picOrderCntLsb;
            private int picParameterSetId;
            private int sliceType;
            private SpsData spsData;

            private SliceHeaderData() {
            }

            SliceHeaderData(com.google.android.exoplayer.extractor.ts.H264Reader.1 h264Reader$10) {
            }

            static boolean access$100(SliceHeaderData h264Reader$SampleReader$SliceHeaderData0, SliceHeaderData h264Reader$SampleReader$SliceHeaderData1) {
            }

            public void clear() {
            }

            private boolean isFirstVclNalUnitOfPicture(SliceHeaderData h264Reader$SampleReader$SliceHeaderData0) {
                return (this.isComplete) && (!h264Reader$SampleReader$SliceHeaderData0.isComplete || this.frameNum != h264Reader$SampleReader$SliceHeaderData0.frameNum || this.picParameterSetId != h264Reader$SampleReader$SliceHeaderData0.picParameterSetId || this.fieldPicFlag != h264Reader$SampleReader$SliceHeaderData0.fieldPicFlag || (this.bottomFieldFlagPresent) && (h264Reader$SampleReader$SliceHeaderData0.bottomFieldFlagPresent) && this.bottomFieldFlag != h264Reader$SampleReader$SliceHeaderData0.bottomFieldFlag || (this.nalRefIdc != h264Reader$SampleReader$SliceHeaderData0.nalRefIdc && (this.nalRefIdc == 0 || h264Reader$SampleReader$SliceHeaderData0.nalRefIdc == 0) || this.spsData.picOrderCountType == 0 && h264Reader$SampleReader$SliceHeaderData0.spsData.picOrderCountType == 0 && (this.picOrderCntLsb != h264Reader$SampleReader$SliceHeaderData0.picOrderCntLsb || this.deltaPicOrderCntBottom != h264Reader$SampleReader$SliceHeaderData0.deltaPicOrderCntBottom) || this.spsData.picOrderCountType == 1 && h264Reader$SampleReader$SliceHeaderData0.spsData.picOrderCountType == 1 && (this.deltaPicOrderCnt0 != h264Reader$SampleReader$SliceHeaderData0.deltaPicOrderCnt0 || this.deltaPicOrderCnt1 != h264Reader$SampleReader$SliceHeaderData0.deltaPicOrderCnt1)) || (this.idrPicFlag != h264Reader$SampleReader$SliceHeaderData0.idrPicFlag || (this.idrPicFlag) && (h264Reader$SampleReader$SliceHeaderData0.idrPicFlag) && this.idrPicId != h264Reader$SampleReader$SliceHeaderData0.idrPicId));
            }

            public boolean isISlice() {
            }

            public void setAll(SpsData nalUnitUtil$SpsData0, int v, int v1, int v2, int v3, boolean z, boolean z1, boolean z2, boolean z3, int v4, int v5, int v6, int v7, int v8) {
                this.spsData = nalUnitUtil$SpsData0;
                this.nalRefIdc = v;
                this.sliceType = v1;
                this.frameNum = v2;
                this.picParameterSetId = v3;
                this.fieldPicFlag = z;
                this.bottomFieldFlagPresent = z1;
                this.bottomFieldFlag = z2;
                this.idrPicFlag = z3;
                this.idrPicId = v4;
                this.picOrderCntLsb = v5;
                this.deltaPicOrderCntBottom = v6;
                this.deltaPicOrderCnt0 = v7;
                this.deltaPicOrderCnt1 = v8;
                this.isComplete = true;
                this.hasSliceType = true;
            }

            public void setSliceType(int v) {
            }
        }

        private static final int DEFAULT_BUFFER_SIZE;
        private static final int NAL_UNIT_TYPE_AUD;
        private static final int NAL_UNIT_TYPE_IDR;
        private static final int NAL_UNIT_TYPE_NON_IDR;
        private static final int NAL_UNIT_TYPE_PARTITION_A;
        private final boolean allowNonIdrKeyframes;
        private byte[] buffer;
        private int bufferLength;
        private final boolean detectAccessUnits;
        private boolean isFilling;
        private long nalUnitStartPosition;
        private long nalUnitTimeUs;
        private int nalUnitType;
        private final TrackOutput output;
        private final SparseArray pps;
        private SliceHeaderData previousSliceHeader;
        private boolean readingSample;
        private boolean sampleIsKeyframe;
        private long samplePosition;
        private long sampleTimeUs;
        private final ParsableBitArray scratch;
        private SliceHeaderData sliceHeader;
        private final SparseArray sps;

        public SampleReader(TrackOutput trackOutput0, boolean z, boolean z1) {
            this.output = trackOutput0;
            this.allowNonIdrKeyframes = z;
            this.detectAccessUnits = z1;
            this.sps = new SparseArray();
            this.pps = new SparseArray();
            this.previousSliceHeader = new SliceHeaderData(null);
            this.sliceHeader = new SliceHeaderData(null);
            this.scratch = new ParsableBitArray();
            this.buffer = new byte[0x80];
            this.reset();
        }

        public void appendToNalUnit(byte[] arr_b, int v, int v1) {
        }

        public void endNalUnit(long v, int v1) {
        }

        public boolean needsSpsPps() {
        }

        private void outputSample(int v) {
        }

        public void putPps(PpsData nalUnitUtil$PpsData0) {
        }

        public void putSps(SpsData nalUnitUtil$SpsData0) {
        }

        public void reset() {
        }

        public void startNalUnit(long v, int v1, long v2) {
            this.nalUnitType = v1;
            this.nalUnitTimeUs = v2;
            this.nalUnitStartPosition = v;
            if(!this.allowNonIdrKeyframes || this.nalUnitType != 1) {
                if(!this.detectAccessUnits) {
                    return;
                }
                int v3 = this.nalUnitType;
                switch(v3) {
                    case 1: 
                    case 5: {
                        goto label_8;
                    }
                }
                if(v3 != 2) {
                    return;
                }
                goto label_8;
            }
            else {
            label_8:
                SliceHeaderData h264Reader$SampleReader$SliceHeaderData0 = this.previousSliceHeader;
                this.previousSliceHeader = this.sliceHeader;
                this.sliceHeader = h264Reader$SampleReader$SliceHeaderData0;
                this.sliceHeader.clear();
                this.bufferLength = 0;
                this.isFilling = true;
            }
        }
    }

    private static final int NAL_UNIT_TYPE_PPS;
    private static final int NAL_UNIT_TYPE_SEI;
    private static final int NAL_UNIT_TYPE_SPS;
    private boolean hasOutputFormat;
    private long pesTimeUs;
    private final NalUnitTargetBuffer pps;
    private final boolean[] prefixFlags;
    private final SampleReader sampleReader;
    private final NalUnitTargetBuffer sei;
    private final SeiReader seiReader;
    private final ParsableByteArray seiWrapper;
    private final NalUnitTargetBuffer sps;
    private long totalBytesWritten;

    public H264Reader(TrackOutput trackOutput0, SeiReader seiReader0, boolean z, boolean z1) {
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

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.sps.reset();
        this.pps.reset();
        this.sei.reset();
        this.sampleReader.reset();
        this.totalBytesWritten = 0L;
    }

    private void startNalUnit(long v, int v1, long v2) {
    }

    private static ParsableBitArray unescape(NalUnitTargetBuffer nalUnitTargetBuffer0) {
    }

    class com.google.android.exoplayer.extractor.ts.H264Reader.1 {
    }

}

