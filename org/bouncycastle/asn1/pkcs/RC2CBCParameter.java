package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;

public class RC2CBCParameter extends ASN1Object {
    ASN1OctetString iv;
    ASN1Integer version;

    public RC2CBCParameter(int v, byte[] arr_b) {
        this.version = new ASN1Integer(((long)v));
        this.iv = new DEROctetString(arr_b);
    }

    private RC2CBCParameter(ASN1Sequence aSN1Sequence0) {
    }

    public RC2CBCParameter(byte[] arr_b) {
        this.version = null;
        this.iv = new DEROctetString(arr_b);
    }

    public byte[] getIV() {
    }

    public static RC2CBCParameter getInstance(Object object0) {
    }

    public BigInteger getRC2ParameterVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

