package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class X500Name extends ASN1Object implements ASN1Choice {
    private static X500NameStyle defaultStyle;
    private int hashCodeValue;
    private boolean isHashCodeCalculated;
    private RDN[] rdns;
    private X500NameStyle style;

    static {
    }

    public X500Name(String s) {
    }

    private X500Name(ASN1Sequence aSN1Sequence0) {
    }

    public X500Name(X500NameStyle x500NameStyle0, String s) {
    }

    private X500Name(X500NameStyle x500NameStyle0, ASN1Sequence aSN1Sequence0) {
    }

    public X500Name(X500NameStyle x500NameStyle0, X500Name x500Name0) {
    }

    public X500Name(X500NameStyle x500NameStyle0, RDN[] arr_rDN) {
    }

    public X500Name(RDN[] arr_rDN) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public boolean equals(Object object0) {
    }

    public ASN1ObjectIdentifier[] getAttributeTypes() {
        int v1 = 0;
        for(int v = 0; true; ++v) {
            RDN[] arr_rDN = this.rdns;
            if(v == arr_rDN.length) {
                break;
            }
            v1 += arr_rDN[v].size();
        }
        ASN1ObjectIdentifier[] arr_aSN1ObjectIdentifier = new ASN1ObjectIdentifier[v1];
        int v3 = 0;
        for(int v2 = 0; true; ++v2) {
            RDN[] arr_rDN1 = this.rdns;
            if(v2 == arr_rDN1.length) {
                return arr_aSN1ObjectIdentifier;
            }
            RDN rDN0 = arr_rDN1[v2];
            if(rDN0.isMultiValued()) {
                AttributeTypeAndValue[] arr_attributeTypeAndValue = rDN0.getTypesAndValues();
                int v4 = v3;
                int v5 = 0;
                while(v5 != arr_attributeTypeAndValue.length) {
                    arr_aSN1ObjectIdentifier[v4] = arr_attributeTypeAndValue[v5].getType();
                    ++v5;
                    ++v4;
                }
                v3 = v4;
            }
            else if(rDN0.size() != 0) {
                arr_aSN1ObjectIdentifier[v3] = rDN0.getFirst().getType();
                ++v3;
            }
        }
        return arr_aSN1ObjectIdentifier;
    }

    public static X500NameStyle getDefaultStyle() {
    }

    public static X500Name getInstance(Object object0) {
    }

    public static X500Name getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public static X500Name getInstance(X500NameStyle x500NameStyle0, Object object0) {
    }

    public RDN[] getRDNs() {
    }

    public RDN[] getRDNs(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
    }

    public static void setDefaultStyle(X500NameStyle x500NameStyle0) {
        if(x500NameStyle0 != null) {
            X500Name.defaultStyle = x500NameStyle0;
            return;
        }
        throw new NullPointerException("cannot set style to null");
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

