package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class Threefish {
    public static class AlgParams_1024 extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
        }
    }

    public static class AlgParams_256 extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
            return "Threefish-256 IV";
        }
    }

    public static class AlgParams_512 extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
            return "Threefish-512 IV";
        }
    }

    public static class CMAC_1024 extends BaseMac {
        public CMAC_1024() {
            super(new CMac(new ThreefishEngine(0x400)));
        }
    }

    public static class CMAC_256 extends BaseMac {
    }

    public static class CMAC_512 extends BaseMac {
    }

    public static class ECB_1024 extends BaseBlockCipher {
    }

    public static class ECB_256 extends BaseBlockCipher {
        public ECB_256() {
            super(new ThreefishEngine(0x100));
        }
    }

    public static class ECB_512 extends BaseBlockCipher {
    }

    public static class KeyGen_1024 extends BaseKeyGenerator {
    }

    public static class KeyGen_256 extends BaseKeyGenerator {
    }

    public static class KeyGen_512 extends BaseKeyGenerator {
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("Mac.Threefish-256CMAC", "org.bouncycastle.jcajce.provider.symmetric.Threefish$CMAC_256");
            configurableProvider0.addAlgorithm("Mac.Threefish-512CMAC", "org.bouncycastle.jcajce.provider.symmetric.Threefish$CMAC_512");
            configurableProvider0.addAlgorithm("Mac.Threefish-1024CMAC", "org.bouncycastle.jcajce.provider.symmetric.Threefish$CMAC_1024");
            configurableProvider0.addAlgorithm("Cipher.Threefish-256", "org.bouncycastle.jcajce.provider.symmetric.Threefish$ECB_256");
            configurableProvider0.addAlgorithm("Cipher.Threefish-512", "org.bouncycastle.jcajce.provider.symmetric.Threefish$ECB_512");
            configurableProvider0.addAlgorithm("Cipher.Threefish-1024", "org.bouncycastle.jcajce.provider.symmetric.Threefish$ECB_1024");
            configurableProvider0.addAlgorithm("KeyGenerator.Threefish-256", "org.bouncycastle.jcajce.provider.symmetric.Threefish$KeyGen_256");
            configurableProvider0.addAlgorithm("KeyGenerator.Threefish-512", "org.bouncycastle.jcajce.provider.symmetric.Threefish$KeyGen_512");
            configurableProvider0.addAlgorithm("KeyGenerator.Threefish-1024", "org.bouncycastle.jcajce.provider.symmetric.Threefish$KeyGen_1024");
            configurableProvider0.addAlgorithm("AlgorithmParameters.Threefish-256", "org.bouncycastle.jcajce.provider.symmetric.Threefish$AlgParams_256");
            configurableProvider0.addAlgorithm("AlgorithmParameters.Threefish-512", "org.bouncycastle.jcajce.provider.symmetric.Threefish$AlgParams_512");
            configurableProvider0.addAlgorithm("AlgorithmParameters.Threefish-1024", "org.bouncycastle.jcajce.provider.symmetric.Threefish$AlgParams_1024");
        }
    }

}

