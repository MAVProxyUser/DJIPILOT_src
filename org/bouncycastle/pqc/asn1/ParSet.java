package org.bouncycastle.pqc.asn1;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.Arrays;

public class ParSet extends ASN1Object {
    private static final BigInteger ZERO;
    private int[] h;
    private int[] k;
    private int t;
    private int[] w;

    static {
    }

    public ParSet(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    private ParSet(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 4) {
            this.t = ParSet.checkBigIntegerInIntRangeAndPositive(((ASN1Integer)aSN1Sequence0.getObjectAt(0)).getValue());
            ASN1Sequence aSN1Sequence1 = (ASN1Sequence)aSN1Sequence0.getObjectAt(1);
            ASN1Sequence aSN1Sequence2 = (ASN1Sequence)aSN1Sequence0.getObjectAt(2);
            ASN1Sequence aSN1Sequence3 = (ASN1Sequence)aSN1Sequence0.getObjectAt(3);
            int v1 = this.t;
            if(aSN1Sequence1.size() == v1) {
                int v2 = this.t;
                if(aSN1Sequence2.size() != v2) {
                    throw new IllegalArgumentException("invalid size of sequences");
                }
                int v3 = this.t;
                if(aSN1Sequence3.size() != v3) {
                    throw new IllegalArgumentException("invalid size of sequences");
                }
                this.h = new int[aSN1Sequence1.size()];
                this.w = new int[aSN1Sequence2.size()];
                this.k = new int[aSN1Sequence3.size()];
                for(int v = 0; v < this.t; ++v) {
                    int[] arr_v = this.h;
                    arr_v[v] = ParSet.checkBigIntegerInIntRangeAndPositive(((ASN1Integer)aSN1Sequence1.getObjectAt(v)).getValue());
                    int[] arr_v1 = this.w;
                    arr_v1[v] = ParSet.checkBigIntegerInIntRangeAndPositive(((ASN1Integer)aSN1Sequence2.getObjectAt(v)).getValue());
                    int[] arr_v2 = this.k;
                    arr_v2[v] = ParSet.checkBigIntegerInIntRangeAndPositive(((ASN1Integer)aSN1Sequence3.getObjectAt(v)).getValue());
                }
                return;
            }
            throw new IllegalArgumentException("invalid size of sequences");
        }
        throw new IllegalArgumentException("sie of seqOfParams = " + aSN1Sequence0.size());
    }

    private static int checkBigIntegerInIntRangeAndPositive(BigInteger bigInteger0) {
    }

    public int[] getH() {
    }

    public static ParSet getInstance(Object object0) {
        if((object0 instanceof ParSet)) {
            return (ParSet)object0;
        }
        return object0 == null ? null : new ParSet(ASN1Sequence.getInstance(object0));
    }

    public int[] getK() {
    }

    public int getT() {
    }

    public int[] getW() {
        return Arrays.clone(this.w);
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

