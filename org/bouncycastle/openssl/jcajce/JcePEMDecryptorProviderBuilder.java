package org.bouncycastle.openssl.jcajce;

import java.security.Provider;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.openssl.PEMDecryptor;
import org.bouncycastle.openssl.PEMDecryptorProvider;
import org.bouncycastle.openssl.PEMException;

public class JcePEMDecryptorProviderBuilder {
    private JcaJceHelper helper;

    public JcePEMDecryptorProviderBuilder() {
        this.helper = new DefaultJcaJceHelper();
    }

    static JcaJceHelper access$000(JcePEMDecryptorProviderBuilder jcePEMDecryptorProviderBuilder0) {
    }

    public PEMDecryptorProvider build(char[] arr_c) {

        class org.bouncycastle.openssl.jcajce.JcePEMDecryptorProviderBuilder.1 implements PEMDecryptorProvider {
            final char[] val$password;

            org.bouncycastle.openssl.jcajce.JcePEMDecryptorProviderBuilder.1(JcePEMDecryptorProviderBuilder jcePEMDecryptorProviderBuilder0, char[] arr_c) {
            }

            @Override  // org.bouncycastle.openssl.PEMDecryptorProvider
            public PEMDecryptor get(String s) {
                return new PEMDecryptor(s) {
                    final String val$dekAlgName;

                    @Override  // org.bouncycastle.openssl.PEMDecryptor
                    public byte[] decrypt(byte[] arr_b, byte[] arr_b1) throws PEMException {
                    }
                };
            }
        }

    }

    public JcePEMDecryptorProviderBuilder setProvider(String s) {
    }

    public JcePEMDecryptorProviderBuilder setProvider(Provider provider0) {
    }
}

