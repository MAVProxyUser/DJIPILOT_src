package org.bouncycastle.asn1.dvcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class DVCSRequestInformation extends ASN1Object {
    private static final int DEFAULT_VERSION;
    private static final int TAG_DATA_LOCATIONS;
    private static final int TAG_DVCS;
    private static final int TAG_EXTENSIONS;
    private static final int TAG_REQUESTER;
    private static final int TAG_REQUEST_POLICY;
    private GeneralNames dataLocations;
    private GeneralNames dvcs;
    private Extensions extensions;
    private BigInteger nonce;
    private PolicyInformation requestPolicy;
    private DVCSTime requestTime;
    private GeneralNames requester;
    private ServiceType service;
    private int version;

    private DVCSRequestInformation(ASN1Sequence aSN1Sequence0) {
    }

    public GeneralNames getDVCS() {
    }

    public GeneralNames getDataLocations() {
    }

    public Extensions getExtensions() {
    }

    public static DVCSRequestInformation getInstance(Object object0) {
    }

    public static DVCSRequestInformation getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return DVCSRequestInformation.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public BigInteger getNonce() {
        return this.nonce;
    }

    public PolicyInformation getRequestPolicy() {
    }

    public DVCSTime getRequestTime() {
    }

    public GeneralNames getRequester() {
    }

    public ServiceType getService() {
        return this.service;
    }

    public int getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

