package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class DVCSCertInfoBuilder {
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

    public DVCSCertInfoBuilder(DVCSRequestInformation dVCSRequestInformation0, DigestInfo digestInfo0, ASN1Integer aSN1Integer0, DVCSTime dVCSTime0) {
    }

    public DVCSCertInfo build() {
    }

    public void setCerts(TargetEtcChain[] arr_targetEtcChain) {
    }

    public void setDvReqInfo(DVCSRequestInformation dVCSRequestInformation0) {
    }

    public void setDvStatus(PKIStatusInfo pKIStatusInfo0) {
        this.dvStatus = pKIStatusInfo0;
    }

    public void setExtensions(Extensions extensions0) {
    }

    public void setMessageImprint(DigestInfo digestInfo0) {
        this.messageImprint = digestInfo0;
    }

    public void setPolicy(PolicyInformation policyInformation0) {
    }

    public void setReqSignature(ASN1Set aSN1Set0) {
        this.reqSignature = aSN1Set0;
    }

    public void setResponseTime(DVCSTime dVCSTime0) {
    }

    public void setSerialNumber(ASN1Integer aSN1Integer0) {
        this.serialNumber = aSN1Integer0;
    }

    public void setVersion(int v) {
    }
}

