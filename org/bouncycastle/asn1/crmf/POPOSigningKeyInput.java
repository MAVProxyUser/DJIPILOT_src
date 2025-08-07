package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class POPOSigningKeyInput extends ASN1Object {
    private SubjectPublicKeyInfo publicKey;
    private PKMACValue publicKeyMAC;
    private GeneralName sender;

    private POPOSigningKeyInput(ASN1Sequence aSN1Sequence0) {
        ASN1Encodable aSN1Encodable0 = aSN1Sequence0.getObjectAt(0);
        if((aSN1Encodable0 instanceof ASN1TaggedObject)) {
            if(((ASN1TaggedObject)aSN1Encodable0).getTagNo() == 0) {
                this.sender = GeneralName.getInstance(((ASN1TaggedObject)aSN1Encodable0).getObject());
                goto label_7;
            }
            throw new IllegalArgumentException("Unknown authInfo tag: " + ((ASN1TaggedObject)aSN1Encodable0).getTagNo());
        }
        else {
            this.publicKeyMAC = PKMACValue.getInstance(aSN1Encodable0);
        }
    label_7:
        this.publicKey = SubjectPublicKeyInfo.getInstance(aSN1Sequence0.getObjectAt(1));
    }

    public POPOSigningKeyInput(PKMACValue pKMACValue0, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public POPOSigningKeyInput(GeneralName generalName0, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public static POPOSigningKeyInput getInstance(Object object0) {
        if((object0 instanceof POPOSigningKeyInput)) {
            return (POPOSigningKeyInput)object0;
        }
        return object0 == null ? null : new POPOSigningKeyInput(ASN1Sequence.getInstance(object0));
    }

    public SubjectPublicKeyInfo getPublicKey() {
    }

    public PKMACValue getPublicKeyMAC() {
    }

    public GeneralName getSender() {
        return this.sender;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

