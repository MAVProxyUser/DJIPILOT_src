package org.bouncycastle.asn1.eac;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;

public abstract class PublicKeyDataObject extends ASN1Object {
    public static PublicKeyDataObject getInstance(Object object0) {
        if((object0 instanceof PublicKeyDataObject)) {
            return (PublicKeyDataObject)object0;
        }
        if(object0 != null) {
            ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(object0);
            return ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(0)).on(EACObjectIdentifiers.id_TA_ECDSA) ? new ECDSAPublicKey(aSN1Sequence0) : new RSAPublicKey(aSN1Sequence0);
        }
        return null;
    }

    public abstract ASN1ObjectIdentifier getUsage();
}

