package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.engines.CAST5Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class CAST5 {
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
        private int keyLength;

        @Override
        protected byte[] engineGetEncoded() {
        }

        @Override
        protected byte[] engineGetEncoded(String s) throws IOException {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
        }

        @Override
        protected void engineInit(byte[] arr_b) throws IOException {
            this.iv = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, this.iv, 0, this.iv.length);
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
        public CBC() {
            super(new CBCBlockCipher(new CAST5Engine()), 0x40);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new CAST5Engine());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("CAST5", 0x80, new CipherKeyGenerator());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
            Mappings.PREFIX = CAST5.class.getName();
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("AlgorithmParameters.CAST5", Mappings.PREFIX + "$AlgParams");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113533.7.66.10", "CAST5");
            configurableProvider0.addAlgorithm("AlgorithmParameterGenerator.CAST5", Mappings.PREFIX + "$AlgParamGen");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.1.2.840.113533.7.66.10", "CAST5");
            configurableProvider0.addAlgorithm("Cipher.CAST5", Mappings.PREFIX + "$ECB");
            configurableProvider0.addAlgorithm("Cipher", MiscObjectIdentifiers.cast5CBC, Mappings.PREFIX + "$CBC");
            configurableProvider0.addAlgorithm("KeyGenerator.CAST5", Mappings.PREFIX + "$KeyGen");
            configurableProvider0.addAlgorithm("Alg.Alias.KeyGenerator", MiscObjectIdentifiers.cast5CBC, "CAST5");
        }
    }

}

