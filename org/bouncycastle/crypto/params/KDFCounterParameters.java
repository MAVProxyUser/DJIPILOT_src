package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public final class KDFCounterParameters implements DerivationParameters {
    private byte[] fixedInputDataCounterPrefix;
    private byte[] fixedInputDataCounterSuffix;
    private byte[] ki;
    private int r;

    public KDFCounterParameters(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public KDFCounterParameters(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, int v) {
    }

    public byte[] getFixedInputData() {
    }

    public byte[] getFixedInputDataCounterPrefix() {
    }

    public byte[] getFixedInputDataCounterSuffix() {
    }

    public byte[] getKI() {
    }

    public int getR() {
    }
}

