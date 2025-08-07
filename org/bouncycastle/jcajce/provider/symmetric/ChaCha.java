package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class ChaCha {
    public static class Base7539 extends BaseStreamCipher {
    }

    public static class Base extends BaseStreamCipher {
    }

    public static class KeyGen7539 extends BaseKeyGenerator {
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("ChaCha", 0x80, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
            Mappings.PREFIX = "org.bouncycastle.jcajce.provider.symmetric.ChaCha";
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("Cipher.CHACHA", Mappings.PREFIX + "$Base");
            configurableProvider0.addAlgorithm("KeyGenerator.CHACHA", Mappings.PREFIX + "$KeyGen");
            configurableProvider0.addAlgorithm("Cipher.CHACHA7539", Mappings.PREFIX + "$Base7539");
            configurableProvider0.addAlgorithm("KeyGenerator.CHACHA7539", Mappings.PREFIX + "$KeyGen7539");
        }
    }

}

