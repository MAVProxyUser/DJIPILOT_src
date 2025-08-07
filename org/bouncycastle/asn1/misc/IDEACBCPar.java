package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;

public class IDEACBCPar extends ASN1Object {
    ASN1OctetString iv;

    public IDEACBCPar(ASN1Sequence aSN1Sequence0) {
    }

    public IDEACBCPar(byte[] arr_b) {
        this.iv = new DEROctetString(arr_b);
    }

    public byte[] getIV() {
    }

    public static IDEACBCPar getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

