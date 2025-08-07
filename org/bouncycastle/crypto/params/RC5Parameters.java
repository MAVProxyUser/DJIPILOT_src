package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class RC5Parameters implements CipherParameters {
    private byte[] key;
    private int rounds;

    public RC5Parameters(byte[] arr_b, int v) {
        if(arr_b.length <= 0xFF) {
            this.key = new byte[arr_b.length];
            this.rounds = v;
            System.arraycopy(arr_b, 0, this.key, 0, arr_b.length);
            return;
        }
        throw new IllegalArgumentException("RC5 key length can be no greater than 255");
    }

    public byte[] getKey() {
    }

    public int getRounds() {
        return this.rounds;
    }
}

