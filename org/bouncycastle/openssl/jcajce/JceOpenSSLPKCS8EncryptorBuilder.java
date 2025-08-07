package org.bouncycastle.openssl.jcajce;

import java.io.OutputStream;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OutputEncryptor;

public class JceOpenSSLPKCS8EncryptorBuilder {
    public static final String AES_128_CBC;
    public static final String AES_192_CBC;
    public static final String AES_256_CBC;
    public static final String DES3_CBC;
    public static final String PBE_SHA1_2DES;
    public static final String PBE_SHA1_3DES;
    public static final String PBE_SHA1_RC2_128;
    public static final String PBE_SHA1_RC2_40;
    public static final String PBE_SHA1_RC4_128;
    public static final String PBE_SHA1_RC4_40;
    private ASN1ObjectIdentifier algOID;
    private Cipher cipher;
    private JcaJceHelper helper;
    int iterationCount;
    private SecretKey key;
    private AlgorithmParameterGenerator paramGen;
    private AlgorithmParameters params;
    private char[] password;
    private SecureRandom random;
    byte[] salt;

    static {
    }

    public JceOpenSSLPKCS8EncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this.helper = new DefaultJcaJceHelper();
        this.algOID = aSN1ObjectIdentifier0;
        this.iterationCount = 0x800;
    }

    static Cipher access$000(JceOpenSSLPKCS8EncryptorBuilder jceOpenSSLPKCS8EncryptorBuilder0) {
    }

    static SecretKey access$100(JceOpenSSLPKCS8EncryptorBuilder jceOpenSSLPKCS8EncryptorBuilder0) {
    }

    public OutputEncryptor build() throws OperatorCreationException {

        class org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8EncryptorBuilder.1 implements OutputEncryptor {
            final AlgorithmIdentifier val$algID;

            org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8EncryptorBuilder.1(AlgorithmIdentifier algorithmIdentifier0) {
                JceOpenSSLPKCS8EncryptorBuilder.this = jceOpenSSLPKCS8EncryptorBuilder0;
                this.val$algID = algorithmIdentifier0;
                super();
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public GenericKey getKey() {
            }

            @Override  // org.bouncycastle.operator.OutputEncryptor
            public OutputStream getOutputStream(OutputStream outputStream0) {
            }
        }

    }

    public JceOpenSSLPKCS8EncryptorBuilder setIterationCount(int v) {
    }

    public JceOpenSSLPKCS8EncryptorBuilder setPasssword(char[] arr_c) {
    }

    public JceOpenSSLPKCS8EncryptorBuilder setProvider(String s) {
    }

    public JceOpenSSLPKCS8EncryptorBuilder setProvider(Provider provider0) {
    }

    public JceOpenSSLPKCS8EncryptorBuilder setRandom(SecureRandom secureRandom0) {
    }
}

