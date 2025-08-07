package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.cms.CCMParameters;
import org.bouncycastle.asn1.cms.GCMParameters;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.modes.CCMBlockCipher;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import org.bouncycastle.jcajce.spec.AEADParameterSpec;

public final class AES {
    public static class AESCCMMAC extends BaseMac {
        static class CCMMac implements Mac {
            private final CCMBlockCipher ccm;
            private int macLength;

            private CCMMac() {
            }

            CCMMac(org.bouncycastle.jcajce.provider.symmetric.AES.1 aES$10) {
            }

            @Override  // org.bouncycastle.crypto.Mac
            public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
            }

            @Override  // org.bouncycastle.crypto.Mac
            public String getAlgorithmName() {
            }

            @Override  // org.bouncycastle.crypto.Mac
            public int getMacSize() {
            }

            @Override  // org.bouncycastle.crypto.Mac
            public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
            }

            @Override  // org.bouncycastle.crypto.Mac
            public void reset() {
                this.ccm.reset();
            }

            @Override  // org.bouncycastle.crypto.Mac
            public void update(byte b) throws IllegalStateException {
            }

            @Override  // org.bouncycastle.crypto.Mac
            public void update(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalStateException {
                this.ccm.processAADBytes(arr_b, v, v1);
            }
        }

    }

    public static class AESCMAC extends BaseMac {
    }

    public static class AESGMAC extends BaseMac {
    }

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        }
    }

    public static class AlgParamGenCCM extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        }
    }

    public static class AlgParamGenGCM extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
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
            if(this.isASN1FormatString(s)) {
                return this.ccmParams.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
        }

        @Override
        protected void engineInit(byte[] arr_b) throws IOException {
        }

        @Override
        protected void engineInit(byte[] arr_b, String s) throws IOException {
            if(this.isASN1FormatString(s)) {
                this.ccmParams = CCMParameters.getInstance(arr_b);
                return;
            }
            throw new IOException("unknown format specified");
        }

        @Override
        protected String engineToString() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
            if(class0 != AlgorithmParameterSpec.class && !GcmSpecUtil.isGcmSpec(class0)) {
                if(class0 == AEADParameterSpec.class) {
                    return new AEADParameterSpec(this.ccmParams.getNonce(), this.ccmParams.getIcvLen() * 8);
                }
                if(class0 == IvParameterSpec.class) {
                    return new IvParameterSpec(this.ccmParams.getNonce());
                }
                throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + class0.getName());
            }
            return GcmSpecUtil.gcmSpecExists() ? GcmSpecUtil.extractGcmSpec(this.ccmParams.toASN1Primitive()) : new AEADParameterSpec(this.ccmParams.getNonce(), this.ccmParams.getIcvLen() * 8);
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
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CCM extends BaseBlockCipher {
    }

    public static class CFB extends BaseBlockCipher {
    }

    public static class ECB extends BaseBlockCipher {
    }

    public static class GCM extends BaseBlockCipher {
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
    }

    public static class KeyGen128 extends KeyGen {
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
        private static final String wrongAES128;
        private static final String wrongAES192;
        private static final String wrongAES256;

        static {
            Mappings.PREFIX = AES.class.getName();
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class OFB extends BaseBlockCipher {
    }

    public static class PBEWithAESCBC extends BaseBlockCipher {
    }

    public static class PBEWithMD5And128BitAESCBCOpenSSL extends PBESecretKeyFactory {
    }

    public static class PBEWithMD5And192BitAESCBCOpenSSL extends PBESecretKeyFactory {
    }

    public static class PBEWithMD5And256BitAESCBCOpenSSL extends PBESecretKeyFactory {
    }

    public static class PBEWithSHA1AESCBC128 extends BaseBlockCipher {
    }

    public static class PBEWithSHA1AESCBC192 extends BaseBlockCipher {
    }

    public static class PBEWithSHA1AESCBC256 extends BaseBlockCipher {
    }

    public static class PBEWithSHA256AESCBC128 extends BaseBlockCipher {
    }

    public static class PBEWithSHA256AESCBC192 extends BaseBlockCipher {
    }

    public static class PBEWithSHA256AESCBC256 extends BaseBlockCipher {
    }

    public static class PBEWithSHA256And128BitAESBC extends PBESecretKeyFactory {
    }

    public static class PBEWithSHA256And192BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And192BitAESBC() {
            super("PBEWithSHA256And192BitAES-CBC-BC", null, true, 2, 4, 0xC0, 0x80);
        }
    }

    public static class PBEWithSHA256And256BitAESBC extends PBESecretKeyFactory {
    }

    public static class PBEWithSHAAnd128BitAESBC extends PBESecretKeyFactory {
    }

    public static class PBEWithSHAAnd192BitAESBC extends PBESecretKeyFactory {
    }

    public static class PBEWithSHAAnd256BitAESBC extends PBESecretKeyFactory {
    }

    public static class Poly1305 extends BaseMac {
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
    }

    public static class RFC5649Wrap extends BaseWrapCipher {
    }

    public static class Wrap extends BaseWrapCipher {
    }

    public static class WrapPad extends BaseWrapCipher {
    }

    private static final Class gcmSpecClass;
    private static final Map generalAesAttributes;

    static {
        AES.gcmSpecClass = AES.lookup("javax.crypto.spec.GCMParameterSpec");
        AES.generalAesAttributes = new HashMap();
        AES.generalAesAttributes.put("SupportedKeyClasses", "javax.crypto.SecretKey");
        AES.generalAesAttributes.put("SupportedKeyFormats", "RAW");
    }

    static Map access$100() {
    }

    private static Class lookup(String s) {
    }

    class org.bouncycastle.jcajce.provider.symmetric.AES.1 {
    }

}

