package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class DESede {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DES parameter generation.");
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CBCMAC extends BaseMac {
    }

    public static class CMAC extends BaseMac {
    }

    public static class DESede64 extends BaseMac {
        public DESede64() {
            super(new CBCBlockCipherMac(new DESedeEngine(), 0x40));
        }
    }

    public static class DESede64with7816d4 extends BaseMac {
    }

    public static class DESedeCFB8 extends BaseMac {
    }

    public static class ECB extends BaseBlockCipher {
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public KeySpec engineGetKeySpec(SecretKey secretKey0, Class class0) throws InvalidKeySpecException {
        }
    }

    public static class KeyGenerator3 extends BaseKeyGenerator {
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        private boolean keySizeSet;

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator
        public SecretKey engineGenerateKey() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator
        public void engineInit(int v, SecureRandom secureRandom0) {
            super.engineInit(v, secureRandom0);
            this.keySizeSet = true;
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PACKAGE;
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("Cipher.DESEDE", Mappings.PREFIX + "$ECB");
            configurableProvider0.addAlgorithm("Cipher", PKCSObjectIdentifiers.des_EDE3_CBC, Mappings.PREFIX + "$CBC");
            configurableProvider0.addAlgorithm("Cipher.DESEDEWRAP", Mappings.PREFIX + "$Wrap");
            configurableProvider0.addAlgorithm("Cipher", PKCSObjectIdentifiers.id_alg_CMS3DESwrap, Mappings.PREFIX + "$Wrap");
            configurableProvider0.addAlgorithm("Cipher.DESEDERFC3211WRAP", Mappings.PREFIX + "$RFC3211");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.DESEDERFC3217WRAP", "DESEDEWRAP");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.TDEA", "DESEDE");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.TDEAWRAP", "DESEDEWRAP");
            configurableProvider0.addAlgorithm("Alg.Alias.KeyGenerator.TDEA", "DESEDE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.TDEA", "DESEDE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.TDEA", "DESEDE");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.TDEA", "DESEDE");
            if(configurableProvider0.hasAlgorithm("MessageDigest", "SHA-1")) {
                configurableProvider0.addAlgorithm("Cipher.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$PBEWithSHAAndDES3Key");
                configurableProvider0.addAlgorithm("Cipher.BROKENPBEWITHSHAAND3-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$BrokePBEWithSHAAndDES3Key");
                configurableProvider0.addAlgorithm("Cipher.OLDPBEWITHSHAAND3-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$OldPBEWithSHAAndDES3Key");
                configurableProvider0.addAlgorithm("Cipher.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$PBEWithSHAAndDES2Key");
                configurableProvider0.addAlgorithm("Cipher.BROKENPBEWITHSHAAND2-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$BrokePBEWithSHAAndDES2Key");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher", PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher", PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC, "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDDESEDE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND3-KEYTRIPLEDES-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND2-KEYTRIPLEDES-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND3-KEYDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND2-KEYDESEDE-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND3-KEYDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND2-KEYDESEDE-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            }
            configurableProvider0.addAlgorithm("KeyGenerator.DESEDE", Mappings.PREFIX + "$KeyGenerator");
            configurableProvider0.addAlgorithm("KeyGenerator." + PKCSObjectIdentifiers.des_EDE3_CBC, Mappings.PREFIX + "$KeyGenerator3");
            configurableProvider0.addAlgorithm("KeyGenerator.DESEDEWRAP", Mappings.PREFIX + "$KeyGenerator");
            configurableProvider0.addAlgorithm("SecretKeyFactory.DESEDE", Mappings.PREFIX + "$KeyFactory");
            configurableProvider0.addAlgorithm("SecretKeyFactory", OIWObjectIdentifiers.desEDE, Mappings.PREFIX + "$KeyFactory");
            configurableProvider0.addAlgorithm("Mac.DESEDECMAC", Mappings.PREFIX + "$CMAC");
            configurableProvider0.addAlgorithm("Mac.DESEDEMAC", Mappings.PREFIX + "$CBCMAC");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESEDE", "DESEDEMAC");
            configurableProvider0.addAlgorithm("Mac.DESEDEMAC/CFB8", Mappings.PREFIX + "$DESedeCFB8");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESEDE/CFB8", "DESEDEMAC/CFB8");
            configurableProvider0.addAlgorithm("Mac.DESEDEMAC64", Mappings.PREFIX + "$DESede64");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESEDE64", "DESEDEMAC64");
            configurableProvider0.addAlgorithm("Mac.DESEDEMAC64WITHISO7816-4PADDING", Mappings.PREFIX + "$DESede64with7816d4");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESEDE64WITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESEDEISO9797ALG1MACWITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESEDEISO9797ALG1WITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("AlgorithmParameters.DESEDE", "org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters." + PKCSObjectIdentifiers.des_EDE3_CBC, "DESEDE");
            configurableProvider0.addAlgorithm("AlgorithmParameterGenerator.DESEDE", Mappings.PREFIX + "$AlgParamGen");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + PKCSObjectIdentifiers.des_EDE3_CBC, "DESEDE");
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$PBEWithSHAAndDES3KeyFactory");
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", Mappings.PREFIX + "$PBEWithSHAAndDES2KeyFactory");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND3-KEYTRIPLEDES", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND2-KEYTRIPLEDES", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDDES3KEY-CBC", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDDES2KEY-CBC", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.3", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.4", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWithSHAAnd3KeyTripleDES", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.3", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.4", "PKCS12PBE");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWithSHAAnd3KeyTripleDES", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
        }
    }

    public static class PBEWithSHAAndDES2Key extends BaseBlockCipher {
    }

    public static class PBEWithSHAAndDES2KeyFactory extends DESPBEKeyFactory {
    }

    public static class PBEWithSHAAndDES3Key extends BaseBlockCipher {
    }

    public static class PBEWithSHAAndDES3KeyFactory extends DESPBEKeyFactory {
    }

    public static class RFC3211 extends BaseWrapCipher {
    }

    public static class Wrap extends BaseWrapCipher {
    }

}

