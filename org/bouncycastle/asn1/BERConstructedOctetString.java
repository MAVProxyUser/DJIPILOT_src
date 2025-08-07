package org.bouncycastle.asn1;

import java.util.Enumeration;
import java.util.Vector;

public class BERConstructedOctetString extends BEROctetString {
    private static final int MAX_LENGTH;
    private Vector octs;

    public BERConstructedOctetString(Vector vector0) {
    }

    public BERConstructedOctetString(ASN1Encodable aSN1Encodable0) {
    }

    public BERConstructedOctetString(ASN1Primitive aSN1Primitive0) {
        super(BERConstructedOctetString.toByteArray(aSN1Primitive0));
    }

    public BERConstructedOctetString(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.BEROctetString
    public static BEROctetString fromSequence(ASN1Sequence aSN1Sequence0) {
    }

    private Vector generateOcts() {
    }

    @Override  // org.bouncycastle.asn1.BEROctetString
    public Enumeration getObjects() {
    }

    @Override  // org.bouncycastle.asn1.BEROctetString
    public byte[] getOctets() {
    }

    private static byte[] toByteArray(ASN1Primitive aSN1Primitive0) {
    }

    private static byte[] toBytes(Vector vector0) {
    }
}

