package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.DirectoryString;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class ProcurationSyntax extends ASN1Object {
    private IssuerSerial certRef;
    private String country;
    private GeneralName thirdPerson;
    private DirectoryString typeOfSubstitution;

    public ProcurationSyntax(String s, DirectoryString directoryString0, GeneralName generalName0) {
    }

    public ProcurationSyntax(String s, DirectoryString directoryString0, IssuerSerial issuerSerial0) {
    }

    private ProcurationSyntax(ASN1Sequence aSN1Sequence0) {
    }

    public IssuerSerial getCertRef() {
    }

    public String getCountry() {
        return this.country;
    }

    public static ProcurationSyntax getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof ProcurationSyntax)) {
            if((object0 instanceof ASN1Sequence)) {
                return new ProcurationSyntax(((ASN1Sequence)object0));
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
        }
        return (ProcurationSyntax)object0;
    }

    public GeneralName getThirdPerson() {
    }

    public DirectoryString getTypeOfSubstitution() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        String s = this.country;
        if(s != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 1, new DERPrintableString(s, true)));
        }
        DirectoryString directoryString0 = this.typeOfSubstitution;
        if(directoryString0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 2, directoryString0));
        }
        GeneralName generalName0 = this.thirdPerson;
        if(generalName0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 3, generalName0));
            return new DERSequence(aSN1EncodableVector0);
        }
        aSN1EncodableVector0.add(new DERTaggedObject(true, 3, this.certRef));
        return new DERSequence(aSN1EncodableVector0);
    }
}

