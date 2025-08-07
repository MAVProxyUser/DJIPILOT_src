package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;

public final class Version {
    static final class ECB {
        private final int count;
        private final int dataCodewords;

        private ECB(int v, int v1) {
        }

        ECB(int v, int v1, com.google.zxing.datamatrix.decoder.Version.1 version$10) {
        }

        int getCount() {
        }

        int getDataCodewords() {
            return this.dataCodewords;
        }
    }

    static final class ECBlocks {
        private final ECB[] ecBlocks;
        private final int ecCodewords;

        private ECBlocks(int v, ECB version$ECB0) {
        }

        ECBlocks(int v, ECB version$ECB0, com.google.zxing.datamatrix.decoder.Version.1 version$10) {
        }

        private ECBlocks(int v, ECB version$ECB0, ECB version$ECB1) {
        }

        ECBlocks(int v, ECB version$ECB0, ECB version$ECB1, com.google.zxing.datamatrix.decoder.Version.1 version$10) {
        }

        ECB[] getECBlocks() {
            return this.ecBlocks;
        }

        int getECCodewords() {
        }
    }

    private static final Version[] VERSIONS;
    private final int dataRegionSizeColumns;
    private final int dataRegionSizeRows;
    private final ECBlocks ecBlocks;
    private final int symbolSizeColumns;
    private final int symbolSizeRows;
    private final int totalCodewords;
    private final int versionNumber;

    static {
    }

    private Version(int v, int v1, int v2, int v3, int v4, ECBlocks version$ECBlocks0) {
        this.versionNumber = v;
        this.symbolSizeRows = v1;
        this.symbolSizeColumns = v2;
        this.dataRegionSizeRows = v3;
        this.dataRegionSizeColumns = v4;
        this.ecBlocks = version$ECBlocks0;
        int v5 = version$ECBlocks0.getECCodewords();
        ECB[] arr_version$ECB = version$ECBlocks0.getECBlocks();
        int v7 = 0;
        for(int v6 = 0; v6 < arr_version$ECB.length; ++v6) {
            ECB version$ECB0 = arr_version$ECB[v6];
            v7 += version$ECB0.getCount() * (version$ECB0.getDataCodewords() + v5);
        }
        this.totalCodewords = v7;
    }

    private static Version[] buildVersions() {
    }

    public int getDataRegionSizeColumns() {
        return this.dataRegionSizeColumns;
    }

    public int getDataRegionSizeRows() {
    }

    ECBlocks getECBlocks() {
    }

    public int getSymbolSizeColumns() {
    }

    public int getSymbolSizeRows() {
    }

    public int getTotalCodewords() {
    }

    public static Version getVersionForDimensions(int v, int v1) throws FormatException {
    }

    public int getVersionNumber() {
    }

    @Override
    public String toString() {
    }

    class com.google.zxing.datamatrix.decoder.Version.1 {
    }

}

