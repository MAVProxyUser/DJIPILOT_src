package com.google.zxing.datamatrix.decoder;

final class DataBlock {
    private final byte[] codewords;
    private final int numDataCodewords;

    private DataBlock(int v, byte[] arr_b) {
    }

    byte[] getCodewords() {
    }

    static DataBlock[] getDataBlocks(byte[] arr_b, Version version0) {
    }

    int getNumDataCodewords() {
        return this.numDataCodewords;
    }
}

