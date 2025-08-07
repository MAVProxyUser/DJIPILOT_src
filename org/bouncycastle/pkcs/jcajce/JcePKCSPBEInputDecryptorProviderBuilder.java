package org.bouncycastle.pkcs.jcajce;

import java.io.InputStream;
import java.security.Provider;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.InputDecryptor;
import org.bouncycastle.operator.InputDecryptorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.SecretKeySizeProvider;

public class JcePKCSPBEInputDecryptorProviderBuilder {
    private JcaJceHelper helper;
    private SecretKeySizeProvider keySizeProvider;
    private boolean wrongPKCS12Zero;

    static JcaJceHelper access$000(JcePKCSPBEInputDecryptorProviderBuilder jcePKCSPBEInputDecryptorProviderBuilder0) {
    }

    static boolean access$100(JcePKCSPBEInputDecryptorProviderBuilder jcePKCSPBEInputDecryptorProviderBuilder0) {
        return jcePKCSPBEInputDecryptorProviderBuilder0.wrongPKCS12Zero;
    }

    static SecretKeySizeProvider access$200(JcePKCSPBEInputDecryptorProviderBuilder jcePKCSPBEInputDecryptorProviderBuilder0) {
        return jcePKCSPBEInputDecryptorProviderBuilder0.keySizeProvider;
    }

    public InputDecryptorProvider build(char[] arr_c) {

        class org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1 implements InputDecryptorProvider {
            private Cipher cipher;
            private AlgorithmIdentifier encryptionAlg;
            final char[] val$password;

            org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1(JcePKCSPBEInputDecryptorProviderBuilder jcePKCSPBEInputDecryptorProviderBuilder0, char[] arr_c) {
            }

            static AlgorithmIdentifier access$300(org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1 jcePKCSPBEInputDecryptorProviderBuilder$10) {
            }

            static Cipher access$400(org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1 jcePKCSPBEInputDecryptorProviderBuilder$10) {
                return jcePKCSPBEInputDecryptorProviderBuilder$10.cipher;
            }

            @Override  // org.bouncycastle.operator.InputDecryptorProvider
            public InputDecryptor get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {

                class org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1.1 implements InputDecryptor {
                    org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1.1(org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder.1 jcePKCSPBEInputDecryptorProviderBuilder$10) {
                    }

                    @Override  // org.bouncycastle.operator.InputDecryptor
                    public AlgorithmIdentifier getAlgorithmIdentifier() {
                    }

                    @Override  // org.bouncycastle.operator.InputDecryptor
                    public InputStream getInputStream(InputStream inputStream0) {
                    }
                }

            }
        }

    }

    public JcePKCSPBEInputDecryptorProviderBuilder setKeySizeProvider(SecretKeySizeProvider secretKeySizeProvider0) {
        this.keySizeProvider = secretKeySizeProvider0;
        return this;
    }

    public JcePKCSPBEInputDecryptorProviderBuilder setProvider(String s) {
    }

    public JcePKCSPBEInputDecryptorProviderBuilder setProvider(Provider provider0) {
    }

    public JcePKCSPBEInputDecryptorProviderBuilder setTryWrongPKCS12Zero(boolean z) {
    }
}

