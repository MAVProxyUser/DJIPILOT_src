package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class IESParameters implements CipherParameters {
    private byte[] derivation;
    private byte[] encoding;
    private int macKeySize;

    public IESParameters(byte[] arr_b, byte[] arr_b1, int v) {
        this.derivation = arr_b;
        this.encoding = arr_b1;
        this.macKeySize = v;
    }

    public byte[] getDerivationV() {
    }

    public byte[] getEncodingV() {
    }

    public int getMacKeySize() {
    }
}

