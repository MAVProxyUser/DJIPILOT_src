package com.google.android.exoplayer.util;

import java.nio.ByteBuffer;

public final class NalUnitUtil {
    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int v, int v1, boolean z) {
        }
    }

    public static final class SpsData {
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthAspectRatio;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int v, int v1, int v2, float f, boolean z, boolean z1, int v3, int v4, int v5, boolean z2) {
        }
    }

    public static final float[] ASPECT_RATIO_IDC_VALUES;
    public static final int EXTENDED_SAR;
    public static final byte[] NAL_START_CODE;
    private static final int NAL_UNIT_TYPE_SPS;
    private static final String TAG;
    private static int[] scratchEscapePositions;
    private static final Object scratchEscapePositionsLock;

    static {
    }

    public static void clearPrefixFlags(boolean[] arr_z) {
    }

    public static void discardToSps(ByteBuffer byteBuffer0) {
    }

    public static int findNalUnit(byte[] arr_b, int v, int v1, boolean[] arr_z) {
    }

    private static int findNextUnescapeIndex(byte[] arr_b, int v, int v1) {
    }

    public static int getH265NalUnitType(byte[] arr_b, int v) {
    }

    public static int getNalUnitType(byte[] arr_b, int v) {
    }

    public static byte[] parseChildNalUnit(ParsableByteArray parsableByteArray0) {
    }

    public static PpsData parsePpsNalUnit(ParsableBitArray parsableBitArray0) {
        int v = parsableBitArray0.readUnsignedExpGolombCodedInt();
        int v1 = parsableBitArray0.readUnsignedExpGolombCodedInt();
        parsableBitArray0.skipBits(1);
        return new PpsData(v, v1, parsableBitArray0.readBit());
    }

    public static SpsData parseSpsNalUnit(ParsableBitArray parsableBitArray0) {
    }

    private static void skipScalingList(ParsableBitArray parsableBitArray0, int v) {
    }

    public static int unescapeStream(byte[] arr_b, int v) {
    }
}

