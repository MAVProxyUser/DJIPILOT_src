package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.GeneralName;

public class Admissions extends ASN1Object {
    private GeneralName admissionAuthority;
    private NamingAuthority namingAuthority;
    private ASN1Sequence professionInfos;

    private Admissions(ASN1Sequence aSN1Sequence0) {
    }

    public Admissions(GeneralName generalName0, NamingAuthority namingAuthority0, ProfessionInfo[] arr_professionInfo) {
    }

    public GeneralName getAdmissionAuthority() {
    }

    public static Admissions getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof Admissions)) {
            if((object0 instanceof ASN1Sequence)) {
                return new Admissions(((ASN1Sequence)object0));
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
        }
        return (Admissions)object0;
    }

    public NamingAuthority getNamingAuthority() {
        return this.namingAuthority;
    }

    public ProfessionInfo[] getProfessionInfos() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        GeneralName generalName0 = this.admissionAuthority;
        if(generalName0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 0, generalName0));
        }
        NamingAuthority namingAuthority0 = this.namingAuthority;
        if(namingAuthority0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 1, namingAuthority0));
        }
        aSN1EncodableVector0.add(this.professionInfos);
        return new DERSequence(aSN1EncodableVector0);
    }
}

