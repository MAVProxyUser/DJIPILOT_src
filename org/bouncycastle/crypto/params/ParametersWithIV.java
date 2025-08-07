package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class ParametersWithIV implements CipherParameters {
    private byte[] iv;
    private CipherParameters parameters;

    public ParametersWithIV(CipherParameters cipherParameters0, byte[] arr_b) {
    }

    public ParametersWithIV(CipherParameters cipherParameters0, byte[] arr_b, int v, int v1) {
        this.iv = new byte[v1];
        this.parameters = cipherParameters0;
        System.arraycopy(arr_b, v, this.iv, 0, v1);
    }

    public byte[] getIV() {
    }

    public CipherParameters getParameters() {
    }
}

