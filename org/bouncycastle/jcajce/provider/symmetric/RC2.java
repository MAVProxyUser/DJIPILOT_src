package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RC2CBCParameter;
import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class RC2 {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        RC2ParameterSpec spec;

        @Override
        protected AlgorithmParameters engineGenerateParameters() {
            AlgorithmParameters algorithmParameters0;
            if(this.spec != null) {
                goto label_11;
            }
            byte[] arr_b = new byte[8];
            if(this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(arr_b);
            try {
                algorithmParameters0 = this.createParametersInstance("RC2");
                algorithmParameters0.init(new IvParameterSpec(arr_b));
                return algorithmParameters0;
            }
            catch(Exception exception0) {
                throw new RuntimeException(exception0.getMessage());
            }
            try {
            label_11:
                algorithmParameters0 = this.createParametersInstance("RC2");
                algorithmParameters0.init(this.spec);
                return algorithmParameters0;
            }
            catch(Exception exception1) {
                throw new RuntimeException(exception1.getMessage());
            }
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        }
    }

    public static class AlgParams extends BaseAlgorithmParameters {
        private static final short[] ekb;
        private byte[] iv;
        private int parameterVersion;
        private static final short[] table;

        static {
            AlgParams.table = new short[]{0xBD, 86, 0xEA, 0xF2, 0xA2, 0xF1, 0xAC, 42, 0xB0, 0x93, 209, 0x9C, 27, 51, 0xFD, 0xD0, 0x30, 4, 0xB6, 220, 0x7D, 0xDF, 50, 75, 0xF7, 203, 69, 0x9B, 49, 0xBB, 33, 90, 65, 0x9F, 0xE1, 0xD9, 74, 77, 0x9E, 0xDA, 0xA0, 104, 44, 0xC3, 39, 0x5F, 0x80, 54, 62, 0xEE, 0xFB, 0x95, 26, 0xFE, 206, 0xA8, 52, 0xA9, 19, 0xF0, 0xA6, 0x3F, 0xD8, 12, 120, 36, 0xAF, 35, 82, 0xC1, 103, 23, 0xF5, 102, 0x90, 0xE7, 0xE8, 7, 0xB8, 0x60, 72, 230, 30, 83, 0xF3, 0x92, 0xA4, 0x72, 140, 8, 21, 110, 0x86, 0, 0x84, 0xFA, 0xF4, 0x7F, 0x8A, 66, 25, 0xF6, 0xDB, 205, 20, 0x8D, 80, 18, 0xBA, 60, 6, 78, 0xEC, 0xB3, 53, 17, 0xA1, 0x88, 0x8E, 43, 0x94, 0x99, 0xB7, 0x71, 0x74, 0xD3, 0xE4, 0xBF, 58, 0xDE, 150, 14, 0xBC, 10, 0xED, 0x77, 0xFC, 55, 107, 3, 0x79, 0x89, 98, 0xC6, 0xD7, 0xC0, 210, 0x7C, 106, 0x8B, 34, 0xA3, 91, 5, 93, 2, 0x75, 0xD5, 97, 0xE3, 24, 0x8F, 85, 81, 0xAD, 0x1F, 11, 94, 0x85, 0xE5, 0xC2, 87, 99, 202, 61, 108, 180, 0xC5, 204, 0x70, 0xB2, 0x91, 89, 13, 71, 0x20, 200, 0x4F, 88, 0xE0, 1, 0xE2, 22, 56, 0xC4, 0x6F, 59, 15, 101, 70, 190, 0x7E, 45, 0x7B, 130, 0xF9, 0x40, 0xB5, 29, 0x73, 0xF8, 0xEB, 38, 0xC7, 0x87, 0x97, 37, 84, 0xB1, 40, 170, 0x98, 0x9D, 0xA5, 100, 109, 0x7A, 0xD4, 16, 0x81, 68, 0xEF, 73, 0xD6, 0xAE, 46, 0xDD, 0x76, 92, 0x2F, 0xA7, 28, 201, 9, 105, 0x9A, 0x83, 0xCF, 41, 57, 0xB9, 0xE9, 76, 0xFF, 67, 0xAB};
            AlgParams.ekb = new short[]{93, 190, 0x9B, 0x8B, 17, 0x99, 110, 77, 89, 0xF3, 0x85, 0xA6, 0x3F, 0xB7, 0x83, 0xC5, 0xE4, 0x73, 107, 58, 104, 90, 0xC0, 71, 0xA0, 100, 52, 12, 0xF1, 0xD0, 82, 0xA5, 0xB9, 30, 150, 67, 65, 0xD8, 0xD4, 44, 0xDB, 0xF8, 7, 0x77, 42, 202, 0xEB, 0xEF, 16, 28, 22, 13, 56, 0x72, 0x2F, 0x89, 0xC1, 0xF9, 0x80, 0xC4, 109, 0xAE, 0x30, 61, 206, 0x20, 99, 0xFE, 230, 26, 0xC7, 0xB8, 80, 0xE8, 36, 23, 0xFC, 37, 0x6F, 0xBB, 106, 0xA3, 68, 83, 0xD9, 0xA2, 1, 0xAB, 0xBC, 0xB6, 0x1F, 0x98, 0xEE, 0x9A, 0xA7, 45, 0x4F, 0x9E, 0x8E, 0xAC, 0xE0, 0xC6, 73, 70, 41, 0xF4, 0x94, 0x8A, 0xAF, 0xE1, 91, 0xC3, 0xB3, 0x7B, 87, 209, 0x7C, 0x9C, 0xED, 0x87, 0x40, 140, 0xE2, 203, 0x93, 20, 201, 97, 46, 0xE5, 204, 0xF6, 94, 0xA8, 92, 0xD6, 0x75, 0x8D, 98, 0x95, 88, 105, 0x76, 0xA1, 74, 0xB5, 85, 9, 120, 51, 130, 0xD7, 0xDD, 0x79, 0xF5, 27, 11, 0xDE, 38, 33, 40, 0x74, 4, 0x97, 86, 0xDF, 60, 0xF0, 55, 57, 220, 0xFF, 6, 0xA4, 0xEA, 66, 8, 0xDA, 180, 0x71, 0xB0, 0xCF, 18, 0x7A, 78, 0xFA, 108, 29, 0x84, 0, 200, 0x7F, 0x91, 69, 170, 43, 0xC2, 0xB1, 0x8F, 0xD5, 0xBA, 0xF2, 0xAD, 25, 0xB2, 103, 54, 0xF7, 15, 10, 0x92, 0x7D, 0xE3, 0x9D, 0xE9, 0x90, 62, 35, 39, 102, 19, 0xEC, 0x81, 21, 0xBD, 34, 0xBF, 0x9F, 0x7E, 0xA9, 81, 75, 76, 0xFB, 2, 0xD3, 0x70, 0x86, 49, 0xE7, 59, 5, 3, 84, 0x60, 72, 101, 24, 210, 205, 0x5F, 50, 0x88, 14, 53, 0xFD};
        }

        @Override
        protected byte[] engineGetEncoded() {
        }

        @Override
        protected byte[] engineGetEncoded(String s) throws IOException {
            if(this.isASN1FormatString(s)) {
                return this.parameterVersion == -1 ? new RC2CBCParameter(this.engineGetEncoded()).getEncoded() : new RC2CBCParameter(this.parameterVersion, this.engineGetEncoded()).getEncoded();
            }
            return s.equals("RAW") ? this.engineGetEncoded() : null;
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

    public static class CBCMAC extends BaseMac {
        public CBCMAC() {
            super(new CBCBlockCipherMac(new RC2Engine()));
        }
    }

    public static class CFB8MAC extends BaseMac {
    }

    public static class ECB extends BaseBlockCipher {
    }

    public static class KeyGenerator extends BaseKeyGenerator {
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class PBEWithMD2KeyFactory extends PBESecretKeyFactory {
        public PBEWithMD2KeyFactory() {
            super("PBEwithMD2andRC2", PKCSObjectIdentifiers.pbeWithMD2AndRC2_CBC, true, 0, 5, 0x40, 0x40);
        }
    }

    public static class PBEWithMD5AndRC2 extends BaseBlockCipher {
    }

    public static class PBEWithMD5KeyFactory extends PBESecretKeyFactory {
    }

    public static class PBEWithSHA1AndRC2 extends BaseBlockCipher {
        public PBEWithSHA1AndRC2() {
            super(new CBCBlockCipher(new RC2Engine()), 0, 1, 0x40, 8);
        }
    }

    public static class PBEWithSHA1KeyFactory extends PBESecretKeyFactory {
    }

    public static class PBEWithSHAAnd128BitKeyFactory extends PBESecretKeyFactory {
    }

    public static class PBEWithSHAAnd128BitRC2 extends BaseBlockCipher {
    }

    public static class PBEWithSHAAnd40BitKeyFactory extends PBESecretKeyFactory {
    }

    public static class PBEWithSHAAnd40BitRC2 extends BaseBlockCipher {
        public PBEWithSHAAnd40BitRC2() {
            super(new CBCBlockCipher(new RC2Engine()), 2, 1, 40, 8);
        }
    }

    public static class Wrap extends BaseWrapCipher {
    }

}

