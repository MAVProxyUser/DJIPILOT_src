package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERSet;

public class RDN extends ASN1Object {
    private ASN1Set values;

    public RDN(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private RDN(ASN1Set aSN1Set0) {
    }

    public RDN(AttributeTypeAndValue attributeTypeAndValue0) {
    }

    public RDN(AttributeTypeAndValue[] arr_attributeTypeAndValue) {
        this.values = new DERSet(arr_attributeTypeAndValue);
    }

    public AttributeTypeAndValue getFirst() {
    }

    public static RDN getInstance(Object object0) {
    }

    public AttributeTypeAndValue[] getTypesAndValues() {
        AttributeTypeAndValue[] arr_attributeTypeAndValue = new AttributeTypeAndValue[this.values.size()];
        for(int v = 0; v != arr_attributeTypeAndValue.length; ++v) {
            arr_attributeTypeAndValue[v] = AttributeTypeAndValue.getInstance(this.values.getObjectAt(v));
        }
        return arr_attributeTypeAndValue;
    }

    public boolean isMultiValued() {
        return this.values.size() > 1;
    }

    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

