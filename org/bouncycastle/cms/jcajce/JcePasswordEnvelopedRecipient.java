package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import java.security.Key;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.InputDecryptor;

public class JcePasswordEnvelopedRecipient extends JcePasswordRecipient {
    public JcePasswordEnvelopedRecipient(char[] arr_c) {
        super(arr_c);
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b, byte[] arr_b1) throws CMSException {
        Key key0 = this.extractSecretKey(algorithmIdentifier0, algorithmIdentifier1, arr_b, arr_b1);
        return new RecipientOperator(new InputDecryptor(algorithmIdentifier1, this.helper.createContentCipher(key0, algorithmIdentifier1)) {
            final AlgorithmIdentifier val$contentEncryptionAlgorithm;
            final Cipher val$dataCipher;

            @Override  // org.bouncycastle.operator.InputDecryptor
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.InputDecryptor
            public InputStream getInputStream(InputStream inputStream0) {
            }
        });
    }
}

