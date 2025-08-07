package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;

public class CertStatus extends ASN1Object {
    private ASN1OctetString certHash;
    private ASN1Integer certReqId;
    private PKIStatusInfo statusInfo;

    private CertStatus(ASN1Sequence aSN1Sequence0) {
    }

    public CertStatus(byte[] arr_b, BigInteger bigInteger0) {
        this.certHash = new DEROctetString(arr_b);
        this.certReqId = new ASN1Integer(bigInteger0);
    }

    public CertStatus(byte[] arr_b, BigInteger bigInteger0, PKIStatusInfo pKIStatusInfo0) {
        this.certHash = new DEROctetString(arr_b);
        this.certReqId = new ASN1Integer(bigInteger0);
        this.statusInfo = pKIStatusInfo0;
    }

    public ASN1OctetString getCertHash() {
    }

    public ASN1Integer getCertReqId() {
    }

    public static CertStatus getInstance(Object object0) {
    }

    public PKIStatusInfo getStatusInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

