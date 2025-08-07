package org.bouncycastle.asn1.x509.sigi;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.DirectoryString;

public class PersonalData extends ASN1Object {
    private ASN1GeneralizedTime dateOfBirth;
    private String gender;
    private BigInteger nameDistinguisher;
    private NameOrPseudonym nameOrPseudonym;
    private DirectoryString placeOfBirth;
    private DirectoryString postalAddress;

    private PersonalData(ASN1Sequence aSN1Sequence0) {
    }

    public PersonalData(NameOrPseudonym nameOrPseudonym0, BigInteger bigInteger0, ASN1GeneralizedTime aSN1GeneralizedTime0, DirectoryString directoryString0, String s, DirectoryString directoryString1) {
    }

    public ASN1GeneralizedTime getDateOfBirth() {
        return this.dateOfBirth;
    }

    public String getGender() {
    }

    public static PersonalData getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof PersonalData)) {
            if((object0 instanceof ASN1Sequence)) {
                return new PersonalData(((ASN1Sequence)object0));
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
        }
        return (PersonalData)object0;
    }

    public BigInteger getNameDistinguisher() {
    }

    public NameOrPseudonym getNameOrPseudonym() {
    }

    public DirectoryString getPlaceOfBirth() {
    }

    public DirectoryString getPostalAddress() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

