package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KeyAgreeRecipientInfo extends ASN1Object {
    private AlgorithmIdentifier keyEncryptionAlgorithm;
    private OriginatorIdentifierOrKey originator;
    private ASN1Sequence recipientEncryptedKeys;
    private ASN1OctetString ukm;
    private ASN1Integer version;

    public KeyAgreeRecipientInfo(ASN1Sequence aSN1Sequence0) {
    }

    public KeyAgreeRecipientInfo(OriginatorIdentifierOrKey originatorIdentifierOrKey0, ASN1OctetString aSN1OctetString0, AlgorithmIdentifier algorithmIdentifier0, ASN1Sequence aSN1Sequence0) {
    }

    public static KeyAgreeRecipientInfo getInstance(Object object0) {
        if((object0 instanceof KeyAgreeRecipientInfo)) {
            return (KeyAgreeRecipientInfo)object0;
        }
        return object0 == null ? null : new KeyAgreeRecipientInfo(ASN1Sequence.getInstance(object0));
    }

    public static KeyAgreeRecipientInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm() {
        return this.keyEncryptionAlgorithm;
    }

    public OriginatorIdentifierOrKey getOriginator() {
    }

    public ASN1Sequence getRecipientEncryptedKeys() {
    }

    public ASN1OctetString getUserKeyingMaterial() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

