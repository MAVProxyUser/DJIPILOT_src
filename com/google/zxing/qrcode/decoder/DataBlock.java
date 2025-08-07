package com.google.zxing.qrcode.decoder;

final class DataBlock {
    private final byte[] codewords;
    private final int numDataCodewords;

    private DataBlock(int v, byte[] arr_b) {
    }

    byte[] getCodewords() {
        return this.codewords;
    }

    static DataBlock[] getDataBlocks(byte[] arr_b, Version version0, ErrorCorrectionLevel errorCorrectionLevel0) {
        if(arr_b.length == version0.getTotalCodewords()) {
            ECBlocks version$ECBlocks0 = version0.getECBlocksForLevel(errorCorrectionLevel0);
            ECB[] arr_version$ECB = version$ECBlocks0.getECBlocks();
            int v1 = 0;
            for(int v = 0; v < arr_version$ECB.length; ++v) {
                v1 += arr_version$ECB[v].getCount();
            }
            DataBlock[] arr_dataBlock = new DataBlock[v1];
            int v2 = 0;
            int v3;
            for(v3 = 0; v2 < arr_version$ECB.length; v3 = v4) {
                ECB version$ECB0 = arr_version$ECB[v2];
                int v4 = v3;
                int v5 = 0;
                while(v5 < version$ECB0.getCount()) {
                    int v6 = version$ECB0.getDataCodewords();
                    arr_dataBlock[v4] = new DataBlock(v6, new byte[version$ECBlocks0.getECCodewordsPerBlock() + v6]);
                    ++v5;
                    ++v4;
                }
                ++v2;
            }
            int v7 = arr_dataBlock[0].codewords.length;
            int v8;
            for(v8 = arr_dataBlock.length - 1; v8 >= 0 && arr_dataBlock[v8].codewords.length != v7; --v8) {
            }
            int v9 = v7 - version$ECBlocks0.getECCodewordsPerBlock();
            int v10 = 0;
            int v11;
            for(v11 = 0; v10 < v9; v11 = v12) {
                int v12 = v11;
                int v13 = 0;
                while(v13 < v3) {
                    arr_dataBlock[v13].codewords[v10] = arr_b[v12];
                    ++v13;
                    ++v12;
                }
                ++v10;
            }
            int v14 = v8 + 1;
            while(v14 < v3) {
                arr_dataBlock[v14].codewords[v9] = arr_b[v11];
                ++v14;
                ++v11;
            }
            while(v9 < arr_dataBlock[0].codewords.length) {
                int v15 = v11;
                int v16 = 0;
                while(v16 < v3) {
                    arr_dataBlock[v16].codewords[(v16 >= v8 + 1 ? v9 + 1 : v9)] = arr_b[v15];
                    ++v16;
                    ++v15;
                }
                ++v9;
                v11 = v15;
            }
            return arr_dataBlock;
        }
        throw new IllegalArgumentException();
    }

    int getNumDataCodewords() {
        return this.numDataCodewords;
    }
}

