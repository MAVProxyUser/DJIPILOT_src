package org.bouncycastle.asn1.x509;

import java.util.Vector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class IetfAttrSyntax extends ASN1Object {
    public static final int VALUE_OCTETS;
    public static final int VALUE_OID;
    public static final int VALUE_UTF8;
    GeneralNames policyAuthority;
    int valueChoice;
    Vector values;

    private IetfAttrSyntax(ASN1Sequence aSN1Sequence0) {
    }

    public static IetfAttrSyntax getInstance(Object object0) {
    }

    public GeneralNames getPolicyAuthority() {
    }

    public int getValueType() {
    }

    public Object[] getValues() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

