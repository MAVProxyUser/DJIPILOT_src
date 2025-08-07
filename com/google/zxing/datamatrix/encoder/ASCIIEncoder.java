package com.google.zxing.datamatrix.encoder;

final class ASCIIEncoder implements Encoder {
    @Override  // com.google.zxing.datamatrix.encoder.Encoder
    public void encode(EncoderContext encoderContext0) {
    }

    private static char encodeASCIIDigits(char c, char c1) {
        if((HighLevelEncoder.isDigit(c)) && (HighLevelEncoder.isDigit(c1))) {
            return (char)((c - 0x30) * 10 + (c1 - 0x30) + 130);
        }
        throw new IllegalArgumentException("not digits: " + c + c1);
    }

    @Override  // com.google.zxing.datamatrix.encoder.Encoder
    public int getEncodingMode() {
    }
}

