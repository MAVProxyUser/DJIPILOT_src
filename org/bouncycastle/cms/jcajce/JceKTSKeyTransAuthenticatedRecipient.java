package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KeyTransRecipientId;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;

public class JceKTSKeyTransAuthenticatedRecipient extends JceKTSKeyTransRecipient {
    public JceKTSKeyTransAuthenticatedRecipient(PrivateKey privateKey0, KeyTransRecipientId keyTransRecipientId0) throws IOException {
    }

    @Override  // org.bouncycastle.cms.KeyTransRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {
        Key key0 = this.extractSecretKey(algorithmIdentifier0, algorithmIdentifier1, arr_b);
        return new RecipientOperator(new MacCalculator(algorithmIdentifier1, key0, this.contentHelper.createContentMac(key0, algorithmIdentifier1)) {
            final AlgorithmIdentifier val$contentMacAlgorithm;
            final Mac val$dataMac;
            final Key val$secretKey;

            @Override  // org.bouncycastle.operator.MacCalculator
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public GenericKey getKey() {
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

