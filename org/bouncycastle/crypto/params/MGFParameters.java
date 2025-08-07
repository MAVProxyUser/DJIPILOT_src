package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public class MGFParameters implements DerivationParameters {
    byte[] seed;

    public MGFParameters(byte[] arr_b) {
    }

    public MGFParameters(byte[] arr_b, int v, int v1) {
    }

    public byte[] getSeed() {
    }
}

