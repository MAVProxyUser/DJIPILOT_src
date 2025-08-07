package org.bouncycastle.crypto.params;

import org.bouncycastle.util.Arrays;

public class DSAValidationParameters {
    private int counter;
    private byte[] seed;
    private int usageIndex;

    public DSAValidationParameters(byte[] arr_b, int v) {
        this(arr_b, v, -1);
    }

    public DSAValidationParameters(byte[] arr_b, int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getCounter() {
    }

    public byte[] getSeed() {
        return this.seed;
    }

    public int getUsageIndex() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.seed);
        return this.counter ^ v;
    }
}

