package org.bouncycastle.openssl.jcajce;

import java.io.InputStream;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.CharToByteConverter;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.InputDecryptor;
import org.bouncycastle.operator.InputDecryptorProvider;
import org.bouncycastle.operator.OperatorCreationException;

public class JceOpenSSLPKCS8DecryptorProviderBuilder {
    private JcaJceHelper helper;

    public JceOpenSSLPKCS8DecryptorProviderBuilder() {
        this.helper = new DefaultJcaJceHelper();
        this.helper = new DefaultJcaJceHelper();
    }

    static JcaJceHelper access$000(JceOpenSSLPKCS8DecryptorProviderBuilder jceOpenSSLPKCS8DecryptorProviderBuilder0) {
    }

    public InputDecryptorProvider build(char[] arr_c) throws OperatorCreationException {

        class org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1 implements InputDecryptorProvider {
            final char[] val$password;

            org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1(JceOpenSSLPKCS8DecryptorProviderBuilder jceOpenSSLPKCS8DecryptorProviderBuilder0, char[] arr_c) {
            }

            @Override  // org.bouncycastle.operator.InputDecryptorProvider
            public InputDecryptor get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {

                class org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1.1 implements CharToByteConverter {
                    org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1.1(org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1 jceOpenSSLPKCS8DecryptorProviderBuilder$10) {
                    }

                    @Override  // org.bouncycastle.crypto.CharToByteConverter
                    public byte[] convert(char[] arr_c) {
                    }

                    @Override  // org.bouncycastle.crypto.CharToByteConverter
                    public String getType() {
                    }
                }


                class org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1.2 implements InputDecryptor {
                    final AlgorithmIdentifier val$algorithm;
                    final Cipher val$cipher;

                    org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1.2(org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder.1 jceOpenSSLPKCS8DecryptorProviderBuilder$10, AlgorithmIdentifier algorithmIdentifier0, Cipher cipher0) {
                    }

                    @Override  // org.bouncycastle.operator.InputDecryptor
                    public AlgorithmIdentifier getAlgorithmIdentifier() {
                    }

                    @Override  // org.bouncycastle.operator.InputDecryptor
                    public InputStream getInputStream(InputStream inputStream0) {
                        return new CipherInputStream(inputStream0, this.val$cipher);
                    }
                }

            }
        }

    }

    public JceOpenSSLPKCS8DecryptorProviderBuilder setProvider(String s) {
    }

    public JceOpenSSLPKCS8DecryptorProviderBuilder setProvider(Provider provider0) {
    }
}

