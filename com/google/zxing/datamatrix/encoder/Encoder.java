package com.google.zxing.datamatrix.encoder;

interface Encoder {
    void encode(EncoderContext arg1);

    int getEncodingMode();
}

