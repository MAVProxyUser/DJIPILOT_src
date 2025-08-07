package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.InputDecryptor;

public class BcPasswordEnvelopedRecipient extends BcPasswordRecipient {
    public BcPasswordEnvelopedRecipient(char[] arr_c) {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b, byte[] arr_b1) throws CMSException {

        class org.bouncycastle.cms.bc.BcPasswordEnvelopedRecipient.1 implements InputDecryptor {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Object val$dataCipher;

            org.bouncycastle.cms.bc.BcPasswordEnvelopedRecipient.1(BcPasswordEnvelopedRecipient bcPasswordEnvelopedRecipient0, AlgorithmIdentifier algorithmIdentifier0, Object object0) {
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

