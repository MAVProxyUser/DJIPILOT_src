package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.Digest;

public final class KeyedHashFunctions {
    private final Digest digest;
    private final int digestSize;

    protected KeyedHashFunctions(Digest digest0, int v) {
    }

    protected byte[] F(byte[] arr_b, byte[] arr_b1) {
    }

    protected byte[] H(byte[] arr_b, byte[] arr_b1) {
    }

    protected byte[] HMsg(byte[] arr_b, byte[] arr_b1) {
        if(arr_b.length == this.digestSize * 3) {
            return this.coreDigest(2, arr_b, arr_b1);
        }
        throw new IllegalArgumentException("wrong key length");
    }

    protected byte[] PRF(byte[] arr_b, byte[] arr_b1) {
    }

    private byte[] coreDigest(int v, byte[] arr_b, byte[] arr_b1) {
    }
}

