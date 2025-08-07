package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class Extensions extends ASN1Object {
    private Hashtable extensions;
    private Vector ordering;

    private Extensions(ASN1Sequence aSN1Sequence0) {
    }

    public Extensions(Extension extension0) {
    }

    public Extensions(Extension[] arr_extension) {
    }

    public boolean equivalent(Extensions extensions0) {
        if(this.extensions.size() != extensions0.extensions.size()) {
            return false;
        }
        Enumeration enumeration0 = this.extensions.keys();
        while(enumeration0.hasMoreElements()) {
            Object object0 = enumeration0.nextElement();
            if(this.extensions.get(object0).equals(extensions0.extensions.get(object0))) {
                continue;
            }
            return false;
        }
        return true;
    }

    public ASN1ObjectIdentifier[] getCriticalExtensionOIDs() {
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private ASN1ObjectIdentifier[] getExtensionOIDs(boolean z) {
    }

    public ASN1ObjectIdentifier[] getExtensionOIDs() {
    }

    public ASN1Encodable getExtensionParsedValue(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static Extensions getInstance(Object object0) {
    }

    public static Extensions getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1ObjectIdentifier[] getNonCriticalExtensionOIDs() {
    }

    public Enumeration oids() {
        return this.ordering.elements();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    private ASN1ObjectIdentifier[] toOidArray(Vector vector0) {
        ASN1ObjectIdentifier[] arr_aSN1ObjectIdentifier = new ASN1ObjectIdentifier[vector0.size()];
        for(int v = 0; v != arr_aSN1ObjectIdentifier.length; ++v) {
            arr_aSN1ObjectIdentifier[v] = (ASN1ObjectIdentifier)vector0.elementAt(v);
        }
        return arr_aSN1ObjectIdentifier;
    }
}

