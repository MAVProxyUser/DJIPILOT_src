package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

final class BitMatrixParser {
    private final BitMatrix bitMatrix;
    private boolean mirror;
    private FormatInformation parsedFormatInfo;
    private Version parsedVersion;

    BitMatrixParser(BitMatrix bitMatrix0) throws FormatException {
    }

    private int copyBit(int v, int v1, int v2) {
    }

    void mirror() {
    }

    byte[] readCodewords() throws FormatException {
    }

    FormatInformation readFormatInformation() throws FormatException {
    }

    Version readVersion() throws FormatException {
    }

    void remask() {
    }

    void setMirror(boolean z) {
    }
}

