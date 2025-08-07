package org.bouncycastle.asn1.x509.sigi;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.DirectoryString;

public class NameOrPseudonym extends ASN1Object implements ASN1Choice {
    private ASN1Sequence givenName;
    private DirectoryString pseudonym;
    private DirectoryString surname;

    public NameOrPseudonym(String s) {
    }

    private NameOrPseudonym(ASN1Sequence aSN1Sequence0) {
    }

    public NameOrPseudonym(DirectoryString directoryString0) {
    }

    public NameOrPseudonym(DirectoryString directoryString0, ASN1Sequence aSN1Sequence0) {
    }

    public DirectoryString[] getGivenName() {
        DirectoryString[] arr_directoryString = new DirectoryString[this.givenName.size()];
        Enumeration enumeration0 = this.givenName.getObjects();
        for(int v = 0; enumeration0.hasMoreElements(); ++v) {
            arr_directoryString[v] = DirectoryString.getInstance(enumeration0.nextElement());
        }
        return arr_directoryString;
    }

    public static NameOrPseudonym getInstance(Object object0) {
    }

    public DirectoryString getPseudonym() {
    }

    public DirectoryString getSurname() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

