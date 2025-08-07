package org.bouncycastle.crypto.params;

import org.bouncycastle.util.Arrays;

public class DHValidationParameters {
    private int counter;
    private byte[] seed;

    public DHValidationParameters(byte[] arr_b, int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getCounter() {
        return this.counter;
    }

    public byte[] getSeed() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.seed);
        return this.counter ^ v;
    }
}

