package org.bouncycastle.asn1.bc;

import java.util.Iterator;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.Iterable;

public class ObjectDataSequence extends ASN1Object implements Iterable {
    private final ASN1Encodable[] dataSequence;

    private ObjectDataSequence(ASN1Sequence aSN1Sequence0) {
        this.dataSequence = new ASN1Encodable[aSN1Sequence0.size()];
        for(int v = 0; true; ++v) {
            ASN1Encodable[] arr_aSN1Encodable = this.dataSequence;
            if(v == arr_aSN1Encodable.length) {
                return;
            }
            arr_aSN1Encodable[v] = ObjectData.getInstance(aSN1Sequence0.getObjectAt(v));
        }
    }

    public ObjectDataSequence(ObjectData[] arr_objectData) {
        this.dataSequence = new ASN1Encodable[arr_objectData.length];
        System.arraycopy(arr_objectData, 0, this.dataSequence, 0, arr_objectData.length);
    }

    public static ObjectDataSequence getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.util.Iterable
    public Iterator iterator() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

