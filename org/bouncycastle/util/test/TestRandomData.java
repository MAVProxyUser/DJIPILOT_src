package org.bouncycastle.util.test;

public class TestRandomData extends FixedSecureRandom {
    public TestRandomData(String s) {
    }

    public TestRandomData(byte[] arr_b) {
        super(new Source[]{new Data(arr_b)});
    }
}

