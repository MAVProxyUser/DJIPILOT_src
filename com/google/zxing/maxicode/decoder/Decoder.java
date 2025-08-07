package com.google.zxing.maxicode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;

public final class Decoder {
    private static final int ALL;
    private static final int EVEN;
    private static final int ODD;
    private final ReedSolomonDecoder rsDecoder;

    private void correctErrors(byte[] arr_b, int v, int v1, int v2, int v3) throws ChecksumException {
        int v4 = v1 + v2;
        int v5 = v3 == 0 ? 1 : 2;
        int[] arr_v = new int[v4 / v5];
        for(int v7 = 0; v7 < v4; ++v7) {
            if(v3 == 0 || v7 % 2 == v3 - 1) {
                arr_v[v7 / v5] = arr_b[v7 + v] & 0xFF;
            }
        }
        try {
            this.rsDecoder.decode(arr_v, v2 / v5);
        }
        catch(ReedSolomonException unused_ex) {
            throw ChecksumException.getChecksumInstance();
        }
        for(int v6 = 0; v6 < v1; ++v6) {
            if(v3 == 0 || v6 % 2 == v3 - 1) {
                arr_b[v6 + v] = (byte)arr_v[v6 / v5];
            }
        }
    }

    public DecoderResult decode(BitMatrix bitMatrix0) throws ChecksumException, FormatException {
        return this.decode(bitMatrix0, null);
    }

    public DecoderResult decode(BitMatrix bitMatrix0, Map map0) throws FormatException, ChecksumException {
        byte[] arr_b1;
        byte[] arr_b = new BitMatrixParser(bitMatrix0).readCodewords();
        this.correctErrors(arr_b, 0, 10, 10, 0);
        int v = arr_b[0] & 15;
        switch(v) {
            case 2: 
            case 3: 
            case 4: {
                this.correctErrors(arr_b, 20, 84, 40, 1);
                this.correctErrors(arr_b, 20, 84, 40, 2);
                arr_b1 = new byte[94];
                System.arraycopy(arr_b, 0, arr_b1, 0, 10);
                System.arraycopy(arr_b, 20, arr_b1, 10, arr_b1.length - 10);
                return DecodedBitStreamParser.decode(arr_b1, v);
            }
            case 5: {
                this.correctErrors(arr_b, 20, 68, 56, 1);
                this.correctErrors(arr_b, 20, 68, 56, 2);
                arr_b1 = new byte[78];
                System.arraycopy(arr_b, 0, arr_b1, 0, 10);
                System.arraycopy(arr_b, 20, arr_b1, 10, arr_b1.length - 10);
                return DecodedBitStreamParser.decode(arr_b1, v);
            }
            default: {
                throw FormatException.getFormatInstance();
            }
        }
    }
}

