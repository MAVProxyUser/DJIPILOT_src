package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AuthorityInformationAccess;

public class ServiceLocator extends ASN1Object {
    private final X500Name issuer;
    private final AuthorityInformationAccess locator;

    private ServiceLocator(ASN1Sequence aSN1Sequence0) {
    }

    public static ServiceLocator getInstance(Object object0) {
        if((object0 instanceof ServiceLocator)) {
            return (ServiceLocator)object0;
        }
        return object0 == null ? null : new ServiceLocator(ASN1Sequence.getInstance(object0));
    }

    public X500Name getIssuer() {
    }

    public AuthorityInformationAccess getLocator() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.issuer);
        AuthorityInformationAccess authorityInformationAccess0 = this.locator;
        if(authorityInformationAccess0 != null) {
            aSN1EncodableVector0.add(authorityInformationAccess0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

