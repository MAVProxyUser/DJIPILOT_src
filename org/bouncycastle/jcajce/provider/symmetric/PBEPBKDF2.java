package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public class PBEPBKDF2 {
    public static class AlgParams extends BaseAlgorithmParameters {
        PBKDF2Params params;

        @Override
        protected byte[] engineGetEncoded() {
            try {
                return this.params.getEncoded("DER");
            }
            catch(IOException iOException0) {
                throw new RuntimeException("Oooops! " + iOException0.toString());
            }
        }

        @Override
        protected byte[] engineGetEncoded(String s) {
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
            return "PBKDF2 Parameters";
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    public static class BasePBKDF2 extends BaseSecretKeyFactory {
        private int defaultDigest;
        private int scheme;

        public BasePBKDF2(String s, int v) {
        }

        public BasePBKDF2(String s, int v, int v1) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
        }

        private int getDigestCode(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws InvalidKeySpecException {
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class PBKDF2with8BIT extends BasePBKDF2 {
    }

    public static class PBKDF2withSHA224 extends BasePBKDF2 {
    }

    public static class PBKDF2withSHA256 extends BasePBKDF2 {
    }

    public static class PBKDF2withSHA384 extends BasePBKDF2 {
        public PBKDF2withSHA384() {
            super("PBKDF2", 5, 8);
        }
    }

    public static class PBKDF2withSHA512 extends BasePBKDF2 {
    }

    public static class PBKDF2withUTF8 extends BasePBKDF2 {
    }

}

