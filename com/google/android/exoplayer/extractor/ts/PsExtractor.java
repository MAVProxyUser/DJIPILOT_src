package com.google.android.exoplayer.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class PsExtractor implements Extractor {
    static final class PesReader {
        private static final int PES_SCRATCH_SIZE;
        private boolean dtsFlag;
        private int extendedHeaderLength;
        private final ElementaryStreamReader pesPayloadReader;
        private final ParsableBitArray pesScratch;
        private boolean ptsFlag;
        private final PtsTimestampAdjuster ptsTimestampAdjuster;
        private boolean seenFirstDts;
        private long timeUs;

        public PesReader(ElementaryStreamReader elementaryStreamReader0, PtsTimestampAdjuster ptsTimestampAdjuster0) {
        }

        public void consume(ParsableByteArray parsableByteArray0, ExtractorOutput extractorOutput0) {
        }

        private void parseHeader() {
        }

        private void parseHeaderExtension() {
            this.timeUs = 0L;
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

        public void seek() {
        }
    }

    public static final int AUDIO_STREAM;
    public static final int AUDIO_STREAM_MASK;
    private static final long MAX_SEARCH_LENGTH;
    private static final int MPEG_PROGRAM_END_CODE;
    private static final int PACKET_START_CODE_PREFIX;
    private static final int PACK_START_CODE;
    public static final int PRIVATE_STREAM_1;
    private static final int SYSTEM_HEADER_START_CODE;
    public static final int VIDEO_STREAM;
    public static final int VIDEO_STREAM_MASK;
    private boolean foundAllTracks;
    private boolean foundAudioTrack;
    private boolean foundVideoTrack;
    private ExtractorOutput output;
    private final ParsableByteArray psPacketBuffer;
    private final SparseArray psPayloadReaders;
    private final PtsTimestampAdjuster ptsTimestampAdjuster;

    public PsExtractor() {
    }

    public PsExtractor(PtsTimestampAdjuster ptsTimestampAdjuster0) {
        this.ptsTimestampAdjuster = ptsTimestampAdjuster0;
        this.psPacketBuffer = new ParsableByteArray(0x1000);
        this.psPayloadReaders = new SparseArray();
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
        if(!extractorInput0.peekFully(this.psPacketBuffer.data, 0, 4, true)) {
            return -1;
        }
        this.psPacketBuffer.setPosition(0);
        int v = this.psPacketBuffer.readInt();
        if(v == 441) {
            return -1;
        }
        switch(v) {
            case 442: {
                extractorInput0.peekFully(this.psPacketBuffer.data, 0, 10);
                this.psPacketBuffer.setPosition(0);
                this.psPacketBuffer.skipBytes(9);
                extractorInput0.skipFully((this.psPacketBuffer.readUnsignedByte() & 7) + 14);
                return 0;
            }
            case 443: {
                extractorInput0.peekFully(this.psPacketBuffer.data, 0, 2);
                this.psPacketBuffer.setPosition(0);
                extractorInput0.skipFully(this.psPacketBuffer.readUnsignedShort() + 6);
                return 0;
            }
            default: {
                if((v & 0xFFFFFF00) >> 8 != 1) {
                    extractorInput0.skipFully(1);
                    return 0;
                }
                PesReader psExtractor$PesReader0 = (PesReader)this.psPayloadReaders.get(v & 0xFF);
                if(!this.foundAllTracks) {
                    if(psExtractor$PesReader0 == null) {
                        Ac3Reader ac3Reader0 = null;
                        if(!this.foundAudioTrack && (v & 0xFF) == 0xBD) {
                            ac3Reader0 = new Ac3Reader(this.output.track(v & 0xFF), false);
                            this.foundAudioTrack = true;
                        }
                        else if(!this.foundAudioTrack && (v & 0xFF & 0xE0) == 0xC0) {
                            ac3Reader0 = new MpegAudioReader(this.output.track(v & 0xFF));
                            this.foundAudioTrack = true;
                        }
                        else if(!this.foundVideoTrack && (v & 0xFF & 0xF0) == 0xE0) {
                            ac3Reader0 = new H262Reader(this.output.track(v & 0xFF));
                            this.foundVideoTrack = true;
                        }
                        if(ac3Reader0 != null) {
                            psExtractor$PesReader0 = new PesReader(ac3Reader0, this.ptsTimestampAdjuster);
                            this.psPayloadReaders.put(v & 0xFF, psExtractor$PesReader0);
                        }
                    }
                    if((this.foundAudioTrack) && (this.foundVideoTrack) || extractorInput0.getPosition() > 0x100000L) {
                        this.foundAllTracks = true;
                        this.output.endTracks();
                    }
                }
                extractorInput0.peekFully(this.psPacketBuffer.data, 0, 2);
                this.psPacketBuffer.setPosition(0);
                int v1 = this.psPacketBuffer.readUnsignedShort() + 6;
                if(psExtractor$PesReader0 == null) {
                    extractorInput0.skipFully(v1);
                    return 0;
                }
                if(this.psPacketBuffer.capacity() < v1) {
                    this.psPacketBuffer.reset(new byte[v1], v1);
                }
                extractorInput0.readFully(this.psPacketBuffer.data, 0, v1);
                this.psPacketBuffer.setPosition(6);
                this.psPacketBuffer.setLimit(v1);
                psExtractor$PesReader0.consume(this.psPacketBuffer, this.output);
                this.psPacketBuffer.setLimit(this.psPacketBuffer.capacity());
                return 0;
            }
        }
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
        this.ptsTimestampAdjuster.reset();
        for(int v = 0; v < this.psPayloadReaders.size(); ++v) {
            ((PesReader)this.psPayloadReaders.valueAt(v)).seek();
        }
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

