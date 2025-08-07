package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class OggVorbisExtractor implements Extractor, SeekMap {
    static final class VorbisSetup {
        public final CommentHeader commentHeader;
        public final int iLogModes;
        public final VorbisIdHeader idHeader;
        public final Mode[] modes;
        public final byte[] setupHeaderData;

        public VorbisSetup(VorbisIdHeader vorbisUtil$VorbisIdHeader0, CommentHeader vorbisUtil$CommentHeader0, byte[] arr_b, Mode[] arr_vorbisUtil$Mode, int v) {
        }
    }

    private long audioStartPosition;
    private CommentHeader commentHeader;
    private long duration;
    private long elapsedSamples;
    private ExtractorOutput extractorOutput;
    private long inputLength;
    private final OggReader oggReader;
    private final OggSeeker oggSeeker;
    private int previousPacketBlockSize;
    private final ParsableByteArray scratch;
    private boolean seenFirstAudioPacket;
    private long targetGranule;
    private long totalSamples;
    private TrackOutput trackOutput;
    private VorbisIdHeader vorbisIdHeader;
    private VorbisSetup vorbisSetup;

    static void appendNumberOfSamples(ParsableByteArray parsableByteArray0, long v) {
    }

    private static int decodeBlockSize(byte b, VorbisSetup oggVorbisExtractor$VorbisSetup0) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
        if(v == 0L) {
            this.targetGranule = -1L;
            return this.audioStartPosition;
        }
        this.targetGranule = this.vorbisSetup.idHeader.sampleRate * v / 1000000L;
        return Math.max(this.audioStartPosition, (this.inputLength - this.audioStartPosition) * v / this.duration - 4000L);
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    VorbisSetup readSetupHeaders(ExtractorInput extractorInput0, ParsableByteArray parsableByteArray0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

