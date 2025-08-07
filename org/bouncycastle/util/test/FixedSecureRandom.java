package org.bouncycastle.util.test;

import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.util.encoders.Hex;

public class FixedSecureRandom extends SecureRandom {
    public static class BigInteger extends Source {
        public BigInteger(int v, String s) {
            super(FixedSecureRandom.access$000(v, Hex.decode(s)));
        }

        public BigInteger(int v, byte[] arr_b) {
        }

        public BigInteger(String s) {
        }

        public BigInteger(byte[] arr_b) {
        }
    }

    public static class Data extends Source {
        public Data(byte[] arr_b) {
        }
    }

    static class DummyProvider extends Provider {
    }

    static class RandomChecker extends SecureRandom {
        byte[] data;
        int index;

        RandomChecker() {
            super(null, new DummyProvider());
            this.data = new byte[]{1, 2, 3, 4, -1, -1, -1, -1, 5, 6, 7, 8, 17, 17, 17, 17};
            this.index = 0;
        }

        @Override
        public void nextBytes(byte[] arr_b) {
        }
    }

    public static class Source {
        byte[] data;

        Source(byte[] arr_b) {
        }
    }

    private static java.math.BigInteger ANDROID;
    private static java.math.BigInteger CLASSPATH;
    private static java.math.BigInteger REGULAR;
    private byte[] _data;
    private int _index;
    private static final boolean isAndroidStyle;
    private static final boolean isClasspathStyle;
    private static final boolean isRegularStyle;

    static {
    }

    public FixedSecureRandom(byte[] arr_b) {
    }

    public FixedSecureRandom(Source[] arr_fixedSecureRandom$Source) {
    }

    public FixedSecureRandom(byte[][] arr2_b) {
    }

    static byte[] access$000(int v, byte[] arr_b) {
    }

    private static Data[] buildDataArray(byte[][] arr2_b) {
    }

    private static byte[] expandToBitLength(int v, byte[] arr_b) {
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

