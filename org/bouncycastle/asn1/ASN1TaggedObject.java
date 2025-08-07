package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1TaggedObject extends ASN1Primitive implements ASN1TaggedObjectParser {
    boolean empty;
    boolean explicit;
    ASN1Encodable obj;
    int tagNo;

    public ASN1TaggedObject(boolean z, int v, ASN1Encodable aSN1Encodable0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    abstract void encode(ASN1OutputStream arg1) throws IOException;

    public static ASN1TaggedObject getInstance(Object object0) {
    }

    public static ASN1TaggedObject getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() {
    }

    public ASN1Primitive getObject() {
        return this.obj == null ? null : this.obj.toASN1Primitive();
    }

    @Override  // org.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1Encodable getObjectParser(int v, boolean z) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1TaggedObjectParser
    public int getTagNo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    public boolean isEmpty() {
    }

    public boolean isExplicit() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive toDERObject() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive toDLObject() {
    }

    @Override
    public String toString() {
    }
}

