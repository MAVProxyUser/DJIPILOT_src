package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class BasicOCSPResponse extends ASN1Object {
    private ASN1Sequence certs;
    private DERBitString signature;
    private AlgorithmIdentifier signatureAlgorithm;
    private ResponseData tbsResponseData;

    private BasicOCSPResponse(ASN1Sequence aSN1Sequence0) {
    }

    public BasicOCSPResponse(ResponseData responseData0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0, ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Sequence getCerts() {
    }

    public static BasicOCSPResponse getInstance(Object object0) {
    }

    public static BasicOCSPResponse getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public DERBitString getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public ResponseData getTbsResponseData() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

