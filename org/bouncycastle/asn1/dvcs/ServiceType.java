package org.bouncycastle.asn1.dvcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class ServiceType extends ASN1Object {
    public static final ServiceType CCPD;
    public static final ServiceType CPD;
    public static final ServiceType VPKC;
    public static final ServiceType VSD;
    private ASN1Enumerated value;

    static {
    }

    public ServiceType(int v) {
        this.value = new ASN1Enumerated(v);
    }

    private ServiceType(ASN1Enumerated aSN1Enumerated0) {
        this.value = aSN1Enumerated0;
    }

    public static ServiceType getInstance(Object object0) {
    }

    public static ServiceType getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getValue() {
        return this.value.getValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

