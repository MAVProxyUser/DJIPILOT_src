package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KEKRecipientInfo extends ASN1Object {
    private ASN1OctetString encryptedKey;
    private KEKIdentifier kekid;
    private AlgorithmIdentifier keyEncryptionAlgorithm;
    private ASN1Integer version;

    public KEKRecipientInfo(ASN1Sequence aSN1Sequence0) {
    }

    public KEKRecipientInfo(KEKIdentifier kEKIdentifier0, AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0) {
    }

    public ASN1OctetString getEncryptedKey() {
    }

    public static KEKRecipientInfo getInstance(Object object0) {
    }

    public static KEKRecipientInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return KEKRecipientInfo.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public KEKIdentifier getKekid() {
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm() {
        return this.keyEncryptionAlgorithm;
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

