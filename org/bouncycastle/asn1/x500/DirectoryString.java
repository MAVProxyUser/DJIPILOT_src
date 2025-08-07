package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERT61String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.DERUniversalString;

public class DirectoryString extends ASN1Object implements ASN1Choice, ASN1String {
    private ASN1String string;

    public DirectoryString(String s) {
        this.string = new DERUTF8String(s);
    }

    private DirectoryString(DERBMPString dERBMPString0) {
    }

    private DirectoryString(DERPrintableString dERPrintableString0) {
        this.string = dERPrintableString0;
    }

    private DirectoryString(DERT61String dERT61String0) {
    }

    private DirectoryString(DERUTF8String dERUTF8String0) {
    }

    private DirectoryString(DERUniversalString dERUniversalString0) {
    }

    public static DirectoryString getInstance(Object object0) {
    }

    public static DirectoryString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1String
    public String getString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
        return this.string.getString();
    }
}

