package com.dji.scan.zxing;

public final class IntentResult {
    private final String formatName;
    private final String hmS;
    private final String hmT;
    private final String hmU;
    private final Integer orientation;
    private final byte[] rawBytes;

    IntentResult() {
    }

    IntentResult(String s, String s1, byte[] arr_b, Integer integer0, String s2, String s3) {
    }

    public String cbN() {
    }

    public Integer cbO() {
        return this.orientation;
    }

    public String cbP() {
        return this.hmT;
    }

    public String cbQ() {
    }

    public String getFormatName() {
    }

    public byte[] getRawBytes() {
    }

    @Override
    public String toString() {
        return this.rawBytes == null ? "Format: " + this.formatName + '\n' + "Contents: " + this.hmS + '\n' + "Raw bytes: (" + 0 + " bytes)\nOrientation: " + this.orientation + '\n' + "EC level: " + this.hmT + '\n' + "Barcode image: " + this.hmU + '\n' : "Format: " + this.formatName + '\n' + "Contents: " + this.hmS + '\n' + "Raw bytes: (" + this.rawBytes.length + " bytes)\nOrientation: " + this.orientation + '\n' + "EC level: " + this.hmT + '\n' + "Barcode image: " + this.hmU + '\n';
    }
}

