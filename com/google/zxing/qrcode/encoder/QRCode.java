package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;

public final class QRCode {
    public static final int NUM_MASK_PATTERNS;
    private ErrorCorrectionLevel ecLevel;
    private int maskPattern;
    private ByteMatrix matrix;
    private Mode mode;
    private Version version;

    public ErrorCorrectionLevel getECLevel() {
        return this.ecLevel;
    }

    public int getMaskPattern() {
    }

    public ByteMatrix getMatrix() {
    }

    public Mode getMode() {
    }

    public Version getVersion() {
    }

    public static boolean isValidMaskPattern(int v) {
    }

    public void setECLevel(ErrorCorrectionLevel errorCorrectionLevel0) {
    }

    public void setMaskPattern(int v) {
    }

    public void setMatrix(ByteMatrix byteMatrix0) {
    }

    public void setMode(Mode mode0) {
    }

    public void setVersion(Version version0) {
    }

    @Override
    public String toString() {
    }
}

