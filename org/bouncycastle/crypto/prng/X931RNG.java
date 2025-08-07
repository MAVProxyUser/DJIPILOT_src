package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.BlockCipher;

public class X931RNG {
    private static final int BLOCK128_MAX_BITS_REQUEST;
    private static final long BLOCK128_RESEED_MAX;
    private static final int BLOCK64_MAX_BITS_REQUEST;
    private static final long BLOCK64_RESEED_MAX;
    private final byte[] DT;
    private final byte[] I;
    private final byte[] R;
    private byte[] V;
    private final BlockCipher engine;
    private final EntropySource entropySource;
    private long reseedCounter;

    public X931RNG(BlockCipher blockCipher0, byte[] arr_b, EntropySource entropySource0) {
    }

    int generate(byte[] arr_b, boolean z) {
    }

    EntropySource getEntropySource() {
    }

    private void increment(byte[] arr_b) {
    }

    private static boolean isTooLarge(byte[] arr_b, int v) {
    }

    private void process(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    void reseed() {
    }
}

