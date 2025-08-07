package com.google.android.exoplayer.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class TsExtractor implements Extractor {
    class PatReader extends TsPayloadReader {
        private final ParsableBitArray patScratch;

        public PatReader(TsExtractor tsExtractor0) {
        }

        @Override  // com.google.android.exoplayer.extractor.ts.TsExtractor$TsPayloadReader
        public void consume(ParsableByteArray parsableByteArray0, boolean z, ExtractorOutput extractorOutput0) {
            if(z) {
                parsableByteArray0.skipBytes(parsableByteArray0.readUnsignedByte());
            }
            parsableByteArray0.readBytes(this.patScratch, 3);
            this.patScratch.skipBits(12);
            int v = this.patScratch.readBits(12);
            parsableByteArray0.skipBytes(5);
            for(int v1 = 0; v1 < (v - 9) / 4; ++v1) {
                parsableByteArray0.readBytes(this.patScratch, 4);
                int v2 = this.patScratch.readBits(16);
                this.patScratch.skipBits(3);
                if(v2 == 0) {
                    this.patScratch.skipBits(13);
                }
                else {
                    int v3 = this.patScratch.readBits(13);
                    PmtReader tsExtractor$PmtReader0 = new PmtReader(TsExtractor.this);
                    TsExtractor.this.tsPayloadReaders.put(v3, tsExtractor$PmtReader0);
                }
            }
        }

        @Override  // com.google.android.exoplayer.extractor.ts.TsExtractor$TsPayloadReader
        public void seek() {
        }
    }

    static final class PesReader extends TsPayloadReader {
        private static final int HEADER_SIZE;
        private static final int MAX_HEADER_EXTENSION_SIZE;
        private static final int PES_SCRATCH_SIZE;
        private static final int STATE_FINDING_HEADER;
        private static final int STATE_READING_BODY;
        private static final int STATE_READING_HEADER;
        private static final int STATE_READING_HEADER_EXTENSION;
        private int bytesRead;
        private boolean dataAlignmentIndicator;
        private boolean dtsFlag;
        private int extendedHeaderLength;
        private int payloadSize;
        private final ElementaryStreamReader pesPayloadReader;
        private final ParsableBitArray pesScratch;
        private boolean ptsFlag;
        private final PtsTimestampAdjuster ptsTimestampAdjuster;
        private boolean seenFirstDts;
        private int state;
        private long timeUs;

        public PesReader(ElementaryStreamReader elementaryStreamReader0, PtsTimestampAdjuster ptsTimestampAdjuster0) {
        }

        @Override  // com.google.android.exoplayer.extractor.ts.TsExtractor$TsPayloadReader
        public void consume(ParsableByteArray parsableByteArray0, boolean z, ExtractorOutput extractorOutput0) {
        }

        private boolean continueRead(ParsableByteArray parsableByteArray0, byte[] arr_b, int v) {
        }

        private boolean parseHeader() {
        }

        private void parseHeaderExtension() {
            this.pesScratch.setPosition(0);
            this.timeUs = -1L;
            if(this.ptsFlag) {
                this.pesScratch.skipBits(4);
                long v = ((long)this.pesScratch.readBits(3)) << 30;
                this.pesScratch.skipBits(1);
                long v1 = v | ((long)(this.pesScratch.readBits(15) << 15));
                this.pesScratch.skipBits(1);
                long v2 = v1 | ((long)this.pesScratch.readBits(15));
                this.pesScratch.skipBits(1);
                if(!this.seenFirstDts && (this.dtsFlag)) {
                    this.pesScratch.skipBits(4);
                    long v3 = ((long)this.pesScratch.readBits(3)) << 30;
                    this.pesScratch.skipBits(1);
                    long v4 = v3 | ((long)(this.pesScratch.readBits(15) << 15));
                    this.pesScratch.skipBits(1);
                    long v5 = v4 | ((long)this.pesScratch.readBits(15));
                    this.pesScratch.skipBits(1);
                    this.ptsTimestampAdjuster.adjustTimestamp(v5);
                    this.seenFirstDts = true;
                }
                this.timeUs = this.ptsTimestampAdjuster.adjustTimestamp(v2);
            }
        }

        @Override  // com.google.android.exoplayer.extractor.ts.TsExtractor$TsPayloadReader
        public void seek() {
            this.state = 0;
            this.bytesRead = 0;
            this.seenFirstDts = false;
            this.pesPayloadReader.seek();
        }

        private void setState(int v) {
        }
    }

    class PmtReader extends TsPayloadReader {
        private final ParsableBitArray pmtScratch;
        private int sectionBytesRead;
        private final ParsableByteArray sectionData;
        private int sectionLength;

        public PmtReader(TsExtractor tsExtractor0) {
        }

        @Override  // com.google.android.exoplayer.extractor.ts.TsExtractor$TsPayloadReader
        public void consume(ParsableByteArray parsableByteArray0, boolean z, ExtractorOutput extractorOutput0) {
        }

        private int readPrivateDataStreamType(ParsableByteArray parsableByteArray0, int v) {
        }

        @Override  // com.google.android.exoplayer.extractor.ts.TsExtractor$TsPayloadReader
        public void seek() {
        }
    }

    static abstract class TsPayloadReader {
        private TsPayloadReader() {
        }

        TsPayloadReader(com.google.android.exoplayer.extractor.ts.TsExtractor.1 tsExtractor$10) {
        }

        public abstract void consume(ParsableByteArray arg1, boolean arg2, ExtractorOutput arg3);

        public abstract void seek();
    }

    private static final long AC3_FORMAT_IDENTIFIER;
    private static final long E_AC3_FORMAT_IDENTIFIER;
    private static final long HEVC_FORMAT_IDENTIFIER;
    private static final String TAG;
    private static final int TS_PACKET_SIZE;
    private static final int TS_PAT_PID;
    private static final int TS_STREAM_TYPE_AAC;
    private static final int TS_STREAM_TYPE_AC3;
    private static final int TS_STREAM_TYPE_DTS;
    private static final int TS_STREAM_TYPE_EIA608;
    private static final int TS_STREAM_TYPE_E_AC3;
    private static final int TS_STREAM_TYPE_H262;
    private static final int TS_STREAM_TYPE_H264;
    private static final int TS_STREAM_TYPE_H265;
    private static final int TS_STREAM_TYPE_HDMV_DTS;
    private static final int TS_STREAM_TYPE_ID3;
    private static final int TS_STREAM_TYPE_MPA;
    private static final int TS_STREAM_TYPE_MPA_LSF;
    private static final int TS_SYNC_BYTE;
    public static final int WORKAROUND_ALLOW_NON_IDR_KEYFRAMES;
    public static final int WORKAROUND_DETECT_ACCESS_UNITS;
    public static final int WORKAROUND_IGNORE_AAC_STREAM;
    public static final int WORKAROUND_IGNORE_H264_STREAM;
    Id3Reader id3Reader;
    private ExtractorOutput output;
    private final PtsTimestampAdjuster ptsTimestampAdjuster;
    final SparseBooleanArray streamTypes;
    private final ParsableByteArray tsPacketBuffer;
    final SparseArray tsPayloadReaders;
    private final ParsableBitArray tsScratch;
    private final int workaroundFlags;

    static {
    }

    public TsExtractor() {
    }

    public TsExtractor(PtsTimestampAdjuster ptsTimestampAdjuster0) {
    }

    public TsExtractor(PtsTimestampAdjuster ptsTimestampAdjuster0, int v) {
    }

    static int access$100(TsExtractor tsExtractor0) {
    }

    static PtsTimestampAdjuster access$200(TsExtractor tsExtractor0) {
    }

    static long access$300() {
    }

    static long access$400() {
    }

    static long access$500() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
        this.ptsTimestampAdjuster.reset();
        for(int v = 0; v < this.tsPayloadReaders.size(); ++v) {
            ((TsPayloadReader)this.tsPayloadReaders.valueAt(v)).seek();
        }
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        byte[] arr_b = new byte[1];
        for(int v = 0; v < 5; ++v) {
            extractorInput0.peekFully(arr_b, 0, 1);
            if((arr_b[0] & 0xFF) != 71) {
                return false;
            }
            extractorInput0.advancePeekPosition(0xBB);
        }
        return true;
    }

    class com.google.android.exoplayer.extractor.ts.TsExtractor.1 {
    }

}

