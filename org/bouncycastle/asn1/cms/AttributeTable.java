package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;

public class AttributeTable {
    private Hashtable attributes;

    public AttributeTable(Hashtable hashtable0) {
    }

    public AttributeTable(ASN1EncodableVector aSN1EncodableVector0) {
        this.attributes = new Hashtable();
        for(int v = 0; v != aSN1EncodableVector0.size(); ++v) {
            Attribute attribute0 = Attribute.getInstance(aSN1EncodableVector0.get(v));
            this.addAttribute(attribute0.getAttrType(), attribute0);
        }
    }

    public AttributeTable(ASN1Set aSN1Set0) {
    }

    public AttributeTable(Attribute attribute0) {
    }

    public AttributeTable(Attributes attributes0) {
        this(ASN1Set.getInstance(attributes0.toASN1Primitive()));
    }

    public AttributeTable add(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private void addAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Attribute attribute0) {
        Vector vector0;
        Object object0 = this.attributes.get(aSN1ObjectIdentifier0);
        if(object0 == null) {
            this.attributes.put(aSN1ObjectIdentifier0, attribute0);
            return;
        }
        if((object0 instanceof Attribute)) {
            vector0 = new Vector();
            vector0.addElement(object0);
        }
        else {
            vector0 = (Vector)object0;
        }
        vector0.addElement(attribute0);
        this.attributes.put(aSN1ObjectIdentifier0, vector0);
    }

    private Hashtable copyTable(Hashtable hashtable0) {
    }

    public Attribute get(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public ASN1EncodableVector getAll(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public AttributeTable remove(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        AttributeTable attributeTable0 = new AttributeTable(this.attributes);
        attributeTable0.attributes.remove(aSN1ObjectIdentifier0);
        return attributeTable0;
    }

    public int size() {
    }

    public ASN1EncodableVector toASN1EncodableVector() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        Enumeration enumeration0 = this.attributes.elements();
    label_2:
        while(enumeration0.hasMoreElements()) {
            Object object0 = enumeration0.nextElement();
            if((object0 instanceof Vector)) {
                Enumeration enumeration1 = ((Vector)object0).elements();
                while(true) {
                    if(!enumeration1.hasMoreElements()) {
                        continue label_2;
                    }
                    aSN1EncodableVector0.add(Attribute.getInstance(enumeration1.nextElement()));
                }
            }
            aSN1EncodableVector0.add(Attribute.getInstance(object0));
        }
        return aSN1EncodableVector0;
    }

    public Attributes toASN1Structure() {
        return new Attributes(this.toASN1EncodableVector());
    }

    public Hashtable toHashtable() {
        return this.copyTable(this.attributes);
    }
}

