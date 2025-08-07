package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import org.bouncycastle.util.Iterable;

public abstract class ASN1Set extends ASN1Primitive implements Iterable {
    private boolean isSorted;
    private Vector set;

    protected ASN1Set() {
    }

    protected ASN1Set(ASN1Encodable aSN1Encodable0) {
    }

    protected ASN1Set(ASN1EncodableVector aSN1EncodableVector0, boolean z) {
        this.set = new Vector();
        this.isSorted = false;
        for(int v = 0; v != aSN1EncodableVector0.size(); ++v) {
            this.set.addElement(aSN1EncodableVector0.get(v));
        }
        if(z) {
            this.sort();
        }
    }

    protected ASN1Set(ASN1Encodable[] arr_aSN1Encodable, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    abstract void encode(ASN1OutputStream arg1) throws IOException;

    private byte[] getDEREncoded(ASN1Encodable aSN1Encodable0) {
    }

    public static ASN1Set getInstance(Object object0) {
    }

    public static ASN1Set getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    private ASN1Encodable getNext(Enumeration enumeration0) {
    }

    public ASN1Encodable getObjectAt(int v) {
    }

    public Enumeration getObjects() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    @Override  // org.bouncycastle.util.Iterable
    public Iterator iterator() {
        return new org.bouncycastle.util.Arrays.Iterator(this.toArray());
    }

    private boolean lessThanOrEqual(byte[] arr_b, byte[] arr_b1) {
    }

    public ASN1SetParser parser() {

        class org.bouncycastle.asn1.ASN1Set.1 implements ASN1SetParser {
            private int index;
            private final int max;
            final ASN1Set val$outer;

            org.bouncycastle.asn1.ASN1Set.1(ASN1Set aSN1Set0, ASN1Set aSN1Set1) {
            }

            @Override  // org.bouncycastle.asn1.InMemoryRepresentable
            public ASN1Primitive getLoadedObject() {
            }

            @Override  // org.bouncycastle.asn1.ASN1SetParser
            public ASN1Encodable readObject() throws IOException {
            }

            @Override  // org.bouncycastle.asn1.ASN1Encodable
            public ASN1Primitive toASN1Primitive() {
            }
        }

    }

    public int size() {
    }

    protected void sort() {
    }

    public ASN1Encodable[] toArray() {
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

