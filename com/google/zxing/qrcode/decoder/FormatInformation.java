package com.google.zxing.qrcode.decoder;

final class FormatInformation {
    private static final int[][] FORMAT_INFO_DECODE_LOOKUP;
    private static final int FORMAT_INFO_MASK_QR;
    private final byte dataMask;
    private final ErrorCorrectionLevel errorCorrectionLevel;

    static {
        FormatInformation.FORMAT_INFO_DECODE_LOOKUP = new int[][]{new int[]{0x5412, 0}, new int[]{20773, 1}, new int[]{0x5E7C, 2}, new int[]{0x5B4B, 3}, new int[]{0x45F9, 4}, new int[]{0x40CE, 5}, new int[]{0x4F97, 6}, new int[]{0x4AA0, 7}, new int[]{30660, 8}, new int[]{0x72F3, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{0x662F, 12}, new int[]{0x6318, 13}, new int[]{0x6C41, 14}, new int[]{0x6976, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{0xD0C, 22}, new int[]{2107, 23}, new int[]{0x355F, 24}, new int[]{0x3068, 25}, new int[]{0x3F31, 26}, new int[]{0x3A06, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{0x2EDA, 30}, new int[]{0x2BED, 0x1F}};
    }

    private FormatInformation(int v) {
    }

    static FormatInformation decodeFormatInformation(int v, int v1) {
    }

    private static FormatInformation doDecodeFormatInformation(int v, int v1) {
        int[][] arr2_v = FormatInformation.FORMAT_INFO_DECODE_LOOKUP;
        int v2 = 0;
        int v3 = 0x7FFFFFFF;
        int v4 = 0;
        while(v2 < arr2_v.length) {
            int[] arr_v = arr2_v[v2];
            int v5 = arr_v[0];
            if(v5 != v && v5 != v1) {
                int v6 = FormatInformation.numBitsDiffering(v, v5);
                if(v6 < v3) {
                    v4 = arr_v[1];
                    v3 = v6;
                }
                if(v != v1) {
                    int v7 = FormatInformation.numBitsDiffering(v1, v5);
                    if(v7 < v3) {
                        v4 = arr_v[1];
                        v3 = v7;
                    }
                }
                ++v2;
                continue;
            }
            return new FormatInformation(arr_v[1]);
        }
        return v3 > 3 ? null : new FormatInformation(v4);
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof FormatInformation) ? false : this.errorCorrectionLevel == ((FormatInformation)object0).errorCorrectionLevel && this.dataMask == ((FormatInformation)object0).dataMask;
    }

    byte getDataMask() {
    }

    ErrorCorrectionLevel getErrorCorrectionLevel() {
    }

    @Override
    public int hashCode() {
    }

    static int numBitsDiffering(int v, int v1) {
    }
}

