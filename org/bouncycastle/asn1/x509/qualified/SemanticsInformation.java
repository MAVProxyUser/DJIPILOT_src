package org.bouncycastle.asn1.x509.qualified;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.GeneralName;

public class SemanticsInformation extends ASN1Object {
    private GeneralName[] nameRegistrationAuthorities;
    private ASN1ObjectIdentifier semanticsIdentifier;

    public SemanticsInformation(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public SemanticsInformation(ASN1ObjectIdentifier aSN1ObjectIdentifier0, GeneralName[] arr_generalName) {
        this.semanticsIdentifier = aSN1ObjectIdentifier0;
        this.nameRegistrationAuthorities = SemanticsInformation.cloneNames(arr_generalName);
    }

    private SemanticsInformation(ASN1Sequence aSN1Sequence0) {
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        if(aSN1Sequence0.size() >= 1) {
            Object object0 = enumeration0.nextElement();
            if((object0 instanceof ASN1ObjectIdentifier)) {
                this.semanticsIdentifier = ASN1ObjectIdentifier.getInstance(object0);
                object0 = enumeration0.hasMoreElements() ? enumeration0.nextElement() : null;
            }
            if(object0 != null) {
                ASN1Sequence aSN1Sequence1 = ASN1Sequence.getInstance(object0);
                this.nameRegistrationAuthorities = new GeneralName[aSN1Sequence1.size()];
                for(int v = 0; v < aSN1Sequence1.size(); ++v) {
                    GeneralName[] arr_generalName = this.nameRegistrationAuthorities;
                    arr_generalName[v] = GeneralName.getInstance(aSN1Sequence1.getObjectAt(v));
                }
            }
            return;
        }
        throw new IllegalArgumentException("no objects in SemanticsInformation");
    }

    public SemanticsInformation(GeneralName[] arr_generalName) {
        this.semanticsIdentifier = null;
        this.nameRegistrationAuthorities = SemanticsInformation.cloneNames(arr_generalName);
    }

    private static GeneralName[] cloneNames(GeneralName[] arr_generalName) {
    }

    public static SemanticsInformation getInstance(Object object0) {
    }

    public GeneralName[] getNameRegistrationAuthorities() {
    }

    public ASN1ObjectIdentifier getSemanticsIdentifier() {
        return this.semanticsIdentifier;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

