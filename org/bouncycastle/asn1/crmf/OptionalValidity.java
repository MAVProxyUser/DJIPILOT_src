package org.bouncycastle.asn1.crmf;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Time;

public class OptionalValidity extends ASN1Object {
    private Time notAfter;
    private Time notBefore;

    private OptionalValidity(ASN1Sequence aSN1Sequence0) {
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        while(enumeration0.hasMoreElements()) {
            ASN1TaggedObject aSN1TaggedObject0 = (ASN1TaggedObject)enumeration0.nextElement();
            Time time0 = Time.getInstance(aSN1TaggedObject0, true);
            if(aSN1TaggedObject0.getTagNo() == 0) {
                this.notBefore = time0;
                continue;
            }
            this.notAfter = time0;
        }
    }

    public OptionalValidity(Time time0, Time time1) {
        if(time0 == null && time1 == null) {
            throw new IllegalArgumentException("at least one of notBefore/notAfter must not be null.");
        }
        this.notBefore = time0;
        this.notAfter = time1;
    }

    public static OptionalValidity getInstance(Object object0) {
    }

    public Time getNotAfter() {
        return this.notAfter;
    }

    public Time getNotBefore() {
        return this.notBefore;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

