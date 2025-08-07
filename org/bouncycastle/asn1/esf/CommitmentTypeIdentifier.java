package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface CommitmentTypeIdentifier {
    public static final ASN1ObjectIdentifier proofOfApproval;
    public static final ASN1ObjectIdentifier proofOfCreation;
    public static final ASN1ObjectIdentifier proofOfDelivery;
    public static final ASN1ObjectIdentifier proofOfOrigin;
    public static final ASN1ObjectIdentifier proofOfReceipt;
    public static final ASN1ObjectIdentifier proofOfSender;

    static {
    }
}

