package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class HC256 {
    public static class Base extends BaseStreamCipher {
    }

    public static class KeyGen extends BaseKeyGenerator {
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("Cipher.HC256", "org.bouncycastle.jcajce.provider.symmetric.HC256$Base");
            configurableProvider0.addAlgorithm("KeyGenerator.HC256", "org.bouncycastle.jcajce.provider.symmetric.HC256$KeyGen");
        }
    }

}

