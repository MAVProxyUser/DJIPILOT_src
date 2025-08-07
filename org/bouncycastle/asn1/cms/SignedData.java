package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;

public class SignedData extends ASN1Object {
    private static final ASN1Integer VERSION_1;
    private static final ASN1Integer VERSION_3;
    private static final ASN1Integer VERSION_4;
    private static final ASN1Integer VERSION_5;
    private ASN1Set certificates;
    private boolean certsBer;
    private ContentInfo contentInfo;
    private ASN1Set crls;
    private boolean crlsBer;
    private ASN1Set digestAlgorithms;
    private ASN1Set signerInfos;
    private ASN1Integer version;

    static {
    }

    private SignedData(ASN1Sequence aSN1Sequence0) {
    }

    public SignedData(ASN1Set aSN1Set0, ContentInfo contentInfo0, ASN1Set aSN1Set1, ASN1Set aSN1Set2, ASN1Set aSN1Set3) {
    }

    private ASN1Integer calculateVersion(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Set aSN1Set0, ASN1Set aSN1Set1, ASN1Set aSN1Set2) {
    }

    private boolean checkForVersion3(ASN1Set aSN1Set0) {
    }

    public ASN1Set getCRLs() {
        return this.crls;
    }

    public ASN1Set getCertificates() {
    }

    public ASN1Set getDigestAlgorithms() {
    }

    public ContentInfo getEncapContentInfo() {
    }

    public static SignedData getInstance(Object object0) {
    }

    public ASN1Set getSignerInfos() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

