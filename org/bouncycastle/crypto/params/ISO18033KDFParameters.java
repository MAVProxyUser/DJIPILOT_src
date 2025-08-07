package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public class ISO18033KDFParameters implements DerivationParameters {
    byte[] seed;

    public ISO18033KDFParameters(byte[] arr_b) {
        this.seed = arr_b;
    }

    public byte[] getSeed() {
    }
}

