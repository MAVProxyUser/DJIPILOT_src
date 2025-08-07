package org.bouncycastle.cms;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cms.OriginatorPublicKey;
import org.bouncycastle.asn1.cms.RecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.GenericKey;

public abstract class KeyAgreeRecipientInfoGenerator implements RecipientInfoGenerator {
    private ASN1ObjectIdentifier keyAgreementOID;
    private ASN1ObjectIdentifier keyEncryptionOID;
    private SubjectPublicKeyInfo originatorKeyInfo;

    protected KeyAgreeRecipientInfoGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SubjectPublicKeyInfo subjectPublicKeyInfo0, ASN1ObjectIdentifier aSN1ObjectIdentifier1) {
    }

    protected OriginatorPublicKey createOriginatorPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    @Override  // org.bouncycastle.cms.RecipientInfoGenerator
    public RecipientInfo generate(GenericKey genericKey0) throws CMSException {
    }

    protected abstract ASN1Sequence generateRecipientEncryptedKeys(AlgorithmIdentifier arg1, AlgorithmIdentifier arg2, GenericKey arg3) throws CMSException;

    protected abstract byte[] getUserKeyingMaterial(AlgorithmIdentifier arg1) throws CMSException;
}

