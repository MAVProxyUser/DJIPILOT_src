package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.DefaultSecretKeySizeProvider;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.operator.SecretKeySizeProvider;

public class JceCMSContentEncryptorBuilder {
    class CMSOutputEncryptor implements OutputEncryptor {
        private AlgorithmIdentifier algorithmIdentifier;
        private Cipher cipher;
        private SecretKey encKey;

        CMSOutputEncryptor(JceCMSContentEncryptorBuilder jceCMSContentEncryptorBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws CMSException {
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
    private AlgorithmParameters algorithmParameters;
    private final ASN1ObjectIdentifier encryptionOID;
    private EnvelopedDataHelper helper;
    private final int keySize;
    private SecureRandom random;

    static {
        JceCMSContentEncryptorBuilder.KEY_SIZE_PROVIDER = DefaultSecretKeySizeProvider.INSTANCE;
    }

    public JceCMSContentEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public JceCMSContentEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v) {
    }

    static EnvelopedDataHelper access$000(JceCMSContentEncryptorBuilder jceCMSContentEncryptorBuilder0) {
    }

    public OutputEncryptor build() throws CMSException {
    }

    public JceCMSContentEncryptorBuilder setAlgorithmParameters(AlgorithmParameters algorithmParameters0) {
        this.algorithmParameters = algorithmParameters0;
        return this;
    }

    public JceCMSContentEncryptorBuilder setProvider(String s) {
    }

    public JceCMSContentEncryptorBuilder setProvider(Provider provider0) {
    }

    public JceCMSContentEncryptorBuilder setSecureRandom(SecureRandom secureRandom0) {
        this.random = secureRandom0;
        return this;
    }
}

