package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.jcajce.JceGenericKey;

public class JcePasswordAuthenticatedRecipient extends JcePasswordRecipient {
    public JcePasswordAuthenticatedRecipient(char[] arr_c) {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b, byte[] arr_b1) throws CMSException {
        Key key0 = this.extractSecretKey(algorithmIdentifier0, algorithmIdentifier1, arr_b, arr_b1);
        return new RecipientOperator(new MacCalculator(algorithmIdentifier1, key0, this.helper.createContentMac(key0, algorithmIdentifier1)) {
            final AlgorithmIdentifier val$contentMacAlgorithm;
            final Mac val$dataMac;
            final Key val$secretKey;

            @Override  // org.bouncycastle.operator.MacCalculator
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public GenericKey getKey() {
                return new JceGenericKey(this.val$contentMacAlgorithm, this.val$secretKey);
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public byte[] getMac() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public OutputStream getOutputStream() {
            }
        });
    }
}

