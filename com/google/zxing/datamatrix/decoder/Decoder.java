package com.google.zxing.datamatrix.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;

public final class Decoder {
    private final ReedSolomonDecoder rsDecoder;

    public Decoder() {
        this.rsDecoder = new ReedSolomonDecoder(GenericGF.DATA_MATRIX_FIELD_256);
    }

    private void correctErrors(byte[] arr_b, int v) throws ChecksumException {
    }

    public DecoderResult decode(BitMatrix bitMatrix0) throws FormatException, ChecksumException {
        BitMatrixParser bitMatrixParser0 = new BitMatrixParser(bitMatrix0);
        Version version0 = bitMatrixParser0.getVersion();
        DataBlock[] arr_dataBlock = DataBlock.getDataBlocks(bitMatrixParser0.readCodewords(), version0);
        int v1 = 0;
        for(int v = 0; v < arr_dataBlock.length; ++v) {
            v1 += arr_dataBlock[v].getNumDataCodewords();
        }
        byte[] arr_b = new byte[v1];
        for(int v2 = 0; v2 < arr_dataBlock.length; ++v2) {
            DataBlock dataBlock0 = arr_dataBlock[v2];
            byte[] arr_b1 = dataBlock0.getCodewords();
            int v3 = dataBlock0.getNumDataCodewords();
            this.correctErrors(arr_b1, v3);
            for(int v4 = 0; v4 < v3; ++v4) {
                arr_b[v4 * arr_dataBlock.length + v2] = arr_b1[v4];
            }
        }
        return DecodedBitStreamParser.decode(arr_b);
    }

    public DecoderResult decode(boolean[][] arr2_z) throws FormatException, ChecksumException {
        return this.decode(BitMatrix.parse(arr2_z));
    }
}

