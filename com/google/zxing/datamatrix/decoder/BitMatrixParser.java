package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

final class BitMatrixParser {
    private final BitMatrix mappingBitMatrix;
    private final BitMatrix readMappingMatrix;
    private final Version version;

    BitMatrixParser(BitMatrix bitMatrix0) throws FormatException {
    }

    private BitMatrix extractDataRegion(BitMatrix bitMatrix0) {
    }

    Version getVersion() {
    }

    byte[] readCodewords() throws FormatException {
    }

    private int readCorner1(int v, int v1) {
    }

    private int readCorner2(int v, int v1) {
        int v2 = this.readModule(v - 3, 0, v, v1) << 1;
        if(this.readModule(v - 2, 0, v, v1)) {
            v2 |= 1;
        }
        int v3 = this.readModule(v - 1, 0, v, v1) ? v2 << 1 | 1 : v2 << 1;
        int v4 = this.readModule(0, v1 - 4, v, v1) ? v3 << 1 | 1 : v3 << 1;
        int v5 = this.readModule(0, v1 - 3, v, v1) ? v4 << 1 | 1 : v4 << 1;
        int v6 = this.readModule(0, v1 - 2, v, v1) ? v5 << 1 | 1 : v5 << 1;
        int v7 = this.readModule(0, v1 - 1, v, v1) ? v6 << 1 | 1 : v6 << 1;
        return this.readModule(1, v1 - 1, v, v1) ? v7 << 1 | 1 : v7 << 1;
    }

    private int readCorner3(int v, int v1) {
    }

    private int readCorner4(int v, int v1) {
    }

    private boolean readModule(int v, int v1, int v2, int v3) {
    }

    private int readUtah(int v, int v1, int v2, int v3) {
    }

    private static Version readVersion(BitMatrix bitMatrix0) throws FormatException {
    }
}

