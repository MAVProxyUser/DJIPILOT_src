package org.bouncycastle.util.test;

public class TestRandomBigInteger extends FixedSecureRandom {
    public TestRandomBigInteger(int v, byte[] arr_b) {
        super(new Source[]{new BigInteger(v, arr_b)});
    }

    public TestRandomBigInteger(String s) {
    }

    public TestRandomBigInteger(String s, int v) {
    }

    public TestRandomBigInteger(byte[] arr_b) {
    }
}

