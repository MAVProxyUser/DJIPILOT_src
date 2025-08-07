package org.bouncycastle.jce;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class X509KeyUsage extends ASN1Object {
    public static final int cRLSign;
    public static final int dataEncipherment;
    public static final int decipherOnly;
    public static final int digitalSignature;
    public static final int encipherOnly;
    public static final int keyAgreement;
    public static final int keyCertSign;
    public static final int keyEncipherment;
    public static final int nonRepudiation;
    private int usage;

    public X509KeyUsage(int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

