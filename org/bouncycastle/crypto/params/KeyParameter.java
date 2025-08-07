package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class KeyParameter implements CipherParameters {
    private byte[] key;

    public KeyParameter(byte[] arr_b) {
    }

    public KeyParameter(byte[] arr_b, int v, int v1) {
    }

    public byte[] getKey() {
        return this.key;
    }
}

