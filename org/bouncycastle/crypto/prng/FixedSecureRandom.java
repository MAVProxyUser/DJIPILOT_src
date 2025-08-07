package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;

public class FixedSecureRandom extends SecureRandom {
    private byte[] _data;
    private int _index;
    private int _intPad;

    public FixedSecureRandom(boolean z, byte[] arr_b) {
    }

    public FixedSecureRandom(boolean z, byte[][] arr2_b) {
    }

    public FixedSecureRandom(byte[] arr_b) {
    }

    public FixedSecureRandom(byte[][] arr2_b) {
    }

    @Override
    public byte[] generateSeed(int v) {
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    @Override
    public void nextBytes(byte[] arr_b) {
    }

    @Override
    public int nextInt() {
    }

    @Override
    public long nextLong() {
    }

    private int nextValue() {
    }
}

