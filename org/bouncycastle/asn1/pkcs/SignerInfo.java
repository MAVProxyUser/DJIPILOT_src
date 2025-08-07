package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class SignerInfo extends ASN1Object {
    private ASN1Set authenticatedAttributes;
    private AlgorithmIdentifier digAlgorithm;
    private AlgorithmIdentifier digEncryptionAlgorithm;
    private ASN1OctetString encryptedDigest;
    private IssuerAndSerialNumber issuerAndSerialNumber;
    private ASN1Set unauthenticatedAttributes;
    private ASN1Integer version;

    public SignerInfo(ASN1Integer aSN1Integer0, IssuerAndSerialNumber issuerAndSerialNumber0, AlgorithmIdentifier algorithmIdentifier0, ASN1Set aSN1Set0, AlgorithmIdentifier algorithmIdentifier1, ASN1OctetString aSN1OctetString0, ASN1Set aSN1Set1) {
    }

    public SignerInfo(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Set getAuthenticatedAttributes() {
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
        return this.digAlgorithm;
    }

    public AlgorithmIdentifier getDigestEncryptionAlgorithm() {
    }

    public ASN1OctetString getEncryptedDigest() {
        return this.encryptedDigest;
    }

    public static SignerInfo getInstance(Object object0) {
    }

    public IssuerAndSerialNumber getIssuerAndSerialNumber() {
    }

    public ASN1Set getUnauthenticatedAttributes() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.version);
        aSN1EncodableVector0.add(this.issuerAndSerialNumber);
        aSN1EncodableVector0.add(this.digAlgorithm);
        ASN1Set aSN1Set0 = this.authenticatedAttributes;
        if(aSN1Set0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 0, aSN1Set0));
        }
        aSN1EncodableVector0.add(this.digEncryptionAlgorithm);
        aSN1EncodableVector0.add(this.encryptedDigest);
        ASN1Set aSN1Set1 = this.unauthenticatedAttributes;
        if(aSN1Set1 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 1, aSN1Set1));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

