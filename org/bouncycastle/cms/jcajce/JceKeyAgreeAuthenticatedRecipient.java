package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientOperator;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;

public class JceKeyAgreeAuthenticatedRecipient extends JceKeyAgreeRecipient {
    public JceKeyAgreeAuthenticatedRecipient(PrivateKey privateKey0) {
    }

    @Override  // org.bouncycastle.cms.KeyAgreeRecipient
    public RecipientOperator getRecipientOperator(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, SubjectPublicKeyInfo subjectPublicKeyInfo0, ASN1OctetString aSN1OctetString0, byte[] arr_b) throws CMSException {

        class org.bouncycastle.cms.jcajce.JceKeyAgreeAuthenticatedRecipient.1 implements MacCalculator {
            final AlgorithmIdentifier val$contentMacAlgorithm;
            final Mac val$dataMac;
            final Key val$secretKey;

            org.bouncycastle.cms.jcajce.JceKeyAgreeAuthenticatedRecipient.1(AlgorithmIdentifier algorithmIdentifier0, Key key0, Mac mac0) {
                JceKeyAgreeAuthenticatedRecipient.this = jceKeyAgreeAuthenticatedRecipient0;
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

