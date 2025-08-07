package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.engines.RC532Engine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class RC5 {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
            byte[] arr_b = new byte[8];
            if(this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(arr_b);
            try {
                AlgorithmParameters algorithmParameters0 = this.createParametersInstance("RC5");
                algorithmParameters0.init(new IvParameterSpec(arr_b));
                return algorithmParameters0;
            }
            catch(Exception exception0) {
                throw new RuntimeException(exception0.getMessage());
            }
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for RC5 parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters
        public String engineToString() {
        }
    }

    public static class CBC32 extends BaseBlockCipher {
    }

    public static class CFB8Mac32 extends BaseMac {
    }

    public static class ECB32 extends BaseBlockCipher {
        public ECB32() {
            super(new RC532Engine());
        }
    }

    public static class ECB64 extends BaseBlockCipher {
    }

    public static class KeyGen32 extends BaseKeyGenerator {
    }

    public static class KeyGen64 extends BaseKeyGenerator {
    }

    public static class Mac32 extends BaseMac {
        public Mac32() {
            super(new CBCBlockCipherMac(new RC532Engine()));
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("Cipher.RC5", "org.bouncycastle.jcajce.provider.symmetric.RC5$ECB32");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.RC5-32", "RC5");
            configurableProvider0.addAlgorithm("Cipher.RC5-64", "org.bouncycastle.jcajce.provider.symmetric.RC5$ECB64");
            configurableProvider0.addAlgorithm("KeyGenerator.RC5", "org.bouncycastle.jcajce.provider.symmetric.RC5$KeyGen32");
            configurableProvider0.addAlgorithm("Alg.Alias.KeyGenerator.RC5-32", "RC5");
            configurableProvider0.addAlgorithm("KeyGenerator.RC5-64", "org.bouncycastle.jcajce.provider.symmetric.RC5$KeyGen64");
            configurableProvider0.addAlgorithm("AlgorithmParameters.RC5", "org.bouncycastle.jcajce.provider.symmetric.RC5$AlgParams");
            configurableProvider0.addAlgorithm("AlgorithmParameters.RC5-64", "org.bouncycastle.jcajce.provider.symmetric.RC5$AlgParams");
            configurableProvider0.addAlgorithm("Mac.RC5MAC", "org.bouncycastle.jcajce.provider.symmetric.RC5$Mac32");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.RC5", "RC5MAC");
            configurableProvider0.addAlgorithm("Mac.RC5MAC/CFB8", "org.bouncycastle.jcajce.provider.symmetric.RC5$CFB8Mac32");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.RC5/CFB8", "RC5MAC/CFB8");
        }
    }

}

