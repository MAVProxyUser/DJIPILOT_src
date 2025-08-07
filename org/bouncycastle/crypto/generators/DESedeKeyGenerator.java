package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.KeyGenerationParameters;

public class DESedeKeyGenerator extends DESKeyGenerator {
    private static final int MAX_IT;

    @Override  // org.bouncycastle.crypto.generators.DESKeyGenerator
    public byte[] generateKey() {
    }

    @Override  // org.bouncycastle.crypto.generators.DESKeyGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
        this.random = keyGenerationParameters0.getRandom();
        this.strength = (keyGenerationParameters0.getStrength() + 7) / 8;
        switch(this.strength) {
            case 14: {
                this.strength = 16;
                return;
            }
            case 0: 
            case 21: {
                this.strength = 24;
                return;
            }
            default: {
                switch(this.strength) {
                    case 16: 
                    case 24: {
                        return;
                    }
                }
                throw new IllegalArgumentException("DESede key must be 192 or 128 bits long.");
            }
        }
    }
}

