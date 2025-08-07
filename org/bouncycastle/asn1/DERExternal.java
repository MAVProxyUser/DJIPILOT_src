package org.bouncycastle.asn1;

import java.io.IOException;

public class DERExternal extends ASN1Primitive {
    private ASN1Primitive dataValueDescriptor;
    private ASN1ObjectIdentifier directReference;
    private int encoding;
    private ASN1Primitive externalContent;
    private ASN1Integer indirectReference;

    public DERExternal(ASN1EncodableVector aSN1EncodableVector0) {
    }

    public DERExternal(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Integer aSN1Integer0, ASN1Primitive aSN1Primitive0, int v, ASN1Primitive aSN1Primitive1) {
    }

    public DERExternal(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Integer aSN1Integer0, ASN1Primitive aSN1Primitive0, DERTaggedObject dERTaggedObject0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }

    public ASN1Primitive getDataValueDescriptor() {
    }

    public ASN1ObjectIdentifier getDirectReference() {
    }

    public int getEncoding() {
    }

    public ASN1Primitive getExternalContent() {
    }

    public ASN1Integer getIndirectReference() {
    }

    private ASN1Primitive getObjFromVector(ASN1EncodableVector aSN1EncodableVector0, int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
        int v = this.directReference == null ? 0 : this.directReference.hashCode();
        ASN1Integer aSN1Integer0 = this.indirectReference;
        if(aSN1Integer0 != null) {
            v ^= aSN1Integer0.hashCode();
        }
        ASN1Primitive aSN1Primitive0 = this.dataValueDescriptor;
        if(aSN1Primitive0 != null) {
            v ^= aSN1Primitive0.hashCode();
        }
        return v ^ this.externalContent.hashCode();
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    private void setDataValueDescriptor(ASN1Primitive aSN1Primitive0) {
    }

    private void setDirectReference(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private void setEncoding(int v) {
    }

    private void setExternalContent(ASN1Primitive aSN1Primitive0) {
    }

    private void setIndirectReference(ASN1Integer aSN1Integer0) {
    }
}

