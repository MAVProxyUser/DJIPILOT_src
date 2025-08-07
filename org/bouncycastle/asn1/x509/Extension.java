package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class Extension extends ASN1Object {
    public static final ASN1ObjectIdentifier auditIdentity;
    public static final ASN1ObjectIdentifier authorityInfoAccess;
    public static final ASN1ObjectIdentifier authorityKeyIdentifier;
    public static final ASN1ObjectIdentifier basicConstraints;
    public static final ASN1ObjectIdentifier biometricInfo;
    public static final ASN1ObjectIdentifier cRLDistributionPoints;
    public static final ASN1ObjectIdentifier cRLNumber;
    public static final ASN1ObjectIdentifier certificateIssuer;
    public static final ASN1ObjectIdentifier certificatePolicies;
    private boolean critical;
    public static final ASN1ObjectIdentifier deltaCRLIndicator;
    public static final ASN1ObjectIdentifier expiredCertsOnCRL;
    public static final ASN1ObjectIdentifier extendedKeyUsage;
    private ASN1ObjectIdentifier extnId;
    public static final ASN1ObjectIdentifier freshestCRL;
    public static final ASN1ObjectIdentifier inhibitAnyPolicy;
    public static final ASN1ObjectIdentifier instructionCode;
    public static final ASN1ObjectIdentifier invalidityDate;
    public static final ASN1ObjectIdentifier issuerAlternativeName;
    public static final ASN1ObjectIdentifier issuingDistributionPoint;
    public static final ASN1ObjectIdentifier keyUsage;
    public static final ASN1ObjectIdentifier logoType;
    public static final ASN1ObjectIdentifier nameConstraints;
    public static final ASN1ObjectIdentifier noRevAvail;
    public static final ASN1ObjectIdentifier policyConstraints;
    public static final ASN1ObjectIdentifier policyMappings;
    public static final ASN1ObjectIdentifier privateKeyUsagePeriod;
    public static final ASN1ObjectIdentifier qCStatements;
    public static final ASN1ObjectIdentifier reasonCode;
    public static final ASN1ObjectIdentifier subjectAlternativeName;
    public static final ASN1ObjectIdentifier subjectDirectoryAttributes;
    public static final ASN1ObjectIdentifier subjectInfoAccess;
    public static final ASN1ObjectIdentifier subjectKeyIdentifier;
    public static final ASN1ObjectIdentifier targetInformation;
    private ASN1OctetString value;

    static {
    }

    public Extension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Boolean aSN1Boolean0, ASN1OctetString aSN1OctetString0) {
    }

    public Extension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1OctetString aSN1OctetString0) {
    }

    public Extension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) {
    }

    private Extension(ASN1Sequence aSN1Sequence0) {
        ASN1Encodable aSN1Encodable0;
        switch(aSN1Sequence0.size()) {
            case 2: {
                this.extnId = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
                this.critical = false;
                aSN1Encodable0 = aSN1Sequence0.getObjectAt(1);
                this.value = ASN1OctetString.getInstance(aSN1Encodable0);
                return;
            }
            case 3: {
                this.extnId = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
                this.critical = ASN1Boolean.getInstance(aSN1Sequence0.getObjectAt(1)).isTrue();
                aSN1Encodable0 = aSN1Sequence0.getObjectAt(2);
                this.value = ASN1OctetString.getInstance(aSN1Encodable0);
                return;
            }
            default: {
                throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
            }
        }
    }

    private static ASN1Primitive convertValueToObject(Extension extension0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public boolean equals(Object object0) {
    }

    public ASN1ObjectIdentifier getExtnId() {
    }

    public ASN1OctetString getExtnValue() {
    }

    public static Extension getInstance(Object object0) {
    }

    public ASN1Encodable getParsedValue() {
        return Extension.convertValueToObject(this);
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
    }

    public boolean isCritical() {
        return this.critical;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.extnId);
        if(this.critical) {
            aSN1EncodableVector0.add(ASN1Boolean.getInstance(true));
        }
        aSN1EncodableVector0.add(this.value);
        return new DERSequence(aSN1EncodableVector0);
    }
}

