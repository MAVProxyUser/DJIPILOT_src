package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class IDEA {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        }
    }

    public static class AlgParams extends BaseAlgorithmParameters {
        private byte[] iv;

        @Override
        protected byte[] engineGetEncoded() throws IOException {
        }

        @Override
        protected byte[] engineGetEncoded(String s) throws IOException {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
        }

        @Override
        protected void engineInit(byte[] arr_b) throws IOException {
        }

        @Override
        protected void engineInit(byte[] arr_b, String s) throws IOException {
        }

        @Override
        protected String engineToString() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CFB8Mac extends BaseMac {
    }

    public static class ECB extends BaseBlockCipher {
    }

    public static class KeyGen extends BaseKeyGenerator {
    }

    public static class Mac extends BaseMac {
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class PBEWithSHAAndIDEA extends BaseBlockCipher {
    }

    public static class PBEWithSHAAndIDEAKeyGen extends PBESecretKeyFactory {
        public PBEWithSHAAndIDEAKeyGen() {
            super("PBEwithSHAandIDEA-CBC", null, true, 2, 1, 0x80, 0x40);
        }
    }

}

