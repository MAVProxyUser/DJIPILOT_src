package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.InputDecryptor;

public class JceKeyTransEnvelopedRecipient extends JceKeyTransRecipient {
    public JceKeyTransEnvelopedRecipient(PrivateKey privateKey0) {
        super(privateKey0);
    }

    @Override  // org.bouncycastle.cms.KeyTransRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient.1 implements InputDecryptor {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Cipher val$dataCipher;

            org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient.1(AlgorithmIdentifier algorithmIdentifier0, Cipher cipher0) {
                JceKeyTransEnvelopedRecipient.this = jceKeyTransEnvelopedRecipient0;
                this.val$contentEncryptionAlgorithm = algorithmIdentifier0;
                this.val$dataCipher = cipher0;
                super();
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

