package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extension;

public class CertEtcToken extends ASN1Object implements ASN1Choice {
    public static final int TAG_ASSERTION;
    public static final int TAG_CAPABILITIES;
    public static final int TAG_CERTIFICATE;
    public static final int TAG_CRL;
    public static final int TAG_ESSCERTID;
    public static final int TAG_OCSPCERTID;
    public static final int TAG_OCSPCERTSTATUS;
    public static final int TAG_OCSPRESPONSE;
    public static final int TAG_PKISTATUS;
    private static final boolean[] explicit;
    private Extension extension;
    private int tagNo;
    private ASN1Encodable value;

    static {
    }

    public CertEtcToken(int v, ASN1Encodable aSN1Encodable0) {
    }

    private CertEtcToken(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public CertEtcToken(Extension extension0) {
    }

    public static CertEtcToken[] arrayFromSequence(ASN1Sequence aSN1Sequence0) {
    }

    public Extension getExtension() {
        return this.extension;
    }

    public static CertEtcToken getInstance(Object object0) {
    }

    public int getTagNo() {
        return this.tagNo;
    }

    public ASN1Encodable getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

