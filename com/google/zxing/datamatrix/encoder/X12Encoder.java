package com.google.zxing.datamatrix.encoder;

final class X12Encoder extends C40Encoder {
    @Override  // com.google.zxing.datamatrix.encoder.C40Encoder
    public void encode(EncoderContext encoderContext0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        while(encoderContext0.hasMoreCharacters()) {
            ++encoderContext0.pos;
            this.encodeChar(encoderContext0.getCurrentChar(), stringBuilder0);
            if(stringBuilder0.length() % 3 != 0) {
                continue;
            }
            X12Encoder.writeNextTriplet(encoderContext0, stringBuilder0);
            if(HighLevelEncoder.lookAheadTest(encoderContext0.getMessage(), encoderContext0.pos, 3) == 3) {
                continue;
            }
            encoderContext0.signalEncoderChange(0);
            break;
        }
        this.handleEOD(encoderContext0, stringBuilder0);
    }

    @Override  // com.google.zxing.datamatrix.encoder.C40Encoder
    int encodeChar(char c, StringBuilder stringBuilder0) {
    }

    @Override  // com.google.zxing.datamatrix.encoder.C40Encoder
    public int getEncodingMode() {
    }

    @Override  // com.google.zxing.datamatrix.encoder.C40Encoder
    void handleEOD(EncoderContext encoderContext0, StringBuilder stringBuilder0) {
    }
}

