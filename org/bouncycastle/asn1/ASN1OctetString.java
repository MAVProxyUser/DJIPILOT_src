package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

public abstract class ASN1OctetString extends ASN1Primitive implements ASN1OctetStringParser {
    byte[] string;

    public ASN1OctetString(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    abstract void encode(ASN1OutputStream arg1) throws IOException;

    public static ASN1OctetString getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof ASN1OctetString)) {
            if((object0 instanceof byte[])) {
                try {
                    return ASN1OctetString.getInstance(ASN1Primitive.fromByteArray(((byte[])object0)));
                }
                catch(IOException iOException0) {
                    throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + iOException0.getMessage());
                }
            }
            if((object0 instanceof ASN1Encodable)) {
                ASN1Primitive aSN1Primitive0 = ((ASN1Encodable)object0).toASN1Primitive();
                if(!(aSN1Primitive0 instanceof ASN1OctetString)) {
                    throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
                }
                return (ASN1OctetString)aSN1Primitive0;
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
        }
        return (ASN1OctetString)object0;
    }

    public static ASN1OctetString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() {
    }

    @Override  // org.bouncycastle.asn1.ASN1OctetStringParser
    public InputStream getOctetStream() {
    }

    public byte[] getOctets() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    public ASN1OctetStringParser parser() {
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

