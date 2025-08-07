package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.util.Arrays;

public final class KDFFeedbackParameters implements DerivationParameters {
    private static final int UNUSED_R;
    private final byte[] fixedInputData;
    private final byte[] iv;
    private final byte[] ki;
    private final int r;
    private final boolean useCounter;

    private KDFFeedbackParameters(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, int v, boolean z) {
    }

    public static KDFFeedbackParameters createWithCounter(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, int v) {
    }

    public static KDFFeedbackParameters createWithoutCounter(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public byte[] getFixedInputData() {
        return Arrays.clone(this.fixedInputData);
    }

    public byte[] getIV() {
    }

    public byte[] getKI() {
    }

    public int getR() {
    }

    public boolean useCounter() {
    }
}

