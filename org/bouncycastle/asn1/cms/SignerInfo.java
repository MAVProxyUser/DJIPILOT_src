package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class SignerInfo extends ASN1Object {
    private ASN1Set authenticatedAttributes;
    private AlgorithmIdentifier digAlgorithm;
    private AlgorithmIdentifier digEncryptionAlgorithm;
    private ASN1OctetString encryptedDigest;
    private SignerIdentifier sid;
    private ASN1Set unauthenticatedAttributes;
    private ASN1Integer version;

    public SignerInfo(ASN1Sequence aSN1Sequence0) {
    }

    public SignerInfo(SignerIdentifier signerIdentifier0, AlgorithmIdentifier algorithmIdentifier0, ASN1Set aSN1Set0, AlgorithmIdentifier algorithmIdentifier1, ASN1OctetString aSN1OctetString0, ASN1Set aSN1Set1) {
    }

    public SignerInfo(SignerIdentifier signerIdentifier0, AlgorithmIdentifier algorithmIdentifier0, Attributes attributes0, AlgorithmIdentifier algorithmIdentifier1, ASN1OctetString aSN1OctetString0, Attributes attributes1) {
    }

    public ASN1Set getAuthenticatedAttributes() {
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
    }

    public AlgorithmIdentifier getDigestEncryptionAlgorithm() {
        return this.digEncryptionAlgorithm;
    }

    public ASN1OctetString getEncryptedDigest() {
    }

    public static SignerInfo getInstance(Object object0) throws IllegalArgumentException {
        if((object0 instanceof SignerInfo)) {
            return (SignerInfo)object0;
        }
        return object0 == null ? null : new SignerInfo(ASN1Sequence.getInstance(object0));
    }

    public SignerIdentifier getSID() {
    }

    public ASN1Set getUnauthenticatedAttributes() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

