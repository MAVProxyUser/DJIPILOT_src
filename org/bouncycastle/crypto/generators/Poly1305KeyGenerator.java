package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;

public class Poly1305KeyGenerator extends CipherKeyGenerator {
    private static final byte R_MASK_HIGH_4;
    private static final byte R_MASK_LOW_2;

    public static void checkKey(byte[] arr_b) {
    }

    private static void checkMask(byte b, byte b1) {
    }

    public static void clamp(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.CipherKeyGenerator
    public byte[] generateKey() {
    }

    @Override  // org.bouncycastle.crypto.CipherKeyGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
    }
}

