package org.bouncycastle.asn1.x500;

import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class X500NameBuilder {
    private Vector rdns;
    private X500NameStyle template;

    public X500NameBuilder() {
    }

    public X500NameBuilder(X500NameStyle x500NameStyle0) {
    }

    public X500NameBuilder addMultiValuedRDN(ASN1ObjectIdentifier[] arr_aSN1ObjectIdentifier, String[] arr_s) {
    }

    public X500NameBuilder addMultiValuedRDN(ASN1ObjectIdentifier[] arr_aSN1ObjectIdentifier, ASN1Encodable[] arr_aSN1Encodable) {
    }

    public X500NameBuilder addMultiValuedRDN(AttributeTypeAndValue[] arr_attributeTypeAndValue) {
    }

    public X500NameBuilder addRDN(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
        this.addRDN(aSN1ObjectIdentifier0, this.template.stringToValue(aSN1ObjectIdentifier0, s));
        return this;
    }

    public X500NameBuilder addRDN(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    public X500NameBuilder addRDN(AttributeTypeAndValue attributeTypeAndValue0) {
    }

    public X500Name build() {
    }
}

