package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public final class SEED {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CMAC extends BaseMac {
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new org.bouncycastle.jcajce.provider.symmetric.SEED.ECB.1());

            class org.bouncycastle.jcajce.provider.symmetric.SEED.ECB.1 implements BlockCipherProvider {
                org.bouncycastle.jcajce.provider.symmetric.SEED.ECB.1() {
                    super();
                }

                @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public BlockCipher get() {
                }
            }

        }
    }

    public static class GMAC extends BaseMac {
    }

    public static class KeyGen extends BaseKeyGenerator {
    }

    public static class Mappings extends SymmetricAlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("AlgorithmParameters.SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$AlgParams");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters." + KISAObjectIdentifiers.id_seedCBC, "SEED");
            configurableProvider0.addAlgorithm("AlgorithmParameterGenerator.SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$AlgParamGen");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + KISAObjectIdentifiers.id_seedCBC, "SEED");
            configurableProvider0.addAlgorithm("Cipher.SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$ECB");
            configurableProvider0.addAlgorithm("Cipher", KISAObjectIdentifiers.id_seedCBC, "org.bouncycastle.jcajce.provider.symmetric.SEED$CBC");
            configurableProvider0.addAlgorithm("Cipher.SEEDWRAP", "org.bouncycastle.jcajce.provider.symmetric.SEED$Wrap");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher", KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap, "SEEDWRAP");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.SEEDKW", "SEEDWRAP");
            configurableProvider0.addAlgorithm("KeyGenerator.SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$KeyGen");
            configurableProvider0.addAlgorithm("KeyGenerator", KISAObjectIdentifiers.id_seedCBC, "org.bouncycastle.jcajce.provider.symmetric.SEED$KeyGen");
            configurableProvider0.addAlgorithm("KeyGenerator", KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap, "org.bouncycastle.jcajce.provider.symmetric.SEED$KeyGen");
            this.addCMacAlgorithm(configurableProvider0, "SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$CMAC", "org.bouncycastle.jcajce.provider.symmetric.SEED$KeyGen");
            this.addGMacAlgorithm(configurableProvider0, "SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$GMAC", "org.bouncycastle.jcajce.provider.symmetric.SEED$KeyGen");
            this.addPoly1305Algorithm(configurableProvider0, "SEED", "org.bouncycastle.jcajce.provider.symmetric.SEED$Poly1305", "org.bouncycastle.jcajce.provider.symmetric.SEED$Poly1305KeyGen");
        }
    }

    public static class Poly1305 extends BaseMac {
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
    }

    public static class Wrap extends BaseWrapCipher {
    }

}

