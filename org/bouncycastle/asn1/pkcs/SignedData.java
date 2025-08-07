package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;

public class SignedData extends ASN1Object implements PKCSObjectIdentifiers {
    private ASN1Set certificates;
    private ContentInfo contentInfo;
    private ASN1Set crls;
    private ASN1Set digestAlgorithms;
    private ASN1Set signerInfos;
    private ASN1Integer version;

    public SignedData(ASN1Integer aSN1Integer0, ASN1Set aSN1Set0, ContentInfo contentInfo0, ASN1Set aSN1Set1, ASN1Set aSN1Set2, ASN1Set aSN1Set3) {
    }

    public SignedData(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Set getCRLs() {
    }

    public ASN1Set getCertificates() {
    }

    public ContentInfo getContentInfo() {
    }

    public ASN1Set getDigestAlgorithms() {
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

