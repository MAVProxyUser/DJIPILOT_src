package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.x500.DirectoryString;

public class SignerLocation extends ASN1Object {
    private DERUTF8String countryName;
    private DERUTF8String localityName;
    private ASN1Sequence postalAddress;

    private SignerLocation(ASN1Sequence aSN1Sequence0) {
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        while(enumeration0.hasMoreElements()) {
            ASN1TaggedObject aSN1TaggedObject0 = (ASN1TaggedObject)enumeration0.nextElement();
            int v = aSN1TaggedObject0.getTagNo();
            switch(v) {
                case 0: {
                    this.countryName = new DERUTF8String(DirectoryString.getInstance(aSN1TaggedObject0, true).getString());
                    continue;
                }
                case 1: {
                    goto label_12;
                }
            }
            if(v == 2) {
                this.postalAddress = aSN1TaggedObject0.isExplicit() ? ASN1Sequence.getInstance(aSN1TaggedObject0, true) : ASN1Sequence.getInstance(aSN1TaggedObject0, false);
                if(this.postalAddress == null || this.postalAddress.size() <= 6) {
                    continue;
                }
                throw new IllegalArgumentException("postal address must contain less than 6 strings");
            }
            throw new IllegalArgumentException("illegal tag");
        label_12:
            this.localityName = new DERUTF8String(DirectoryString.getInstance(aSN1TaggedObject0, true).getString());
        }
    }

    public SignerLocation(DERUTF8String dERUTF8String0, DERUTF8String dERUTF8String1, ASN1Sequence aSN1Sequence0) {
    }

    public DERUTF8String getCountryName() {
    }

    public static SignerLocation getInstance(Object object0) {
    }

    public DERUTF8String getLocalityName() {
    }

    public ASN1Sequence getPostalAddress() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

