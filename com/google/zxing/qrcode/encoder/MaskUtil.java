package com.google.zxing.qrcode.encoder;

final class MaskUtil {
    private static final int N1;
    private static final int N2;
    private static final int N3;
    private static final int N4;

    static int applyMaskPenaltyRule1(ByteMatrix byteMatrix0) {
    }

    private static int applyMaskPenaltyRule1Internal(ByteMatrix byteMatrix0, boolean z) {
        int v = z ? byteMatrix0.getHeight() : byteMatrix0.getWidth();
        int v1 = z ? byteMatrix0.getWidth() : byteMatrix0.getHeight();
        byte[][] arr2_b = byteMatrix0.getArray();
        int v3 = 0;
        for(int v2 = 0; v2 < v; ++v2) {
            int v4 = v3;
            int v6 = 0;
            int v7 = -1;
            for(int v5 = 0; v5 < v1; ++v5) {
                int v8 = z ? arr2_b[v2][v5] : arr2_b[v5][v2];
                if(v8 == v7) {
                    ++v6;
                }
                else {
                    if(v6 >= 5) {
                        v4 += v6 - 2;
                    }
                    v6 = 1;
                    v7 = v8;
                }
            }
            if(v6 >= 5) {
                v4 += v6 - 2;
            }
            v3 = v4;
        }
        return v3;
    }

    static int applyMaskPenaltyRule2(ByteMatrix byteMatrix0) {
    }

    static int applyMaskPenaltyRule3(ByteMatrix byteMatrix0) {
    }

    static int applyMaskPenaltyRule4(ByteMatrix byteMatrix0) {
        byte[][] arr2_b = byteMatrix0.getArray();
        int v = byteMatrix0.getWidth();
        int v1 = byteMatrix0.getHeight();
        int v2 = 0;
        int v3;
        for(v3 = 0; v2 < v1; v3 = v4) {
            byte[] arr_b = arr2_b[v2];
            int v4 = v3;
            for(int v5 = 0; v5 < v; ++v5) {
                if(arr_b[v5] == 1) {
                    ++v4;
                }
            }
            ++v2;
        }
        int v6 = byteMatrix0.getHeight() * byteMatrix0.getWidth();
        return Math.abs((v3 << 1) - v6) * 10 / v6 * 10;
    }

    static boolean getDataMaskBit(int v, int v1, int v2) {
    }

    private static boolean isWhiteHorizontal(byte[] arr_b, int v, int v1) {
    }

    private static boolean isWhiteVertical(byte[][] arr2_b, int v, int v1, int v2) {
    }
}

