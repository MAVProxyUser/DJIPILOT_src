package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.generators.DESKeyGenerator;
import org.bouncycastle.crypto.macs.CFBBlockCipherMac;
import org.bouncycastle.crypto.macs.ISO9797Alg3Mac;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public final class DES {
    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override
        protected AlgorithmParameters engineGenerateParameters() {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        }
    }

    public static class CBC extends BaseBlockCipher {
    }

    public static class CBCMAC extends BaseMac {
    }

    public static class CMAC extends BaseMac {
    }

    public static class DES64 extends BaseMac {
    }

    public static class DES64with7816d4 extends BaseMac {
    }

    public static class DES9797Alg3 extends BaseMac {
    }

    public static class DES9797Alg3with7816d4 extends BaseMac {
        public DES9797Alg3with7816d4() {
            super(new ISO9797Alg3Mac(new DESEngine(), new ISO7816d4Padding()));
        }
    }

    public static class DESCFB8 extends BaseMac {
        public DESCFB8() {
            super(new CFBBlockCipherMac(new DESEngine()));
        }
    }

    public static class DESPBEKeyFactory extends BaseSecretKeyFactory {
        private int digest;
        private boolean forCipher;
        private int ivSize;
        private int keySize;
        private int scheme;

        public DESPBEKeyFactory(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, int v, int v1, int v2, int v3) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
        }
    }

    public static class ECB extends BaseBlockCipher {
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
            return (keySpec0 instanceof DESKeySpec) ? new SecretKeySpec(((DESKeySpec)keySpec0).getKey(), "DES") : super.engineGenerateSecret(keySpec0);
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public KeySpec engineGetKeySpec(SecretKey secretKey0, Class class0) throws InvalidKeySpecException {
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("DES", 0x40, new DESKeyGenerator());
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator
        public SecretKey engineGenerateKey() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator
        public void engineInit(int v, SecureRandom secureRandom0) {
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PACKAGE;
        private static final String PREFIX;

        static {
        }

        private void addAlias(ConfigurableProvider configurableProvider0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
            configurableProvider0.addAlgorithm("Alg.Alias.KeyGenerator." + aSN1ObjectIdentifier0.getId(), s);
            configurableProvider0.addAlgorithm("Alg.Alias.KeyFactory." + aSN1ObjectIdentifier0.getId(), s);
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
            configurableProvider0.addAlgorithm("Cipher.DES", Mappings.PREFIX + "$ECB");
            configurableProvider0.addAlgorithm("Cipher", OIWObjectIdentifiers.desCBC, Mappings.PREFIX + "$CBC");
            this.addAlias(configurableProvider0, OIWObjectIdentifiers.desCBC, "DES");
            configurableProvider0.addAlgorithm("Cipher.DESRFC3211WRAP", Mappings.PREFIX + "$RFC3211");
            configurableProvider0.addAlgorithm("KeyGenerator.DES", Mappings.PREFIX + "$KeyGenerator");
            configurableProvider0.addAlgorithm("SecretKeyFactory.DES", Mappings.PREFIX + "$KeyFactory");
            configurableProvider0.addAlgorithm("Mac.DESCMAC", Mappings.PREFIX + "$CMAC");
            configurableProvider0.addAlgorithm("Mac.DESMAC", Mappings.PREFIX + "$CBCMAC");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DES", "DESMAC");
            configurableProvider0.addAlgorithm("Mac.DESMAC/CFB8", Mappings.PREFIX + "$DESCFB8");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DES/CFB8", "DESMAC/CFB8");
            configurableProvider0.addAlgorithm("Mac.DESMAC64", Mappings.PREFIX + "$DES64");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DES64", "DESMAC64");
            configurableProvider0.addAlgorithm("Mac.DESMAC64WITHISO7816-4PADDING", Mappings.PREFIX + "$DES64with7816d4");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DES64WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESISO9797ALG1MACWITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESISO9797ALG1WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("Mac.DESWITHISO9797", Mappings.PREFIX + "$DES9797Alg3");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.DESISO9797MAC", "DESWITHISO9797");
            configurableProvider0.addAlgorithm("Mac.ISO9797ALG3MAC", Mappings.PREFIX + "$DES9797Alg3");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.ISO9797ALG3", "ISO9797ALG3MAC");
            configurableProvider0.addAlgorithm("Mac.ISO9797ALG3WITHISO7816-4PADDING", Mappings.PREFIX + "$DES9797Alg3with7816d4");
            configurableProvider0.addAlgorithm("Alg.Alias.Mac.ISO9797ALG3MACWITHISO7816-4PADDING", "ISO9797ALG3WITHISO7816-4PADDING");
            configurableProvider0.addAlgorithm("AlgorithmParameters.DES", "org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameters", OIWObjectIdentifiers.desCBC, "DES");
            configurableProvider0.addAlgorithm("AlgorithmParameterGenerator.DES", Mappings.PREFIX + "$AlgParamGen");
            configurableProvider0.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + OIWObjectIdentifiers.desCBC, "DES");
            configurableProvider0.addAlgorithm("Cipher.PBEWITHMD2ANDDES", Mappings.PREFIX + "$PBEWithMD2");
            configurableProvider0.addAlgorithm("Cipher.PBEWITHMD5ANDDES", Mappings.PREFIX + "$PBEWithMD5");
            configurableProvider0.addAlgorithm("Cipher.PBEWITHSHA1ANDDES", Mappings.PREFIX + "$PBEWithSHA1");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher", PKCSObjectIdentifiers.pbeWithMD2AndDES_CBC, "PBEWITHMD2ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher", PKCSObjectIdentifiers.pbeWithMD5AndDES_CBC, "PBEWITHMD5ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher", PKCSObjectIdentifiers.pbeWithSHA1AndDES_CBC, "PBEWITHSHA1ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHMD2ANDDES", Mappings.PREFIX + "$PBEWithMD2KeyFactory");
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHMD5ANDDES", Mappings.PREFIX + "$PBEWithMD5KeyFactory");
            configurableProvider0.addAlgorithm("SecretKeyFactory.PBEWITHSHA1ANDDES", Mappings.PREFIX + "$PBEWithSHA1KeyFactory");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory." + PKCSObjectIdentifiers.pbeWithMD2AndDES_CBC, "PBEWITHMD2ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory." + PKCSObjectIdentifiers.pbeWithMD5AndDES_CBC, "PBEWITHMD5ANDDES");
            configurableProvider0.addAlgorithm("Alg.Alias.SecretKeyFactory." + PKCSObjectIdentifiers.pbeWithSHA1AndDES_CBC, "PBEWITHSHA1ANDDES");
        }
    }

    public static class PBEWithMD2 extends BaseBlockCipher {
    }

    public static class PBEWithMD2KeyFactory extends DESPBEKeyFactory {
    }

    public static class PBEWithMD5 extends BaseBlockCipher {
    }

    public static class PBEWithMD5KeyFactory extends DESPBEKeyFactory {
        public PBEWithMD5KeyFactory() {
            super("PBEwithMD5andDES", PKCSObjectIdentifiers.pbeWithMD5AndDES_CBC, true, 0, 0, 0x40, 0x40);
        }
    }

    public static class PBEWithSHA1 extends BaseBlockCipher {
    }

    public static class PBEWithSHA1KeyFactory extends DESPBEKeyFactory {
    }

    public static class RFC3211 extends BaseWrapCipher {
    }

}

