package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;

public class PKIArchiveOptions extends ASN1Object implements ASN1Choice {
    public static final int archiveRemGenPrivKey;
    public static final int encryptedPrivKey;
    public static final int keyGenParameters;
    private ASN1Encodable value;

    public PKIArchiveOptions(ASN1OctetString aSN1OctetString0) {
    }

    private PKIArchiveOptions(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public PKIArchiveOptions(EncryptedKey encryptedKey0) {
    }

    public PKIArchiveOptions(boolean z) {
        this.value = ASN1Boolean.getInstance(z);
    }

    public static PKIArchiveOptions getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof PKIArchiveOptions)) {
            if((object0 instanceof ASN1TaggedObject)) {
                return new PKIArchiveOptions(((ASN1TaggedObject)object0));
            }
            throw new IllegalArgumentException("unknown object: " + object0);
        }
        return (PKIArchiveOptions)object0;
    }

    public int getType() {
        ASN1Encodable aSN1Encodable0 = this.value;
        if((aSN1Encodable0 instanceof EncryptedKey)) {
            return 0;
        }
        return (aSN1Encodable0 instanceof ASN1OctetString) ? 1 : 2;
    }

    public ASN1Encodable getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1Encodable aSN1Encodable0 = this.value;
        if((aSN1Encodable0 instanceof EncryptedKey)) {
            return new DERTaggedObject(true, 0, aSN1Encodable0);
        }
        return (aSN1Encodable0 instanceof ASN1OctetString) ? new DERTaggedObject(false, 1, aSN1Encodable0) : new DERTaggedObject(false, 2, aSN1Encodable0);
    }
}

