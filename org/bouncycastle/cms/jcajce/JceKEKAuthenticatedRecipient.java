package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.jcajce.JceGenericKey;

public class JceKEKAuthenticatedRecipient extends JceKEKRecipient {
    public JceKEKAuthenticatedRecipient(SecretKey secretKey0) {
    }

    @Override  // org.bouncycastle.cms.KEKRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.jcajce.JceKEKAuthenticatedRecipient.1 implements MacCalculator {
            final AlgorithmIdentifier val$contentMacAlgorithm;
            final Mac val$dataMac;
            final Key val$secretKey;

            org.bouncycastle.cms.jcajce.JceKEKAuthenticatedRecipient.1(AlgorithmIdentifier algorithmIdentifier0, Key key0, Mac mac0) {
                JceKEKAuthenticatedRecipient.this = jceKEKAuthenticatedRecipient0;
                this.val$contentMacAlgorithm = algorithmIdentifier0;
                this.val$secretKey = key0;
                this.val$dataMac = mac0;
                super();
            }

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
        }

    }
}

