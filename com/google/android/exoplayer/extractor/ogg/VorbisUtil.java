package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.util.ParsableByteArray;

final class VorbisUtil {
    public static final class CodeBook {
        public final int dimensions;
        public final int entries;
        public final boolean isOrdered;
        public final long[] lengthMap;
        public final int lookupType;

        public CodeBook(int v, int v1, long[] arr_v, int v2, boolean z) {
        }
    }

    public static final class CommentHeader {
        public final String[] comments;
        public final int length;
        public final String vendor;

        public CommentHeader(String s, String[] arr_s, int v) {
        }
    }

    public static final class Mode {
        public final boolean blockFlag;
        public final int mapping;
        public final int transformType;
        public final int windowType;

        public Mode(boolean z, int v, int v1, int v2) {
        }
    }

    public static final class VorbisIdHeader {
        public final int bitrateMax;
        public final int bitrateMin;
        public final int bitrateNominal;
        public final int blockSize0;
        public final int blockSize1;
        public final int channels;
        public final byte[] data;
        public final boolean framingFlag;
        public final long sampleRate;
        public final long version;

        public VorbisIdHeader(long v, int v1, long v2, int v3, int v4, int v5, int v6, int v7, boolean z, byte[] arr_b) {
        }

        public int getApproximateBitrate() {
        }
    }

    private static final String TAG;

    public static int iLog(int v) {
    }

    private static long mapType1QuantValues(long v, long v1) {
    }

    private static CodeBook readBook(VorbisBitArray vorbisBitArray0) throws ParserException {
    }

    private static void readFloors(VorbisBitArray vorbisBitArray0) throws ParserException {
    }

    private static void readMappings(int v, VorbisBitArray vorbisBitArray0) throws ParserException {
    }

    private static Mode[] readModes(VorbisBitArray vorbisBitArray0) {
    }

    private static void readResidues(VorbisBitArray vorbisBitArray0) throws ParserException {
        int v = vorbisBitArray0.readBits(6) + 1;
        int v1 = 0;
        while(v1 < v) {
            if(vorbisBitArray0.readBits(16) <= 2) {
                vorbisBitArray0.skipBits(24);
                vorbisBitArray0.skipBits(24);
                vorbisBitArray0.skipBits(24);
                int v2 = vorbisBitArray0.readBits(6) + 1;
                vorbisBitArray0.skipBits(8);
                int[] arr_v = new int[v2];
                for(int v3 = 0; v3 < v2; ++v3) {
                    int v4 = vorbisBitArray0.readBits(3);
                    arr_v[v3] = (vorbisBitArray0.readBit() ? vorbisBitArray0.readBits(5) : 0) * 8 + v4;
                }
                for(int v5 = 0; v5 < v2; ++v5) {
                    for(int v6 = 0; v6 < 8; ++v6) {
                        if((arr_v[v5] & 1 << v6) != 0) {
                            vorbisBitArray0.skipBits(8);
                        }
                    }
                }
                ++v1;
                continue;
            }
            throw new ParserException("residueType greater than 2 is not decodable");
        }
    }

    public static CommentHeader readVorbisCommentHeader(ParsableByteArray parsableByteArray0) throws ParserException {
    }

    public static VorbisIdHeader readVorbisIdentificationHeader(ParsableByteArray parsableByteArray0) throws ParserException {
    }

    public static Mode[] readVorbisModes(ParsableByteArray parsableByteArray0, int v) throws ParserException {
    }

    public static boolean verifyVorbisHeaderCapturePattern(int v, ParsableByteArray parsableByteArray0, boolean z) throws ParserException {
        if(parsableByteArray0.readUnsignedByte() != v) {
            if(z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(v));
        }
        if(parsableByteArray0.readUnsignedByte() == 0x76 && parsableByteArray0.readUnsignedByte() == 0x6F && parsableByteArray0.readUnsignedByte() == 0x72 && parsableByteArray0.readUnsignedByte() == 98 && parsableByteArray0.readUnsignedByte() == 105 && parsableByteArray0.readUnsignedByte() == 0x73) {
            return true;
        }
        if(z) {
            return false;
        }
        throw new ParserException("expected characters \'vorbis\'");
    }
}

