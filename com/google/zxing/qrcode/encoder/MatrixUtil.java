package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Version;

final class MatrixUtil {
    private static final int[][] POSITION_ADJUSTMENT_PATTERN;
    private static final int[][] POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE;
    private static final int[][] POSITION_DETECTION_PATTERN;
    private static final int[][] TYPE_INFO_COORDINATES;
    private static final int TYPE_INFO_MASK_PATTERN;
    private static final int TYPE_INFO_POLY;
    private static final int VERSION_INFO_POLY;

    static {
        MatrixUtil.POSITION_DETECTION_PATTERN = new int[][]{new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
        MatrixUtil.POSITION_ADJUSTMENT_PATTERN = new int[][]{new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
        MatrixUtil.POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE = new int[][]{new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 0x20, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 0x30, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 0x20, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 0x72, -1, -1}, new int[]{6, 34, 62, 90, 0x76, -1, -1}, new int[]{6, 26, 50, 74, 98, 0x7A, -1}, new int[]{6, 30, 54, 78, 102, 0x7E, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 0x86, -1}, new int[]{6, 34, 60, 86, 0x70, 0x8A, -1}, new int[]{6, 30, 58, 86, 0x72, 0x8E, -1}, new int[]{6, 34, 62, 90, 0x76, 0x92, -1}, new int[]{6, 30, 54, 78, 102, 0x7E, 150}, new int[]{6, 24, 50, 76, 102, 0x80, 0x9A}, new int[]{6, 28, 54, 80, 106, 0x84, 0x9E}, new int[]{6, 0x20, 58, 84, 110, 0x88, 0xA2}, new int[]{6, 26, 54, 82, 110, 0x8A, 0xA6}, new int[]{6, 30, 58, 86, 0x72, 0x8E, 170}};
        MatrixUtil.TYPE_INFO_COORDINATES = new int[][]{new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    }

    static void buildMatrix(BitArray bitArray0, ErrorCorrectionLevel errorCorrectionLevel0, Version version0, int v, ByteMatrix byteMatrix0) throws WriterException {
    }

    static int calculateBCHCode(int v, int v1) {
    }

    static void clearMatrix(ByteMatrix byteMatrix0) {
    }

    static void embedBasicPatterns(Version version0, ByteMatrix byteMatrix0) throws WriterException {
    }

    private static void embedDarkDotAtLeftBottomCorner(ByteMatrix byteMatrix0) throws WriterException {
    }

    static void embedDataBits(BitArray bitArray0, int v, ByteMatrix byteMatrix0) throws WriterException {
    }

    private static void embedHorizontalSeparationPattern(int v, int v1, ByteMatrix byteMatrix0) throws WriterException {
    }

    private static void embedPositionAdjustmentPattern(int v, int v1, ByteMatrix byteMatrix0) {
    }

    private static void embedPositionDetectionPattern(int v, int v1, ByteMatrix byteMatrix0) {
        for(int v2 = 0; v2 < 7; ++v2) {
            int[] arr_v = MatrixUtil.POSITION_DETECTION_PATTERN[v2];
            for(int v3 = 0; v3 < 7; ++v3) {
                byteMatrix0.set(v + v3, v1 + v2, arr_v[v3]);
            }
        }
    }

    private static void embedPositionDetectionPatternsAndSeparators(ByteMatrix byteMatrix0) throws WriterException {
        int v = MatrixUtil.POSITION_DETECTION_PATTERN[0].length;
        MatrixUtil.embedPositionDetectionPattern(0, 0, byteMatrix0);
        MatrixUtil.embedPositionDetectionPattern(byteMatrix0.getWidth() - v, 0, byteMatrix0);
        MatrixUtil.embedPositionDetectionPattern(0, byteMatrix0.getWidth() - v, byteMatrix0);
        MatrixUtil.embedHorizontalSeparationPattern(0, 7, byteMatrix0);
        MatrixUtil.embedHorizontalSeparationPattern(byteMatrix0.getWidth() - 8, 7, byteMatrix0);
        MatrixUtil.embedHorizontalSeparationPattern(0, byteMatrix0.getWidth() - 8, byteMatrix0);
        MatrixUtil.embedVerticalSeparationPattern(7, 0, byteMatrix0);
        MatrixUtil.embedVerticalSeparationPattern(byteMatrix0.getHeight() - 8, 0, byteMatrix0);
        MatrixUtil.embedVerticalSeparationPattern(7, byteMatrix0.getHeight() - 7, byteMatrix0);
    }

    private static void embedTimingPatterns(ByteMatrix byteMatrix0) {
    }

    static void embedTypeInfo(ErrorCorrectionLevel errorCorrectionLevel0, int v, ByteMatrix byteMatrix0) throws WriterException {
    }

    private static void embedVerticalSeparationPattern(int v, int v1, ByteMatrix byteMatrix0) throws WriterException {
    }

    static int findMSBSet(int v) {
    }

    private static boolean isEmpty(int v) {
    }

    static void makeTypeInfoBits(ErrorCorrectionLevel errorCorrectionLevel0, int v, BitArray bitArray0) throws WriterException {
    }

    static void makeVersionInfoBits(Version version0, BitArray bitArray0) throws WriterException {
    }

    private static void maybeEmbedPositionAdjustmentPatterns(Version version0, ByteMatrix byteMatrix0) {
    }

    static void maybeEmbedVersionInfo(Version version0, ByteMatrix byteMatrix0) throws WriterException {
        if(version0.getVersionNumber() < 7) {
            return;
        }
        BitArray bitArray0 = new BitArray();
        MatrixUtil.makeVersionInfoBits(version0, bitArray0);
        int v1 = 0;
        for(int v = 17; v1 < 6; v = v2) {
            int v2 = v;
            for(int v3 = 0; v3 < 3; ++v3) {
                boolean z = bitArray0.get(v2);
                --v2;
                byteMatrix0.set(v1, byteMatrix0.getHeight() - 11 + v3, z);
                byteMatrix0.set(byteMatrix0.getHeight() - 11 + v3, v1, z);
            }
            ++v1;
        }
    }
}

