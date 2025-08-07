package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DeclarationOfMajority extends ASN1Object implements ASN1Choice {
    public static final int dateOfBirth;
    private ASN1TaggedObject declaration;
    public static final int fullAgeAtCountry;
    public static final int notYoungerThan;

    public DeclarationOfMajority(int v) {
    }

    public DeclarationOfMajority(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    private DeclarationOfMajority(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public DeclarationOfMajority(boolean z, String s) {
    }

    public ASN1Sequence fullAgeAtCountry() {
        return this.declaration.getTagNo() == 1 ? ASN1Sequence.getInstance(this.declaration, false) : null;
    }

    public ASN1GeneralizedTime getDateOfBirth() {
        return this.declaration.getTagNo() == 2 ? ASN1GeneralizedTime.getInstance(this.declaration, false) : null;
    }

    public static DeclarationOfMajority getInstance(Object object0) {
    }

    public int getType() {
    }

    public int notYoungerThan() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

