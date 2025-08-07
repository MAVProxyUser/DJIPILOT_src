package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class DVCSCertInfo extends ASN1Object {
    private static final int DEFAULT_VERSION;
    private static final int TAG_CERTS;
    private static final int TAG_DV_STATUS;
    private static final int TAG_POLICY;
    private static final int TAG_REQ_SIGNATURE;
    private ASN1Sequence certs;
    private DVCSRequestInformation dvReqInfo;
    private PKIStatusInfo dvStatus;
    private Extensions extensions;
    private DigestInfo messageImprint;
    private PolicyInformation policy;
    private ASN1Set reqSignature;
    private DVCSTime responseTime;
    private ASN1Integer serialNumber;
    private int version;

    private DVCSCertInfo(ASN1Sequence aSN1Sequence0) {
    }

    public DVCSCertInfo(DVCSRequestInformation dVCSRequestInformation0, DigestInfo digestInfo0, ASN1Integer aSN1Integer0, DVCSTime dVCSTime0) {
        this.version = 1;
        this.dvReqInfo = dVCSRequestInformation0;
        this.messageImprint = digestInfo0;
        this.serialNumber = aSN1Integer0;
        this.responseTime = dVCSTime0;
    }

    public TargetEtcChain[] getCerts() {
        return this.certs == null ? null : TargetEtcChain.arrayFromSequence(this.certs);
    }

    public DVCSRequestInformation getDvReqInfo() {
        return this.dvReqInfo;
    }

    public PKIStatusInfo getDvStatus() {
    }

    public Extensions getExtensions() {
    }

    public static DVCSCertInfo getInstance(Object object0) {
    }

    public static DVCSCertInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return DVCSCertInfo.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public DigestInfo getMessageImprint() {
    }

    public PolicyInformation getPolicy() {
        return this.policy;
    }

    public ASN1Set getReqSignature() {
    }

    public DVCSTime getResponseTime() {
    }

    public ASN1Integer getSerialNumber() {
        return this.serialNumber;
    }

    public int getVersion() {
    }

    private void setDvReqInfo(DVCSRequestInformation dVCSRequestInformation0) {
    }

    private void setMessageImprint(DigestInfo digestInfo0) {
    }

    private void setVersion(int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

