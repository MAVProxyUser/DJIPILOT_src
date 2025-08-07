package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public final class Serpent {
    public static class AlgParams extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CFB extends BaseBlockCipher {
    }

    public static class ECB extends BaseBlockCipher {
    }

    public static class KeyGen extends BaseKeyGenerator {
    }

    public static class Mappings extends SymmetricAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class OFB extends BaseBlockCipher {
    }

    public static class Poly1305 extends BaseMac {
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
    }

    public static class SerpentGMAC extends BaseMac {
    }

    public static class TAlgParams extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
        }
    }

    public static class TECB extends BaseBlockCipher {
    }

    public static class TKeyGen extends BaseKeyGenerator {
    }

    public static class TSerpentGMAC extends BaseMac {
    }

}

