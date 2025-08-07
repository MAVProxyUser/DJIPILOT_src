package org.bouncycastle.cert.crmf.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.operator.SecretKeySizeProvider;

public class JceCRMFEncryptorBuilder {
    class CRMFOutputEncryptor implements OutputEncryptor {
        private AlgorithmIdentifier algorithmIdentifier;
        private Cipher cipher;
        private SecretKey encKey;

        CRMFOutputEncryptor(JceCRMFEncryptorBuilder jceCRMFEncryptorBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, SecureRandom secureRandom0) throws CRMFException {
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

    private static final SecretKeySizeProvider KEY_SIZE_PROVIDER;
    private final ASN1ObjectIdentifier encryptionOID;
    private CRMFHelper helper;
    private final int keySize;
    private SecureRandom random;

    static {
    }

    public JceCRMFEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public JceCRMFEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v) {
    }

    static CRMFHelper access$000(JceCRMFEncryptorBuilder jceCRMFEncryptorBuilder0) {
    }

    static SecretKeySizeProvider access$100() {
        return JceCRMFEncryptorBuilder.KEY_SIZE_PROVIDER;
    }

    public OutputEncryptor build() throws CRMFException {
    }

    public JceCRMFEncryptorBuilder setProvider(String s) {
    }

    public JceCRMFEncryptorBuilder setProvider(Provider provider0) {
        this.helper = new CRMFHelper(new ProviderJcaJceHelper(provider0));
        return this;
    }

    public JceCRMFEncryptorBuilder setSecureRandom(SecureRandom secureRandom0) {
    }
}

