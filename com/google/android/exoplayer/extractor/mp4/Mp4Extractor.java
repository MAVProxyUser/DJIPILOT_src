package com.google.android.exoplayer.extractor.mp4;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.util.Stack;

public final class Mp4Extractor implements Extractor, SeekMap {
    static final class Mp4Track {
        public int sampleIndex;
        public final TrackSampleTable sampleTable;
        public final Track track;
        public final TrackOutput trackOutput;

        public Mp4Track(Track track0, TrackSampleTable trackSampleTable0, TrackOutput trackOutput0) {
        }
    }

    private static final int BRAND_QUICKTIME;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE;
    private static final int STATE_AFTER_SEEK;
    private static final int STATE_READING_ATOM_HEADER;
    private static final int STATE_READING_ATOM_PAYLOAD;
    private static final int STATE_READING_SAMPLE;
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final Stack containerAtoms;
    private ExtractorOutput extractorOutput;
    private boolean isQuickTime;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private Mp4Track[] tracks;

    static {
    }

    private void enterReadingAtomHeaderState() {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
    }

    private int getTrackIndexOfEarliestCurrentSample() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }

    private void processAtomEnded(long v) throws ParserException {
    }

    private static boolean processFtypAtom(ParsableByteArray parsableByteArray0) {
    }

    private void processMoovAtom(ContainerAtom atom$ContainerAtom0) throws ParserException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
        do {
        label_0:
            switch(this.parserState) {
                case 0: {
                    if(extractorInput0.getPosition() == 0L) {
                        this.enterReadingAtomHeaderState();
                        goto label_0;
                    }
                    this.parserState = 3;
                    goto label_0;
                }
                case 1: {
                    if(this.readAtomHeader(extractorInput0)) {
                        goto label_0;
                    }
                    return -1;
                }
                case 2: {
                    break;
                }
                default: {
                    return this.readSample(extractorInput0, positionHolder0);
                }
            }
        }
        while(!this.readAtomPayload(extractorInput0, positionHolder0));
        return 1;
    }

    private boolean readAtomHeader(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        if(this.atomHeaderBytesRead == 0) {
            if(!extractorInput0.readFully(this.atomHeader.data, 0, 8, true)) {
                return false;
            }
            this.atomHeaderBytesRead = 8;
            this.atomHeader.setPosition(0);
            this.atomSize = this.atomHeader.readUnsignedInt();
            this.atomType = this.atomHeader.readInt();
        }
        if(this.atomSize == 1L) {
            extractorInput0.readFully(this.atomHeader.data, 8, 8);
            this.atomHeaderBytesRead += 8;
            this.atomSize = this.atomHeader.readUnsignedLongToLong();
        }
        if(Mp4Extractor.shouldParseContainerAtom(this.atomType)) {
            long v = extractorInput0.getPosition() + this.atomSize - ((long)this.atomHeaderBytesRead);
            ContainerAtom atom$ContainerAtom0 = new ContainerAtom(this.atomType, v);
            this.containerAtoms.add(atom$ContainerAtom0);
            if(this.atomSize == ((long)this.atomHeaderBytesRead)) {
                this.processAtomEnded(v);
                return true;
            }
            this.enterReadingAtomHeaderState();
            return true;
        }
        if(Mp4Extractor.shouldParseLeafAtom(this.atomType)) {
            Assertions.checkState(this.atomHeaderBytesRead == 8);
            Assertions.checkState(this.atomSize <= 0x7FFFFFFFL);
            this.atomData = new ParsableByteArray(((int)this.atomSize));
            System.arraycopy(this.atomHeader.data, 0, this.atomData.data, 0, 8);
            this.parserState = 2;
            return true;
        }
        this.atomData = null;
        this.parserState = 2;
        return true;
    }

    private boolean readAtomPayload(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    private int readSample(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    private static boolean shouldParseContainerAtom(int v) {
        return v == Atom.TYPE_moov || v == Atom.TYPE_trak || v == Atom.TYPE_mdia || v == Atom.TYPE_minf || v == Atom.TYPE_stbl || v == Atom.TYPE_edts;
    }

    private static boolean shouldParseLeafAtom(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

