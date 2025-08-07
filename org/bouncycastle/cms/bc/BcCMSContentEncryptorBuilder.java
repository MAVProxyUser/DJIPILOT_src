package org.bouncycastle.cms.bc;

import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OutputEncryptor;

public class BcCMSContentEncryptorBuilder {
    class CMSOutputEncryptor implements OutputEncryptor {
        private AlgorithmIdentifier algorithmIdentifier;
        private Object cipher;
        private KeyParameter encKey;

        CMSOutputEncryptor(BcCMSContentEncryptorBuilder bcCMSContentEncryptorBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v, SecureRandom secureRandom0) throws CMSException {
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

    private final ASN1ObjectIdentifier encryptionOID;
    private EnvelopedDataHelper helper;
    private final int keySize;
    private static Map keySizes;
    private SecureRandom random;

    static {
    }

    public BcCMSContentEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public BcCMSContentEncryptorBuilder(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v) {
        this.helper = new EnvelopedDataHelper();
        this.encryptionOID = aSN1ObjectIdentifier0;
        this.keySize = v;
    }

    static EnvelopedDataHelper access$000(BcCMSContentEncryptorBuilder bcCMSContentEncryptorBuilder0) {
    }

    public OutputEncryptor build() throws CMSException {
        return new CMSOutputEncryptor(this, this.encryptionOID, this.keySize, this.random);
    }

    private static int getKeySize(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public BcCMSContentEncryptorBuilder setSecureRandom(SecureRandom secureRandom0) {
    }
}

