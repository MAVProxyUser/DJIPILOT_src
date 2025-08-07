package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class ESSCertIDv2 extends ASN1Object {
    private static final AlgorithmIdentifier DEFAULT_ALG_ID;
    private byte[] certHash;
    private AlgorithmIdentifier hashAlgorithm;
    private IssuerSerial issuerSerial;

    static {
    }

    private ESSCertIDv2(ASN1Sequence aSN1Sequence0) {
    }

    public ESSCertIDv2(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        this(algorithmIdentifier0, arr_b, null);
    }

    public ESSCertIDv2(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, IssuerSerial issuerSerial0) {
    }

    public ESSCertIDv2(byte[] arr_b) {
    }

    public ESSCertIDv2(byte[] arr_b, IssuerSerial issuerSerial0) {
        this(null, arr_b, issuerSerial0);
    }

    public byte[] getCertHash() {
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public static ESSCertIDv2 getInstance(Object object0) {
    }

    public IssuerSerial getIssuerSerial() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

