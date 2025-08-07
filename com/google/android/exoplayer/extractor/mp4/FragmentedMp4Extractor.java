package com.google.android.exoplayer.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ChunkIndex;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;
import java.util.Stack;

public final class FragmentedMp4Extractor implements Extractor {
    static final class TrackBundle {
        public int currentSampleIndex;
        public DefaultSampleValues defaultSampleValues;
        public final TrackFragment fragment;
        public final TrackOutput output;
        public Track track;

        public TrackBundle(TrackOutput trackOutput0) {
            this.fragment = new TrackFragment();
            this.output = trackOutput0;
        }

        public void init(Track track0, DefaultSampleValues defaultSampleValues0) {
        }
    }

    private static final int FLAG_SIDELOADED;
    public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME;
    public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX;
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE;
    private static final int STATE_READING_ATOM_HEADER;
    private static final int STATE_READING_ATOM_PAYLOAD;
    private static final int STATE_READING_ENCRYPTION_DATA;
    private static final int STATE_READING_SAMPLE_CONTINUE;
    private static final int STATE_READING_SAMPLE_START;
    private static final String TAG;
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final Stack containerAtoms;
    private TrackBundle currentTrackBundle;
    private final ParsableByteArray encryptionSignalByte;
    private long endOfMdatPosition;
    private final byte[] extendedTypeScratch;
    private ExtractorOutput extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private final Track sideloadedTrack;
    private final SparseArray trackBundles;

    static {
    }

    public FragmentedMp4Extractor() {
    }

    public FragmentedMp4Extractor(int v) {
    }

    public FragmentedMp4Extractor(int v, Track track0) {
    }

    private int appendSampleEncryptionData(TrackBundle fragmentedMp4Extractor$TrackBundle0) {
    }

    private void enterReadingAtomHeaderState() {
    }

    private static TrackBundle getNextFragmentRun(SparseArray sparseArray0) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    private void onContainerAtomRead(ContainerAtom atom$ContainerAtom0) throws ParserException {
    }

    private void onLeafAtomRead(LeafAtom atom$LeafAtom0, long v) throws ParserException {
    }

    private void onMoofContainerAtomRead(ContainerAtom atom$ContainerAtom0) throws ParserException {
        FragmentedMp4Extractor.parseMoof(atom$ContainerAtom0, this.trackBundles, this.flags, this.extendedTypeScratch);
    }

    private void onMoovContainerAtomRead(ContainerAtom atom$ContainerAtom0) {
    }

    private static void parseMoof(ContainerAtom atom$ContainerAtom0, SparseArray sparseArray0, int v, byte[] arr_b) throws ParserException {
    }

    private static void parseSaio(ParsableByteArray parsableByteArray0, TrackFragment trackFragment0) throws ParserException {
        parsableByteArray0.setPosition(8);
        int v = parsableByteArray0.readInt();
        if((v & 0xFFFFFF & 1) == 1) {
            parsableByteArray0.skipBytes(8);
        }
        int v1 = parsableByteArray0.readUnsignedIntToInt();
        if(v1 == 1) {
            trackFragment0.auxiliaryDataPosition += (Atom.parseFullAtomVersion(v) == 0 ? parsableByteArray0.readUnsignedInt() : parsableByteArray0.readUnsignedLongToLong());
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + v1);
    }

    private static void parseSaiz(TrackEncryptionBox trackEncryptionBox0, ParsableByteArray parsableByteArray0, TrackFragment trackFragment0) throws ParserException {
        int v4;
        int v = trackEncryptionBox0.initializationVectorSize;
        parsableByteArray0.setPosition(8);
        boolean z = true;
        if((Atom.parseFullAtomFlags(parsableByteArray0.readInt()) & 1) == 1) {
            parsableByteArray0.skipBytes(8);
        }
        int v1 = parsableByteArray0.readUnsignedByte();
        int v2 = parsableByteArray0.readUnsignedIntToInt();
        if(v2 == trackFragment0.length) {
            if(v1 == 0) {
                boolean[] arr_z = trackFragment0.sampleHasSubsampleEncryptionTable;
                v4 = 0;
                for(int v3 = 0; v3 < v2; ++v3) {
                    int v5 = parsableByteArray0.readUnsignedByte();
                    v4 += v5;
                    arr_z[v3] = v5 > v;
                }
            }
            else {
                if(v1 <= v) {
                    z = false;
                }
                v4 = v1 * v2;
                Arrays.fill(trackFragment0.sampleHasSubsampleEncryptionTable, 0, v2, z);
            }
            trackFragment0.initEncryptionData(v4);
            return;
        }
        throw new ParserException("Length mismatch: " + v2 + ", " + trackFragment0.length);
    }

    private static void parseSenc(ParsableByteArray parsableByteArray0, int v, TrackFragment trackFragment0) throws ParserException {
    }

    private static void parseSenc(ParsableByteArray parsableByteArray0, TrackFragment trackFragment0) throws ParserException {
        FragmentedMp4Extractor.parseSenc(parsableByteArray0, 0, trackFragment0);
    }

    private static ChunkIndex parseSidx(ParsableByteArray parsableByteArray0, long v) throws ParserException {
    }

    private static long parseTfdt(ParsableByteArray parsableByteArray0) {
    }

    private static TrackBundle parseTfhd(ParsableByteArray parsableByteArray0, SparseArray sparseArray0, int v) {
    }

    private static void parseTraf(ContainerAtom atom$ContainerAtom0, SparseArray sparseArray0, int v, byte[] arr_b) throws ParserException {
    }

    private static Pair parseTrex(ParsableByteArray parsableByteArray0) {
        parsableByteArray0.setPosition(12);
        return Pair.create(Integer.valueOf(parsableByteArray0.readInt()), new DefaultSampleValues(parsableByteArray0.readUnsignedIntToInt() - 1, parsableByteArray0.readUnsignedIntToInt(), parsableByteArray0.readUnsignedIntToInt(), parsableByteArray0.readInt()));
    }

    private static void parseTrun(TrackBundle fragmentedMp4Extractor$TrackBundle0, long v, int v1, ParsableByteArray parsableByteArray0) {
    }

    private static void parseUuid(ParsableByteArray parsableByteArray0, TrackFragment trackFragment0, byte[] arr_b) throws ParserException {
    }

    private void processAtomEnded(long v) throws ParserException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    private boolean readAtomHeader(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private void readAtomPayload(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private void readEncryptionData(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private boolean readSample(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    private static boolean shouldParseContainerAtom(int v) {
        return v == Atom.TYPE_moov || v == Atom.TYPE_trak || v == Atom.TYPE_mdia || v == Atom.TYPE_minf || v == Atom.TYPE_stbl || v == Atom.TYPE_moof || v == Atom.TYPE_traf || v == Atom.TYPE_mvex || v == Atom.TYPE_edts;
    }

    private static boolean shouldParseLeafAtom(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

