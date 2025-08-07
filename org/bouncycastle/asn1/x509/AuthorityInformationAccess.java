package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class AuthorityInformationAccess extends ASN1Object {
    private AccessDescription[] descriptions;

    public AuthorityInformationAccess(ASN1ObjectIdentifier aSN1ObjectIdentifier0, GeneralName generalName0) {
    }

    private AuthorityInformationAccess(ASN1Sequence aSN1Sequence0) {
    }

    public AuthorityInformationAccess(AccessDescription accessDescription0) {
        this(new AccessDescription[]{accessDescription0});
    }

    public AuthorityInformationAccess(AccessDescription[] arr_accessDescription) {
    }

    public static AuthorityInformationAccess fromExtensions(Extensions extensions0) {
    }

    public AccessDescription[] getAccessDescriptions() {
        return this.descriptions;
    }

    public static AuthorityInformationAccess getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

