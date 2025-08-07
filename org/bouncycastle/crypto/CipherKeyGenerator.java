package org.bouncycastle.crypto;

import java.security.SecureRandom;

public class CipherKeyGenerator {
    protected SecureRandom random;
    protected int strength;

    public byte[] generateKey() {
    }

    public void init(KeyGenerationParameters keyGenerationParameters0) {
        this.random = keyGenerationParameters0.getRandom();
        this.strength = (keyGenerationParameters0.getStrength() + 7) / 8;
    }
}

