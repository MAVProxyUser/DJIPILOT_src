package org.bouncycastle.crypto.prng;

public class EntropyUtil {
    public static byte[] generateSeed(EntropySource entropySource0, int v) {
        byte[] arr_b = new byte[v];
        if(v * 8 <= entropySource0.entropySize()) {
            System.arraycopy(entropySource0.getEntropy(), 0, arr_b, 0, arr_b.length);
            return arr_b;
        }
        int v1 = entropySource0.entropySize() / 8;
        for(int v2 = 0; v2 < arr_b.length; v2 += v1) {
            byte[] arr_b1 = entropySource0.getEntropy();
            System.arraycopy(arr_b1, 0, arr_b, v2, (arr_b1.length > arr_b.length - v2 ? arr_b.length - v2 : arr_b1.length));
        }
        return arr_b;
    }
}

