package com.google.zxing.datamatrix.encoder;

class C40Encoder implements Encoder {
    private int backtrackOneCharacter(EncoderContext encoderContext0, StringBuilder stringBuilder0, StringBuilder stringBuilder1, int v) {
        int v1 = stringBuilder0.length();
        stringBuilder0.delete(v1 - v, v1);
        --encoderContext0.pos;
        encoderContext0.resetSymbolInfo();
        return this.encodeChar(encoderContext0.getCurrentChar(), stringBuilder1);
    }

    @Override  // com.google.zxing.datamatrix.encoder.Encoder
    public void encode(EncoderContext encoderContext0) {
    }

    int encodeChar(char c, StringBuilder stringBuilder0) {
    }

    private static String encodeToCodewords(CharSequence charSequence0, int v) {
    }

    @Override  // com.google.zxing.datamatrix.encoder.Encoder
    public int getEncodingMode() {
    }

    void handleEOD(EncoderContext encoderContext0, StringBuilder stringBuilder0) {
    }

    static void writeNextTriplet(EncoderContext encoderContext0, StringBuilder stringBuilder0) {
    }
}

