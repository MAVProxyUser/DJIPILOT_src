package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public class KDFParameters implements DerivationParameters {
    byte[] iv;
    byte[] shared;

    public KDFParameters(byte[] arr_b, byte[] arr_b1) {
    }

    public byte[] getIV() {
        return this.iv;
    }

    public byte[] getSharedSecret() {
    }
}

