package com.google.zxing.datamatrix.encoder;

final class Base256Encoder implements Encoder {
    @Override  // com.google.zxing.datamatrix.encoder.Encoder
    public void encode(EncoderContext encoderContext0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('\u0000');
        while(encoderContext0.hasMoreCharacters()) {
            stringBuilder0.append(encoderContext0.getCurrentChar());
            ++encoderContext0.pos;
            if(HighLevelEncoder.lookAheadTest(encoderContext0.getMessage(), encoderContext0.pos, 5) == 5) {
                continue;
            }
            encoderContext0.signalEncoderChange(0);
            break;
        }
        int v1 = stringBuilder0.length() - 1;
        int v2 = encoderContext0.getCodewordCount() + v1 + 1;
        encoderContext0.updateSymbolInfo(v2);
        if((encoderContext0.hasMoreCharacters()) || encoderContext0.getSymbolInfo().getDataCapacity() - v2 > 0) {
            if(v1 <= 0xF9) {
                stringBuilder0.setCharAt(0, ((char)v1));
            }
            else {
                if(v1 <= 0x613) {
                    stringBuilder0.setCharAt(0, ((char)(v1 / 0xFA + 0xF9)));
                    stringBuilder0.insert(1, ((char)(v1 % 0xFA)));
                    goto label_20;
                }
                throw new IllegalStateException("Message length not in valid ranges: " + v1);
            }
        }
    label_20:
        int v3 = stringBuilder0.length();
        for(int v = 0; v < v3; ++v) {
            encoderContext0.writeCodeword(Base256Encoder.randomize255State(stringBuilder0.charAt(v), encoderContext0.getCodewordCount() + 1));
        }
    }

    @Override  // com.google.zxing.datamatrix.encoder.Encoder
    public int getEncodingMode() {
    }

    private static char randomize255State(char c, int v) {
    }
}

