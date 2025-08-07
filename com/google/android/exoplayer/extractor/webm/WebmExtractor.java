package com.google.android.exoplayer.extractor.webm;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.LongArray;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class WebmExtractor implements Extractor {
    final class InnerEbmlReaderOutput implements EbmlReaderOutput {
        private InnerEbmlReaderOutput(WebmExtractor webmExtractor0) {
        }

        InnerEbmlReaderOutput(WebmExtractor webmExtractor0, com.google.android.exoplayer.extractor.webm.WebmExtractor.1 webmExtractor$10) {
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void binaryElement(int v, int v1, ExtractorInput extractorInput0) throws IOException, InterruptedException {
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void endMasterElement(int v) throws ParserException {
            WebmExtractor.this.endMasterElement(v);
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void floatElement(int v, double f) throws ParserException {
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public int getElementType(int v) {
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void integerElement(int v, long v1) throws ParserException {
            WebmExtractor.this.integerElement(v, v1);
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public boolean isLevel1Element(int v) {
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void startMasterElement(int v, long v1, long v2) throws ParserException {
        }

        @Override  // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void stringElement(int v, String s) throws ParserException {
        }
    }

    static final class Track {
        private static final int DISPLAY_UNIT_PIXELS;
        public int audioBitDepth;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public byte[] encryptionKeyId;
        public boolean hasContentEncryption;
        public int height;
        private String language;
        public int nalUnitLengthFieldLength;
        public int number;
        public TrackOutput output;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int type;
        public int width;

        private Track() {
        }

        Track(com.google.android.exoplayer.extractor.webm.WebmExtractor.1 webmExtractor$10) {
        }

        static String access$202(Track webmExtractor$Track0, String s) {
        }

        public void initializeOutput(ExtractorOutput extractorOutput0, int v, long v1) throws ParserException {
        }

        private static Pair parseAvcCodecPrivate(ParsableByteArray parsableByteArray0) throws ParserException {
        }

        private static List parseFourCcVc1Private(ParsableByteArray parsableByteArray0) throws ParserException {
        }

        private static Pair parseHevcCodecPrivate(ParsableByteArray parsableByteArray0) throws ParserException {
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray0) throws ParserException {
        }

        private static List parseVorbisCodecPrivate(byte[] arr_b) throws ParserException {
        }
    }

    private static final int BLOCK_STATE_DATA;
    private static final int BLOCK_STATE_HEADER;
    private static final int BLOCK_STATE_START;
    private static final String CODEC_ID_AAC;
    private static final String CODEC_ID_AC3;
    private static final String CODEC_ID_ACM;
    private static final String CODEC_ID_DTS;
    private static final String CODEC_ID_DTS_EXPRESS;
    private static final String CODEC_ID_DTS_LOSSLESS;
    private static final String CODEC_ID_E_AC3;
    private static final String CODEC_ID_FLAC;
    private static final String CODEC_ID_FOURCC;
    private static final String CODEC_ID_H264;
    private static final String CODEC_ID_H265;
    private static final String CODEC_ID_MP3;
    private static final String CODEC_ID_MPEG2;
    private static final String CODEC_ID_MPEG4_AP;
    private static final String CODEC_ID_MPEG4_ASP;
    private static final String CODEC_ID_MPEG4_SP;
    private static final String CODEC_ID_OPUS;
    private static final String CODEC_ID_PCM_INT_LIT;
    private static final String CODEC_ID_PGS;
    private static final String CODEC_ID_SUBRIP;
    private static final String CODEC_ID_TRUEHD;
    private static final String CODEC_ID_VOBSUB;
    private static final String CODEC_ID_VORBIS;
    private static final String CODEC_ID_VP8;
    private static final String CODEC_ID_VP9;
    private static final String DOC_TYPE_MATROSKA;
    private static final String DOC_TYPE_WEBM;
    private static final int ENCRYPTION_IV_SIZE;
    private static final int FOURCC_COMPRESSION_VC1;
    private static final int ID_AUDIO;
    private static final int ID_AUDIO_BIT_DEPTH;
    private static final int ID_BLOCK;
    private static final int ID_BLOCK_DURATION;
    private static final int ID_BLOCK_GROUP;
    private static final int ID_CHANNELS;
    private static final int ID_CLUSTER;
    private static final int ID_CODEC_DELAY;
    private static final int ID_CODEC_ID;
    private static final int ID_CODEC_PRIVATE;
    private static final int ID_CONTENT_COMPRESSION;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS;
    private static final int ID_CONTENT_ENCODING;
    private static final int ID_CONTENT_ENCODINGS;
    private static final int ID_CONTENT_ENCODING_ORDER;
    private static final int ID_CONTENT_ENCODING_SCOPE;
    private static final int ID_CONTENT_ENCRYPTION;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID;
    private static final int ID_CUES;
    private static final int ID_CUE_CLUSTER_POSITION;
    private static final int ID_CUE_POINT;
    private static final int ID_CUE_TIME;
    private static final int ID_CUE_TRACK_POSITIONS;
    private static final int ID_DEFAULT_DURATION;
    private static final int ID_DISPLAY_HEIGHT;
    private static final int ID_DISPLAY_UNIT;
    private static final int ID_DISPLAY_WIDTH;
    private static final int ID_DOC_TYPE;
    private static final int ID_DOC_TYPE_READ_VERSION;
    private static final int ID_DURATION;
    private static final int ID_EBML;
    private static final int ID_EBML_READ_VERSION;
    private static final int ID_INFO;
    private static final int ID_LANGUAGE;
    private static final int ID_PIXEL_HEIGHT;
    private static final int ID_PIXEL_WIDTH;
    private static final int ID_REFERENCE_BLOCK;
    private static final int ID_SAMPLING_FREQUENCY;
    private static final int ID_SEEK;
    private static final int ID_SEEK_HEAD;
    private static final int ID_SEEK_ID;
    private static final int ID_SEEK_POSITION;
    private static final int ID_SEEK_PRE_ROLL;
    private static final int ID_SEGMENT;
    private static final int ID_SEGMENT_INFO;
    private static final int ID_SIMPLE_BLOCK;
    private static final int ID_TIMECODE_SCALE;
    private static final int ID_TIME_CODE;
    private static final int ID_TRACKS;
    private static final int ID_TRACK_ENTRY;
    private static final int ID_TRACK_NUMBER;
    private static final int ID_TRACK_TYPE;
    private static final int ID_VIDEO;
    private static final int LACING_EBML;
    private static final int LACING_FIXED_SIZE;
    private static final int LACING_NONE;
    private static final int LACING_XIPH;
    private static final int MP3_MAX_INPUT_SIZE;
    private static final int OPUS_MAX_INPUT_SIZE;
    private static final byte[] SUBRIP_PREFIX;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET;
    private static final byte[] SUBRIP_TIMECODE_EMPTY;
    private static final int SUBRIP_TIMECODE_LENGTH;
    private static final int TRACK_TYPE_AUDIO;
    private static final int UNKNOWN;
    private static final int VORBIS_MAX_INPUT_SIZE;
    private static final int WAVE_FORMAT_EXTENSIBLE;
    private static final int WAVE_FORMAT_PCM;
    private static final int WAVE_FORMAT_SIZE;
    private static final UUID WAVE_SUBFORMAT_PCM;
    private long blockDurationUs;
    private int blockFlags;
    private int blockLacingSampleCount;
    private int blockLacingSampleIndex;
    private int[] blockLacingSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleRead;
    private boolean sampleSeenReferenceBlock;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentDrmInitData;
    private boolean sentSeekMap;
    private final ParsableByteArray subripSample;
    private long timecodeScale;
    private final SparseArray tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    static {
    }

    public WebmExtractor() {
        this(new DefaultEbmlReader());
    }

    WebmExtractor(EbmlReader ebmlReader0) {
    }

    static UUID access$300() {
    }

    void binaryElement(int v, int v1, ExtractorInput extractorInput0) throws IOException, InterruptedException {
        int v11;
        int[] arr_v;
        int v6;
        switch(v) {
            case 0xA1: 
            case 0xA3: {
                if(this.blockState == 0) {
                    this.blockTrackNumber = (int)this.varintReader.readUnsignedVarint(extractorInput0, false, true, 8);
                    this.blockTrackNumberLength = this.varintReader.getLastLength();
                    this.blockDurationUs = -1L;
                    this.blockState = 1;
                    this.scratch.reset();
                }
                Track webmExtractor$Track0 = (Track)this.tracks.get(this.blockTrackNumber);
                if(webmExtractor$Track0 == null) {
                    extractorInput0.skipFully(v1 - this.blockTrackNumberLength);
                    this.blockState = 0;
                    return;
                }
                if(this.blockState == 1) {
                    this.readScratch(extractorInput0, 3);
                    int v2 = (this.scratch.data[2] & 6) >> 1;
                    if(v2 == 0) {
                        this.blockLacingSampleCount = 1;
                        this.blockLacingSampleSizes = WebmExtractor.ensureArrayCapacity(this.blockLacingSampleSizes, 1);
                        this.blockLacingSampleSizes[0] = v1 - this.blockTrackNumberLength - 3;
                        goto label_88;
                    }
                    if(v == 0xA3) {
                        this.readScratch(extractorInput0, 4);
                        this.blockLacingSampleCount = (this.scratch.data[3] & 0xFF) + 1;
                        this.blockLacingSampleSizes = WebmExtractor.ensureArrayCapacity(this.blockLacingSampleSizes, this.blockLacingSampleCount);
                        if(v2 == 2) {
                            Arrays.fill(this.blockLacingSampleSizes, 0, this.blockLacingSampleCount, (v1 - this.blockTrackNumberLength - 4) / this.blockLacingSampleCount);
                            goto label_88;
                        }
                        if(v2 == 1) {
                            int v4 = 4;
                            int v5 = 0;
                            for(int v3 = 0; true; ++v3) {
                                v6 = this.blockLacingSampleCount;
                                if(v3 >= v6 - 1) {
                                    break;
                                }
                                this.blockLacingSampleSizes[v3] = 0;
                                do {
                                    ++v4;
                                    this.readScratch(extractorInput0, v4);
                                    int v7 = this.scratch.data[v4 - 1] & 0xFF;
                                    arr_v = this.blockLacingSampleSizes;
                                    arr_v[v3] += v7;
                                }
                                while(v7 == 0xFF);
                                v5 += arr_v[v3];
                            }
                            this.blockLacingSampleSizes[v6 - 1] = v1 - this.blockTrackNumberLength - v4 - v5;
                            goto label_88;
                        }
                        if(v2 == 3) {
                            int v8 = 0;
                            int v9 = 4;
                            int v10 = 0;
                            while(true) {
                            label_50:
                                v11 = this.blockLacingSampleCount;
                                if(v8 >= v11 - 1) {
                                    break;
                                }
                                this.blockLacingSampleSizes[v8] = 0;
                                ++v9;
                                this.readScratch(extractorInput0, v9);
                                int v12 = v9 - 1;
                                if(this.scratch.data[v12] != 0) {
                                    long v13 = 0L;
                                    for(int v14 = 0; v14 < 8; ++v14) {
                                        int v15 = 1 << 7 - v14;
                                        if((this.scratch.data[v12] & v15) != 0) {
                                            v9 += v14;
                                            this.readScratch(extractorInput0, v9);
                                            int v16 = v12 + 1;
                                            for(v13 = (long)(~v15 & (this.scratch.data[v12] & 0xFF)); v16 < v9; v13 = v17) {
                                                long v17 = ((long)(this.scratch.data[v16] & 0xFF)) | v13 << 8;
                                                ++v16;
                                            }
                                            if(v8 <= 0) {
                                                break;
                                            }
                                            v13 -= (1L << v14 * 7 + 6) - 1L;
                                            break;
                                        }
                                    }
                                    if(v13 >= 0xFFFFFFFF80000000L && v13 <= 0x7FFFFFFFL) {
                                        int v18 = (int)v13;
                                        int[] arr_v1 = this.blockLacingSampleSizes;
                                        if(v8 != 0) {
                                            v18 += arr_v1[v8 - 1];
                                        }
                                        arr_v1[v8] = v18;
                                        v10 += this.blockLacingSampleSizes[v8];
                                        ++v8;
                                        goto label_50;
                                    }
                                    throw new ParserException("EBML lacing sample size out of range.");
                                }
                                throw new ParserException("No valid varint length mask found");
                            }
                            this.blockLacingSampleSizes[v11 - 1] = v1 - this.blockTrackNumberLength - v9 - v10;
                        label_88:
                            this.blockTimeUs = this.clusterTimecodeUs + this.scaleTimecodeToUs(((long)(this.scratch.data[0] << 8 | this.scratch.data[1] & 0xFF)));
                            this.blockFlags = (webmExtractor$Track0.type == 2 || v == 0xA3 && (this.scratch.data[2] & 0x80) == 0x80 ? 1 : 0) | ((this.scratch.data[2] & 8) == 8 ? 0x8000000 : 0);
                            this.blockState = 2;
                            this.blockLacingSampleIndex = 0;
                            goto label_95;
                        }
                        throw new ParserException("Unexpected lacing value: " + v2);
                    }
                    throw new ParserException("Lacing only supported in SimpleBlocks.");
                }
            label_95:
                if(v == 0xA3) {
                    while(true) {
                        int v19 = this.blockLacingSampleIndex;
                        if(v19 >= this.blockLacingSampleCount) {
                            break;
                        }
                        this.writeSampleData(extractorInput0, webmExtractor$Track0, this.blockLacingSampleSizes[v19]);
                        this.commitSampleToOutput(webmExtractor$Track0, this.blockTimeUs + ((long)(this.blockLacingSampleIndex * webmExtractor$Track0.defaultSampleDurationNs / 1000)));
                        ++this.blockLacingSampleIndex;
                    }
                    this.blockState = 0;
                    return;
                }
                this.writeSampleData(extractorInput0, webmExtractor$Track0, this.blockLacingSampleSizes[0]);
                return;
            }
            case 0x4255: {
                Track webmExtractor$Track1 = this.currentTrack;
                webmExtractor$Track1.sampleStrippedBytes = new byte[v1];
                extractorInput0.readFully(webmExtractor$Track1.sampleStrippedBytes, 0, v1);
                return;
            }
            case 18402: {
                Track webmExtractor$Track2 = this.currentTrack;
                webmExtractor$Track2.encryptionKeyId = new byte[v1];
                extractorInput0.readFully(webmExtractor$Track2.encryptionKeyId, 0, v1);
                return;
            }
            case 0x53AB: {
                Arrays.fill(this.seekEntryIdBytes.data, 0);
                extractorInput0.readFully(this.seekEntryIdBytes.data, 4 - v1, v1);
                this.seekEntryIdBytes.setPosition(0);
                this.seekEntryId = (int)this.seekEntryIdBytes.readUnsignedInt();
                return;
            }
            case 25506: {
                Track webmExtractor$Track3 = this.currentTrack;
                webmExtractor$Track3.codecPrivate = new byte[v1];
                extractorInput0.readFully(webmExtractor$Track3.codecPrivate, 0, v1);
                return;
            }
            default: {
                throw new ParserException("Unexpected id: " + v);
            }
        }
    }

    private SeekMap buildSeekMap() {
    }

    private void commitSampleToOutput(Track webmExtractor$Track0, long v) {
    }

    void endMasterElement(int v) throws ParserException {
    }

    private static int[] ensureArrayCapacity(int[] arr_v, int v) {
    }

    void floatElement(int v, double f) {
    }

    int getElementType(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    void integerElement(int v, long v1) throws ParserException {
    }

    private static boolean isCodecSupported(String s) {
    }

    boolean isLevel1Element(int v) {
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder0, long v) {
        if(this.seekForCues) {
            this.seekPositionAfterBuildingCues = v;
            positionHolder0.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if(this.sentSeekMap) {
            long v1 = this.seekPositionAfterBuildingCues;
            if(v1 != -1L) {
                positionHolder0.position = v1;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    private void readScratch(ExtractorInput extractorInput0, int v) throws IOException, InterruptedException {
    }

    private int readToOutput(ExtractorInput extractorInput0, TrackOutput trackOutput0, int v) throws IOException, InterruptedException {
    }

    private void readToTarget(ExtractorInput extractorInput0, byte[] arr_b, int v, int v1) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    private void resetSample() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleStrippedBytes.reset();
    }

    private long scaleTimecodeToUs(long v) throws ParserException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    private static void setSubripSampleEndTimecode(byte[] arr_b, long v) {
        byte[] arr_b1;
        if(v == -1L) {
            arr_b1 = WebmExtractor.SUBRIP_TIMECODE_EMPTY;
        }
        else {
            long v1 = v - ((long)(((int)(v / 3600000000L)))) * 3600000000L;
            long v2 = v1 - ((long)(60000000 * ((int)(v1 / 60000000L))));
            arr_b1 = String.format(Locale.US, "%02d:%02d:%02d,%03d", ((int)(v / 3600000000L)), ((int)(v1 / 60000000L)), ((int)(v2 / 1000000L)), ((int)((v2 - ((long)(1000000 * ((int)(v2 / 1000000L))))) / 1000L))).getBytes();
        }
        System.arraycopy(arr_b1, 0, arr_b, 19, 12);
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    void startMasterElement(int v, long v1, long v2) throws ParserException {
    }

    void stringElement(int v, String s) throws ParserException {
    }

    private void writeSampleData(ExtractorInput extractorInput0, Track webmExtractor$Track0, int v) throws IOException, InterruptedException {
    }

    private void writeSubripSample(Track webmExtractor$Track0) {
    }

    class com.google.android.exoplayer.extractor.webm.WebmExtractor.1 {
    }

}

