package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class RoleSyntax extends ASN1Object {
    private GeneralNames roleAuthority;
    private GeneralName roleName;

    public RoleSyntax(String s) {
    }

    private RoleSyntax(ASN1Sequence aSN1Sequence0) {
    }

    public RoleSyntax(GeneralName generalName0) {
    }

    public RoleSyntax(GeneralNames generalNames0, GeneralName generalName0) {
    }

    public static RoleSyntax getInstance(Object object0) {
    }

    public GeneralNames getRoleAuthority() {
    }

    public String[] getRoleAuthorityAsString() {
    }

    public GeneralName getRoleName() {
    }

    public String getRoleNameAsString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

