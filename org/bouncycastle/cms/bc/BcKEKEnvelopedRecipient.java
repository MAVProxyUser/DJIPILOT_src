package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.InputDecryptor;
import org.bouncycastle.operator.bc.BcSymmetricKeyUnwrapper;

public class BcKEKEnvelopedRecipient extends BcKEKRecipient {
    public BcKEKEnvelopedRecipient(BcSymmetricKeyUnwrapper bcSymmetricKeyUnwrapper0) {
    }

    @Override  // org.bouncycastle.cms.KEKRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.bc.BcKEKEnvelopedRecipient.1 implements InputDecryptor {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Object val$dataCipher;

            org.bouncycastle.cms.bc.BcKEKEnvelopedRecipient.1(BcKEKEnvelopedRecipient bcKEKEnvelopedRecipient0, AlgorithmIdentifier algorithmIdentifier0, Object object0) {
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

