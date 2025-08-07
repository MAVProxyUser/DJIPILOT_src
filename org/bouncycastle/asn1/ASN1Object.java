package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Encodable;

public abstract class ASN1Object implements ASN1Encodable, Encodable {
    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public byte[] getEncoded(String s) throws IOException {
    }

    public static boolean hasEncodedTagValue(Object object0, int v) {
        return ((object0 instanceof byte[])) && ((byte[])object0)[0] == v;
    }

    @Override
    public int hashCode() {
    }

    public ASN1Primitive toASN1Object() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Encodable
    public abstract ASN1Primitive toASN1Primitive();
}

