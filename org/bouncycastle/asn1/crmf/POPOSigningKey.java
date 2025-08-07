package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class POPOSigningKey extends ASN1Object {
    private AlgorithmIdentifier algorithmIdentifier;
    private POPOSigningKeyInput poposkInput;
    private DERBitString signature;

    private POPOSigningKey(ASN1Sequence aSN1Sequence0) {
    }

    public POPOSigningKey(POPOSigningKeyInput pOPOSigningKeyInput0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0) {
    }

    public AlgorithmIdentifier getAlgorithmIdentifier() {
    }

    public static POPOSigningKey getInstance(Object object0) {
    }

    public static POPOSigningKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public POPOSigningKeyInput getPoposkInput() {
    }

    public DERBitString getSignature() {
        return this.signature;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

