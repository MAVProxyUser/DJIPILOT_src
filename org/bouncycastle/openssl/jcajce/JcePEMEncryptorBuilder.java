package org.bouncycastle.openssl.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.openssl.PEMEncryptor;
import org.bouncycastle.openssl.PEMException;

public class JcePEMEncryptorBuilder {
    private final String algorithm;
    private JcaJceHelper helper;
    private SecureRandom random;

    public JcePEMEncryptorBuilder(String s) {
    }

    static String access$000(JcePEMEncryptorBuilder jcePEMEncryptorBuilder0) {
        return jcePEMEncryptorBuilder0.algorithm;
    }

    static JcaJceHelper access$100(JcePEMEncryptorBuilder jcePEMEncryptorBuilder0) {
    }

    public PEMEncryptor build(char[] arr_c) {

        class org.bouncycastle.openssl.jcajce.JcePEMEncryptorBuilder.1 implements PEMEncryptor {
            final byte[] val$iv;
            final char[] val$password;

            org.bouncycastle.openssl.jcajce.JcePEMEncryptorBuilder.1(JcePEMEncryptorBuilder jcePEMEncryptorBuilder0, byte[] arr_b, char[] arr_c) {
            }

            @Override  // org.bouncycastle.openssl.PEMEncryptor
            public byte[] encrypt(byte[] arr_b) throws PEMException {
            }

            @Override  // org.bouncycastle.openssl.PEMEncryptor
            public String getAlgorithm() {
            }

            @Override  // org.bouncycastle.openssl.PEMEncryptor
            public byte[] getIV() {
                return this.val$iv;
            }
        }

    }

    public JcePEMEncryptorBuilder setProvider(String s) {
    }

    public JcePEMEncryptorBuilder setProvider(Provider provider0) {
    }

    public JcePEMEncryptorBuilder setSecureRandom(SecureRandom secureRandom0) {
    }
}

