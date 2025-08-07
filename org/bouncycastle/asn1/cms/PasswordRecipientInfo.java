package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PasswordRecipientInfo extends ASN1Object {
    private ASN1OctetString encryptedKey;
    private AlgorithmIdentifier keyDerivationAlgorithm;
    private AlgorithmIdentifier keyEncryptionAlgorithm;
    private ASN1Integer version;

    public PasswordRecipientInfo(ASN1Sequence aSN1Sequence0) {
    }

    public PasswordRecipientInfo(AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0) {
    }

    public PasswordRecipientInfo(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, ASN1OctetString aSN1OctetString0) {
    }

    public ASN1OctetString getEncryptedKey() {
    }

    public static PasswordRecipientInfo getInstance(Object object0) {
    }

    public static PasswordRecipientInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public AlgorithmIdentifier getKeyDerivationAlgorithm() {
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm() {
    }

    public ASN1Integer getVersion() {
        return this.version;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

