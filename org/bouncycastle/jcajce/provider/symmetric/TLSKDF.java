package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import org.bouncycastle.jcajce.spec.TLSKeyMaterialSpec;

public class TLSKDF {
    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static final class TLS10 extends TLSKeyMaterialFactory {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
        }
    }

    public static final class TLS11 extends TLSKeyMaterialFactory {
        public TLS11() {
            super("TLS11KDF");
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
        }
    }

    public static class TLS12 extends TLSKeyMaterialFactory {
        private final Mac prf;

        protected TLS12(String s, Mac mac0) {
        }

        private byte[] PRF(TLSKeyMaterialSpec tLSKeyMaterialSpec0, Mac mac0) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
        }
    }

    public static final class TLS12withSHA256 extends TLS12 {
    }

    public static final class TLS12withSHA384 extends TLS12 {
    }

    public static final class TLS12withSHA512 extends TLS12 {
    }

    public static class TLSKeyMaterialFactory extends BaseSecretKeyFactory {
        protected TLSKeyMaterialFactory(String s) {
        }
    }

    private static byte[] PRF_legacy(TLSKeyMaterialSpec tLSKeyMaterialSpec0) {
    }

    static byte[] access$000(TLSKeyMaterialSpec tLSKeyMaterialSpec0) {
    }

    static void access$100(Mac mac0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    private static void hmac_hash(Mac mac0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }
}

