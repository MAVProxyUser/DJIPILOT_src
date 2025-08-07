package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.io.CipherInputStream;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.operator.InputDecryptor;

public class BcRSAKeyTransEnvelopedRecipient extends BcKeyTransRecipient {
    public BcRSAKeyTransEnvelopedRecipient(AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    @Override  // org.bouncycastle.cms.KeyTransRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.bc.BcRSAKeyTransEnvelopedRecipient.1 implements InputDecryptor {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Object val$dataCipher;

            org.bouncycastle.cms.bc.BcRSAKeyTransEnvelopedRecipient.1(BcRSAKeyTransEnvelopedRecipient bcRSAKeyTransEnvelopedRecipient0, AlgorithmIdentifier algorithmIdentifier0, Object object0) {
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public InputStream getInputStream(InputStream inputStream0) {
                return (this.val$dataCipher instanceof BufferedBlockCipher) ? new CipherInputStream(inputStream0, ((BufferedBlockCipher)this.val$dataCipher)) : new CipherInputStream(inputStream0, ((StreamCipher)this.val$dataCipher));
            }
        }

    }
}

