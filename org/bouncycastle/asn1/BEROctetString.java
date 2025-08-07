package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

public class BEROctetString extends ASN1OctetString {
    private static final int MAX_LENGTH;
    private ASN1OctetString[] octs;

    public BEROctetString(byte[] arr_b) {
    }

    public BEROctetString(ASN1OctetString[] arr_aSN1OctetString) {
    }

    static ASN1OctetString[] access$000(BEROctetString bEROctetString0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1OctetString
    public void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }

    static BEROctetString fromSequence(ASN1Sequence aSN1Sequence0) {
    }

    private Vector generateOcts() {
    }

    public Enumeration getObjects() {

        class org.bouncycastle.asn1.BEROctetString.1 implements Enumeration {
            int counter;

            org.bouncycastle.asn1.BEROctetString.1(BEROctetString bEROctetString0) {
            }

            @Override
            public boolean hasMoreElements() {
            }

            @Override
            public Object nextElement() {
            }
        }

    }

    @Override  // org.bouncycastle.asn1.ASN1OctetString
    public byte[] getOctets() {
        return this.string;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
        return true;
    }

    private static byte[] toBytes(ASN1OctetString[] arr_aSN1OctetString) {
    }
}

