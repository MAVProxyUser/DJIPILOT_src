package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class ParametersWithSalt implements CipherParameters {
    private CipherParameters parameters;
    private byte[] salt;

    public ParametersWithSalt(CipherParameters cipherParameters0, byte[] arr_b) {
    }

    public ParametersWithSalt(CipherParameters cipherParameters0, byte[] arr_b, int v, int v1) {
    }

    public CipherParameters getParameters() {
    }

    public byte[] getSalt() {
    }
}

