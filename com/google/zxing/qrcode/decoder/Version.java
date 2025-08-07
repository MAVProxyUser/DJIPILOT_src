package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

public final class Version {
    public static final class ECB {
        private final int count;
        private final int dataCodewords;

        ECB(int v, int v1) {
        }

        public int getCount() {
        }

        public int getDataCodewords() {
            return this.dataCodewords;
        }
    }

    public static final class ECBlocks {
        private final ECB[] ecBlocks;
        private final int ecCodewordsPerBlock;

        ECBlocks(int v, ECB[] arr_version$ECB) {
        }

        public ECB[] getECBlocks() {
        }

        public int getECCodewordsPerBlock() {
        }

        public int getNumBlocks() {
        }

        public int getTotalECCodewords() {
        }
    }

    private static final Version[] VERSIONS;
    private static final int[] VERSION_DECODE_INFO;
    private final int[] alignmentPatternCenters;
    private final ECBlocks[] ecBlocks;
    private final int totalCodewords;
    private final int versionNumber;

    static {
        Version.VERSION_DECODE_INFO = new int[]{0x7C94, 0x85BC, 0x9A99, 0xA4D3, 0xBBF6, 51042, 0xD847, 0xE60D, 0xF928, 0x10B78, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 0x1B08E, 0x1CC1A, 0x1D33F, 0x1ED75, 0x1F250, 0x209D5, 0x216F0, 0x228BA, 0x2379F, 0x24B0B, 0x2542E, 158308, 161089, 167017};
        Version.VERSIONS = Version.buildVersions();
    }

    private Version(int v, int[] arr_v, ECBlocks[] arr_version$ECBlocks) {
        this.versionNumber = v;
        this.alignmentPatternCenters = arr_v;
        this.ecBlocks = arr_version$ECBlocks;
        int v2 = arr_version$ECBlocks[0].getECCodewordsPerBlock();
        ECB[] arr_version$ECB = arr_version$ECBlocks[0].getECBlocks();
        int v3 = 0;
        for(int v1 = 0; v1 < arr_version$ECB.length; ++v1) {
            ECB version$ECB0 = arr_version$ECB[v1];
            v3 += version$ECB0.getCount() * (version$ECB0.getDataCodewords() + v2);
        }
        this.totalCodewords = v3;
    }

    BitMatrix buildFunctionPattern() {
        int v = this.getDimensionForVersion();
        BitMatrix bitMatrix0 = new BitMatrix(v);
        bitMatrix0.setRegion(0, 0, 9, 9);
        bitMatrix0.setRegion(v - 8, 0, 8, 9);
        bitMatrix0.setRegion(0, v - 8, 9, 8);
        for(int v1 = 0; v1 < this.alignmentPatternCenters.length; ++v1) {
            int v2 = this.alignmentPatternCenters[v1] - 2;
            for(int v3 = 0; v3 < this.alignmentPatternCenters.length; ++v3) {
                if((v1 != 0 || v3 != 0 && v3 != this.alignmentPatternCenters.length - 1) && (v1 != this.alignmentPatternCenters.length - 1 || v3 != 0)) {
                    bitMatrix0.setRegion(this.alignmentPatternCenters[v3] - 2, v2, 5, 5);
                }
            }
        }
        bitMatrix0.setRegion(6, 9, 1, v - 17);
        bitMatrix0.setRegion(9, 6, v - 17, 1);
        if(this.versionNumber > 6) {
            bitMatrix0.setRegion(v - 11, 0, 3, 6);
            bitMatrix0.setRegion(0, v - 11, 6, 3);
        }
        return bitMatrix0;
    }

    private static Version[] buildVersions() {
    }

    static Version decodeVersionInformation(int v) {
    }

    public int[] getAlignmentPatternCenters() {
    }

    public int getDimensionForVersion() {
    }

    public ECBlocks getECBlocksForLevel(ErrorCorrectionLevel errorCorrectionLevel0) {
    }

    public static Version getProvisionalVersionForDimension(int v) throws FormatException {
        if(v % 4 == 1) {
            try {
                return Version.getVersionForNumber((v - 17) / 4);
            }
            catch(IllegalArgumentException unused_ex) {
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public int getTotalCodewords() {
    }

    public static Version getVersionForNumber(int v) {
    }

    public int getVersionNumber() {
        return this.versionNumber;
    }

    @Override
    public String toString() {
    }
}

