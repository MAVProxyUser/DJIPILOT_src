package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.cms.CCMParameters;
import org.bouncycastle.asn1.cms.GCMParameters;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.engines.ARIAWrapPadEngine;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public final class ARIA {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
            byte[] arr_b = new byte[16];
            if(this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(arr_b);
            try {
                AlgorithmParameters algorithmParameters0 = this.createParametersInstance("ARIA");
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

    public static class AlgParamsCCM extends BaseAlgorithmParameters {
        private CCMParameters ccmParams;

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

    public static class AlgParamsGCM extends BaseAlgorithmParameters {
        private GCMParameters gcmParams;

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
            this.gcmParams = GCMParameters.getInstance(arr_b);
        }

        @Override
        protected void engineInit(byte[] arr_b, String s) throws IOException {
            if(this.isASN1FormatString(s)) {
                this.gcmParams = GCMParameters.getInstance(arr_b);
                return;
            }
            throw new IOException("unknown format specified");
        }

        @Override
        protected String engineToString() {
            return "GCM";
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CFB extends BaseBlockCipher {
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new org.bouncycastle.jcajce.provider.symmetric.ARIA.ECB.1());

            class org.bouncycastle.jcajce.provider.symmetric.ARIA.ECB.1 implements BlockCipherProvider {
                @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public BlockCipher get() {
                }
            }

        }
    }

    public static class GMAC extends BaseMac {
    }

    public static class KeyGen128 extends KeyGen {
        public KeyGen128() {
            super(0x80);
        }
    }

    public static class KeyGen192 extends KeyGen {
    }

    public static class KeyGen256 extends KeyGen {
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
        }

        public KeyGen(int v) {
        }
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
        public OFB() {
            super(new BufferedBlockCipher(new OFBBlockCipher(new ARIAEngine(), 0x80)), 0x80);
        }
    }

    public static class Poly1305 extends BaseMac {
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
    }

    public static class Wrap extends BaseWrapCipher {
    }

    public static class WrapPad extends BaseWrapCipher {
        public WrapPad() {
            super(new ARIAWrapPadEngine());
        }
    }

}

