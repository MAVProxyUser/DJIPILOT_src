package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class X9ECPoint extends ASN1Object {
    private ECCurve c;
    private final ASN1OctetString encoding;
    private ECPoint p;

    public X9ECPoint(ECCurve eCCurve0, ASN1OctetString aSN1OctetString0) {
    }

    public X9ECPoint(ECCurve eCCurve0, byte[] arr_b) {
    }

    public X9ECPoint(ECPoint eCPoint0) {
    }

    public X9ECPoint(ECPoint eCPoint0, boolean z) {
    }

    public ECPoint getPoint() {
    }

    public byte[] getPointEncoding() {
    }

    public boolean isPointCompressed() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

