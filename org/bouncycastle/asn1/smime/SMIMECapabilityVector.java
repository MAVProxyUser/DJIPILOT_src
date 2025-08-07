package org.bouncycastle.asn1.smime;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERSequence;

public class SMIMECapabilityVector {
    private ASN1EncodableVector capabilities;

    public void addCapability(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public void addCapability(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v) {
    }

    public void addCapability(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(aSN1ObjectIdentifier0);
        aSN1EncodableVector0.add(aSN1Encodable0);
        this.capabilities.add(new DERSequence(aSN1EncodableVector0));
    }

    public ASN1EncodableVector toASN1EncodableVector() {
    }
}

