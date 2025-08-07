package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.DERBitString;

public class NetscapeCertType extends DERBitString {
    public static final int objectSigning;
    public static final int objectSigningCA;
    public static final int reserved;
    public static final int smime;
    public static final int smimeCA;
    public static final int sslCA;
    public static final int sslClient;
    public static final int sslServer;

    public NetscapeCertType(int v) {
    }

    public NetscapeCertType(DERBitString dERBitString0) {
        super(dERBitString0.getBytes(), dERBitString0.getPadBits());
    }

    @Override  // org.bouncycastle.asn1.ASN1BitString
    public String toString() {
    }
}

