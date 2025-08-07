package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface ESFAttributes {
    public static final ASN1ObjectIdentifier archiveTimestamp;
    public static final ASN1ObjectIdentifier archiveTimestampV2;
    public static final ASN1ObjectIdentifier certCRLTimestamp;
    public static final ASN1ObjectIdentifier certValues;
    public static final ASN1ObjectIdentifier certificateRefs;
    public static final ASN1ObjectIdentifier commitmentType;
    public static final ASN1ObjectIdentifier contentTimestamp;
    public static final ASN1ObjectIdentifier escTimeStamp;
    public static final ASN1ObjectIdentifier otherSigCert;
    public static final ASN1ObjectIdentifier revocationRefs;
    public static final ASN1ObjectIdentifier revocationValues;
    public static final ASN1ObjectIdentifier sigPolicyId;
    public static final ASN1ObjectIdentifier signerAttr;
    public static final ASN1ObjectIdentifier signerLocation;

    static {
    }
}

