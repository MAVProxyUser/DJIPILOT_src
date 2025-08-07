package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KeyTransRecipientId;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.InputDecryptor;

public class JceKTSKeyTransEnvelopedRecipient extends JceKTSKeyTransRecipient {
    public JceKTSKeyTransEnvelopedRecipient(PrivateKey privateKey0, KeyTransRecipientId keyTransRecipientId0) throws IOException {
    }

    @Override  // org.bouncycastle.cms.KeyTransRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.jcajce.JceKTSKeyTransEnvelopedRecipient.1 implements InputDecryptor {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Cipher val$dataCipher;

            org.bouncycastle.cms.jcajce.JceKTSKeyTransEnvelopedRecipient.1(JceKTSKeyTransEnvelopedRecipient jceKTSKeyTransEnvelopedRecipient0, AlgorithmIdentifier algorithmIdentifier0, Cipher cipher0) {
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return this.val$contentEncryptionAlgorithm;
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public InputStream getInputStream(InputStream inputStream0) {
            }
        }

    }
}

