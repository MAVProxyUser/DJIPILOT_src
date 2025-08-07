package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import org.bouncycastle.util.Iterable;

public abstract class ASN1Sequence extends ASN1Primitive implements Iterable {
    protected Vector seq;

    protected ASN1Sequence() {
    }

    protected ASN1Sequence(ASN1Encodable aSN1Encodable0) {
    }

    protected ASN1Sequence(ASN1EncodableVector aSN1EncodableVector0) {
    }

    protected ASN1Sequence(ASN1Encodable[] arr_aSN1Encodable) {
        this.seq = new Vector();
        for(int v = 0; v != arr_aSN1Encodable.length; ++v) {
            this.seq.addElement(arr_aSN1Encodable[v]);
        }
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    abstract void encode(ASN1OutputStream arg1) throws IOException;

    public static ASN1Sequence getInstance(Object object0) {
    }

    public static ASN1Sequence getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    private ASN1Encodable getNext(Enumeration enumeration0) {
    }

    public ASN1Encodable getObjectAt(int v) {
        return (ASN1Encodable)this.seq.elementAt(v);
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
    }

    public ASN1SequenceParser parser() {

        class org.bouncycastle.asn1.ASN1Sequence.1 implements ASN1SequenceParser {
            private int index;
            private final int max;
            final ASN1Sequence val$outer;

            org.bouncycastle.asn1.ASN1Sequence.1(ASN1Sequence aSN1Sequence1) {
                ASN1Sequence.this = aSN1Sequence0;
                this.val$outer = aSN1Sequence1;
                super();
                this.max = ASN1Sequence.this.size();
            }

            @Override  // org.bouncycastle.asn1.InMemoryRepresentable
            public ASN1Primitive getLoadedObject() {
            }

            @Override  // org.bouncycastle.asn1.ASN1SequenceParser
            public ASN1Encodable readObject() throws IOException {
            }

            @Override  // org.bouncycastle.asn1.ASN1Encodable
            public ASN1Primitive toASN1Primitive() {
            }
        }

    }

    public int size() {
        return this.seq.size();
    }

    public ASN1Encodable[] toArray() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive toDERObject() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive toDLObject() {
        ASN1Primitive aSN1Primitive0 = new DLSequence();
        aSN1Primitive0.seq = this.seq;
        return aSN1Primitive0;
    }

    @Override
    public String toString() {
    }
}

