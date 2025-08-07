package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.engines.Shacal2Engine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public final class Shacal2 {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
            byte[] arr_b = new byte[0x20];
            if(this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(arr_b);
            try {
                AlgorithmParameters algorithmParameters0 = this.createParametersInstance("Shacal2");
                algorithmParameters0.init(new IvParameterSpec(arr_b));
                return algorithmParameters0;
            }
            catch(Exception exception0) {
                throw new RuntimeException(exception0.getMessage());
            }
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
        public CMAC() {
            super(new CMac(new Shacal2Engine()));
        }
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

}

