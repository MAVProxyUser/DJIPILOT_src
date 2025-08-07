package org.bouncycastle.util.test;

import java.security.SecureRandom;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.crypto.prng.EntropySourceProvider;

public class TestRandomEntropySourceProvider implements EntropySourceProvider {
    private final boolean _predictionResistant;
    private final SecureRandom _sr;

    public TestRandomEntropySourceProvider(boolean z) {
    }

    static boolean access$000(TestRandomEntropySourceProvider testRandomEntropySourceProvider0) {
    }

    static SecureRandom access$100(TestRandomEntropySourceProvider testRandomEntropySourceProvider0) {
    }

    @Override  // org.bouncycastle.crypto.prng.EntropySourceProvider
    public EntropySource get(int v) {

        class org.bouncycastle.util.test.TestRandomEntropySourceProvider.1 implements EntropySource {
            final int val$bitsRequired;

            org.bouncycastle.util.test.TestRandomEntropySourceProvider.1(TestRandomEntropySourceProvider testRandomEntropySourceProvider0, int v) {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public int entropySize() {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public byte[] getEntropy() {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public boolean isPredictionResistant() {
            }
        }

    }
}

