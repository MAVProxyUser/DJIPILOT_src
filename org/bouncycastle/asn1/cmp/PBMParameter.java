package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PBMParameter extends ASN1Object {
    private ASN1Integer iterationCount;
    private AlgorithmIdentifier mac;
    private AlgorithmIdentifier owf;
    private ASN1OctetString salt;

    public PBMParameter(ASN1OctetString aSN1OctetString0, AlgorithmIdentifier algorithmIdentifier0, ASN1Integer aSN1Integer0, AlgorithmIdentifier algorithmIdentifier1) {
    }

    private PBMParameter(ASN1Sequence aSN1Sequence0) {
    }

    public PBMParameter(byte[] arr_b, AlgorithmIdentifier algorithmIdentifier0, int v, AlgorithmIdentifier algorithmIdentifier1) {
    }

    public static PBMParameter getInstance(Object object0) {
    }

    public ASN1Integer getIterationCount() {
    }

    public AlgorithmIdentifier getMac() {
    }

    public AlgorithmIdentifier getOwf() {
    }

    public ASN1OctetString getSalt() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

