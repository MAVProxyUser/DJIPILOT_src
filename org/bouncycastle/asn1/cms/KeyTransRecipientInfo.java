package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KeyTransRecipientInfo extends ASN1Object {
    private ASN1OctetString encryptedKey;
    private AlgorithmIdentifier keyEncryptionAlgorithm;
    private RecipientIdentifier rid;
    private ASN1Integer version;

    public KeyTransRecipientInfo(ASN1Sequence aSN1Sequence0) {
    }

    public KeyTransRecipientInfo(RecipientIdentifier recipientIdentifier0, AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0) {
    }

    public ASN1OctetString getEncryptedKey() {
        return this.encryptedKey;
    }

    public static KeyTransRecipientInfo getInstance(Object object0) {
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm() {
    }

    public RecipientIdentifier getRecipientIdentifier() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.version);
        aSN1EncodableVector0.add(this.rid);
        aSN1EncodableVector0.add(this.keyEncryptionAlgorithm);
        aSN1EncodableVector0.add(this.encryptedKey);
        return new DERSequence(aSN1EncodableVector0);
    }
}

