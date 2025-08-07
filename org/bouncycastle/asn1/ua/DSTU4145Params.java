package org.bouncycastle.asn1.ua;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;

public class DSTU4145Params extends ASN1Object {
    private static final byte[] DEFAULT_DKE;
    private byte[] dke;
    private DSTU4145ECBinary ecbinary;
    private ASN1ObjectIdentifier namedCurve;

    static {
    }

    public DSTU4145Params(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public DSTU4145Params(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b) {
    }

    public DSTU4145Params(DSTU4145ECBinary dSTU4145ECBinary0) {
        this.dke = DSTU4145Params.DEFAULT_DKE;
        this.ecbinary = dSTU4145ECBinary0;
    }

    public byte[] getDKE() {
    }

    public static byte[] getDefaultDKE() {
        return DSTU4145Params.DEFAULT_DKE;
    }

    public DSTU4145ECBinary getECBinary() {
    }

    public static DSTU4145Params getInstance(Object object0) {
    }

    public ASN1ObjectIdentifier getNamedCurve() {
    }

    public boolean isNamedCurve() {
        return this.namedCurve != null;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

