package org.bouncycastle.cms;

import java.io.IOException;
import java.util.List;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.asn1.cms.KeyAgreeRecipientIdentifier;
import org.bouncycastle.asn1.cms.KeyAgreeRecipientInfo;
import org.bouncycastle.asn1.cms.OriginatorIdentifierOrKey;
import org.bouncycastle.asn1.cms.OriginatorPublicKey;
import org.bouncycastle.asn1.cms.RecipientEncryptedKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class KeyAgreeRecipientInformation extends RecipientInformation {
    private ASN1OctetString encryptedKey;
    private KeyAgreeRecipientInfo info;

    KeyAgreeRecipientInformation(KeyAgreeRecipientInfo keyAgreeRecipientInfo0, RecipientId recipientId0, ASN1OctetString aSN1OctetString0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
    }

    private SubjectPublicKeyInfo getPublicKeyInfoFromOriginatorId(OriginatorId originatorId0) throws CMSException {
        throw new CMSException("No support for \'originator\' as IssuerAndSerialNumber or SubjectKeyIdentifier");
    }

    private SubjectPublicKeyInfo getPublicKeyInfoFromOriginatorPublicKey(AlgorithmIdentifier algorithmIdentifier0, OriginatorPublicKey originatorPublicKey0) {
    }

    @Override  // org.bouncycastle.cms.RecipientInformation
    protected RecipientOperator getRecipientOperator(Recipient recipient0) throws CMSException, IOException {
    }

    private SubjectPublicKeyInfo getSenderPublicKeyInfo(AlgorithmIdentifier algorithmIdentifier0, OriginatorIdentifierOrKey originatorIdentifierOrKey0) throws CMSException, IOException {
        OriginatorPublicKey originatorPublicKey0 = originatorIdentifierOrKey0.getOriginatorKey();
        if(originatorPublicKey0 != null) {
            return this.getPublicKeyInfoFromOriginatorPublicKey(algorithmIdentifier0, originatorPublicKey0);
        }
        IssuerAndSerialNumber issuerAndSerialNumber0 = originatorIdentifierOrKey0.getIssuerAndSerialNumber();
        return issuerAndSerialNumber0 == null ? this.getPublicKeyInfoFromOriginatorId(new OriginatorId(originatorIdentifierOrKey0.getSubjectKeyIdentifier().getKeyIdentifier())) : this.getPublicKeyInfoFromOriginatorId(new OriginatorId(issuerAndSerialNumber0.getName(), issuerAndSerialNumber0.getSerialNumber().getValue()));
    }

    static void readRecipientInfo(List list0, KeyAgreeRecipientInfo keyAgreeRecipientInfo0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
        ASN1Sequence aSN1Sequence0 = keyAgreeRecipientInfo0.getRecipientEncryptedKeys();
        for(int v = 0; v < aSN1Sequence0.size(); ++v) {
            RecipientEncryptedKey recipientEncryptedKey0 = RecipientEncryptedKey.getInstance(aSN1Sequence0.getObjectAt(v));
            KeyAgreeRecipientIdentifier keyAgreeRecipientIdentifier0 = recipientEncryptedKey0.getIdentifier();
            IssuerAndSerialNumber issuerAndSerialNumber0 = keyAgreeRecipientIdentifier0.getIssuerAndSerialNumber();
            list0.add(new KeyAgreeRecipientInformation(keyAgreeRecipientInfo0, (issuerAndSerialNumber0 == null ? new KeyAgreeRecipientId(keyAgreeRecipientIdentifier0.getRKeyID().getSubjectKeyIdentifier().getOctets()) : new KeyAgreeRecipientId(issuerAndSerialNumber0.getName(), issuerAndSerialNumber0.getSerialNumber().getValue())), recipientEncryptedKey0.getEncryptedKey(), algorithmIdentifier0, cMSSecureReadable0, authAttributesProvider0));
        }
    }
}

