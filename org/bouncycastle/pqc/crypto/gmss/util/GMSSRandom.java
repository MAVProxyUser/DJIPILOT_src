package org.bouncycastle.pqc.crypto.gmss.util;

import org.bouncycastle.crypto.Digest;

public class GMSSRandom {
    private Digest messDigestTree;

    public GMSSRandom(Digest digest0) {
    }

    private void addByteArrays(byte[] arr_b, byte[] arr_b1) {
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            int v2 = (arr_b[v] & 0xFF) + (arr_b1[v] & 0xFF) + v1;
            arr_b[v] = (byte)v2;
            v1 = (byte)(v2 >> 8);
        }
    }

    private void addOne(byte[] arr_b) {
    }

    public byte[] nextSeed(byte[] arr_b) {
    }
}

