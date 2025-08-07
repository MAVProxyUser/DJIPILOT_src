package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERBitString;

public class KeyUsage extends ASN1Object {
    private DERBitString bitString;
    public static final int cRLSign;
    public static final int dataEncipherment;
    public static final int decipherOnly;
    public static final int digitalSignature;
    public static final int encipherOnly;
    public static final int keyAgreement;
    public static final int keyCertSign;
    public static final int keyEncipherment;
    public static final int nonRepudiation;

    public KeyUsage(int v) {
        this.bitString = new DERBitString(v);
    }

    private KeyUsage(DERBitString dERBitString0) {
    }

    public static KeyUsage fromExtensions(Extensions extensions0) {
    }

    public byte[] getBytes() {
        return this.bitString.getBytes();
    }

    public static KeyUsage getInstance(Object object0) {
    }

    public int getPadBits() {
    }

    public boolean hasUsages(int v) {
        return (this.bitString.intValue() & v) == v;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

