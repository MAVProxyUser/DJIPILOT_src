package org.bouncycastle.asn1.dvcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class DVCSRequestInformationBuilder {
    private static final int DEFAULT_VERSION;
    private static final int TAG_DATA_LOCATIONS;
    private static final int TAG_DVCS;
    private static final int TAG_EXTENSIONS;
    private static final int TAG_REQUESTER;
    private static final int TAG_REQUEST_POLICY;
    private GeneralNames dataLocations;
    private GeneralNames dvcs;
    private Extensions extensions;
    private DVCSRequestInformation initialInfo;
    private BigInteger nonce;
    private PolicyInformation requestPolicy;
    private DVCSTime requestTime;
    private GeneralNames requester;
    private final ServiceType service;
    private int version;

    public DVCSRequestInformationBuilder(DVCSRequestInformation dVCSRequestInformation0) {
    }

    public DVCSRequestInformationBuilder(ServiceType serviceType0) {
    }

    public DVCSRequestInformation build() {
    }

    public void setDVCS(GeneralName generalName0) {
    }

    public void setDVCS(GeneralNames generalNames0) {
    }

    public void setDataLocations(GeneralName generalName0) {
    }

    public void setDataLocations(GeneralNames generalNames0) {
    }

    public void setExtensions(Extensions extensions0) {
    }

    public void setNonce(BigInteger bigInteger0) {
    }

    public void setRequestPolicy(PolicyInformation policyInformation0) {
    }

    public void setRequestTime(DVCSTime dVCSTime0) {
    }

    public void setRequester(GeneralName generalName0) {
        this.setRequester(new GeneralNames(generalName0));
    }

    public void setRequester(GeneralNames generalNames0) {
    }

    public void setVersion(int v) {
    }
}

