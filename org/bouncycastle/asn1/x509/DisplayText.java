package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DisplayText extends ASN1Object implements ASN1Choice {
    public static final int CONTENT_TYPE_BMPSTRING;
    public static final int CONTENT_TYPE_IA5STRING;
    public static final int CONTENT_TYPE_UTF8STRING;
    public static final int CONTENT_TYPE_VISIBLESTRING;
    public static final int DISPLAY_TEXT_MAXIMUM_SIZE;
    int contentType;
    ASN1String contents;

    public DisplayText(int v, String s) {
    }

    public DisplayText(String s) {
    }

    private DisplayText(ASN1String aSN1String0) {
    }

    public static DisplayText getInstance(Object object0) {
    }

    public static DisplayText getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public String getString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

