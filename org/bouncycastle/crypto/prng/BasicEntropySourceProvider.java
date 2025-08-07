package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;

public class BasicEntropySourceProvider implements EntropySourceProvider {
    private final boolean _predictionResistant;
    private final SecureRandom _sr;

    public BasicEntropySourceProvider(SecureRandom secureRandom0, boolean z) {
    }

    static SecureRandom access$100(BasicEntropySourceProvider basicEntropySourceProvider0) {
    }

    @Override  // org.bouncycastle.crypto.prng.EntropySourceProvider
    public EntropySource get(int v) {

        class org.bouncycastle.crypto.prng.BasicEntropySourceProvider.1 implements EntropySource {
            final int val$bitsRequired;

            org.bouncycastle.crypto.prng.BasicEntropySourceProvider.1(BasicEntropySourceProvider basicEntropySourceProvider0, int v) {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public int entropySize() {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public byte[] getEntropy() {
                if(!(BasicEntropySourceProvider.access$100(BasicEntropySourceProvider.this) instanceof SP800SecureRandom) && !(BasicEntropySourceProvider.access$100(BasicEntropySourceProvider.this) instanceof X931SecureRandom)) {
                    return BasicEntropySourceProvider.access$100(BasicEntropySourceProvider.this).generateSeed((this.val$bitsRequired + 7) / 8);
                }
                byte[] arr_b = new byte[(this.val$bitsRequired + 7) / 8];
                BasicEntropySourceProvider.access$100(BasicEntropySourceProvider.this).nextBytes(arr_b);
                return arr_b;
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public boolean isPredictionResistant() {
                return BasicEntropySourceProvider.this._predictionResistant;
            }
        }

    }
}

