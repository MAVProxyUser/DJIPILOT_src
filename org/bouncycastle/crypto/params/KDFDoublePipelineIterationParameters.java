package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public final class KDFDoublePipelineIterationParameters implements DerivationParameters {
    private static final int UNUSED_R;
    private final byte[] fixedInputData;
    private final byte[] ki;
    private final int r;
    private final boolean useCounter;

    private KDFDoublePipelineIterationParameters(byte[] arr_b, byte[] arr_b1, int v, boolean z) {
    }

    public static KDFDoublePipelineIterationParameters createWithCounter(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public static KDFDoublePipelineIterationParameters createWithoutCounter(byte[] arr_b, byte[] arr_b1) {
    }

    public byte[] getFixedInputData() {
    }

    public byte[] getKI() {
    }

    public int getR() {
    }

    public boolean useCounter() {
    }
}

