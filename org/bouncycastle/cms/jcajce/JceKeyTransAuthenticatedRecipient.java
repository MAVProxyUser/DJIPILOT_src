package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;

public class JceKeyTransAuthenticatedRecipient extends JceKeyTransRecipient {
    public JceKeyTransAuthenticatedRecipient(PrivateKey privateKey0) {
    }

    @Override  // org.bouncycastle.cms.KeyTransRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.jcajce.JceKeyTransAuthenticatedRecipient.1 implements MacCalculator {
            final AlgorithmIdentifier val$contentMacAlgorithm;
            final Mac val$dataMac;
            final Key val$secretKey;

            org.bouncycastle.cms.jcajce.JceKeyTransAuthenticatedRecipient.1(JceKeyTransAuthenticatedRecipient jceKeyTransAuthenticatedRecipient0, AlgorithmIdentifier algorithmIdentifier0, Key key0, Mac mac0) {
            }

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
        }

    }
}

