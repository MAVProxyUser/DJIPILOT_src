package com.google.zxing.datamatrix.encoder;

final class TextEncoder extends C40Encoder {
    @Override  // com.google.zxing.datamatrix.encoder.C40Encoder
    int encodeChar(char c, StringBuilder stringBuilder0) {
    }

    @Override  // com.google.zxing.datamatrix.encoder.C40Encoder
    public int getEncodingMode() {
        return 2;
    }
}

