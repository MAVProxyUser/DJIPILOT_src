package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

public class GF2Vector extends Vector {
    private int[] v;

    public GF2Vector(int v) {
    }

    public GF2Vector(int v, int v1, SecureRandom secureRandom0) {
    }

    public GF2Vector(int v, SecureRandom secureRandom0) {
    }

    public GF2Vector(int v, int[] arr_v) {
    }

    public GF2Vector(GF2Vector gF2Vector0) {
    }

    protected GF2Vector(int[] arr_v, int v) {
    }

    public static GF2Vector OS2VP(int v, byte[] arr_b) {
        if(v >= 0) {
            if(arr_b.length <= v + 7 >> 3) {
                return new GF2Vector(v, LittleEndianConversions.toIntArray(arr_b));
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("negative length");
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public Vector add(Vector vector0) {
        if((vector0 instanceof GF2Vector)) {
            if(this.length == ((GF2Vector)vector0).length) {
                int[] arr_v = IntUtils.clone(((GF2Vector)vector0).v);
                for(int v = arr_v.length - 1; v >= 0; --v) {
                    arr_v[v] ^= this.v[v];
                }
                return new GF2Vector(this.length, arr_v);
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("vector is not defined over GF(2)");
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public boolean equals(Object object0) {
        return !(object0 instanceof GF2Vector) ? false : this.length == ((GF2Vector)object0).length && (IntUtils.equals(this.v, ((GF2Vector)object0).v));
    }

    public GF2Vector extractLeftVector(int v) {
    }

    public GF2Vector extractRightVector(int v) {
    }

    public GF2Vector extractVector(int[] arr_v) {
    }

    public int getBit(int v) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public byte[] getEncoded() {
    }

    public int getHammingWeight() {
        int v = 0;
        int v1;
        for(v1 = 0; true; v1 = v3) {
            int[] arr_v = this.v;
            if(v >= arr_v.length) {
                return v1;
            }
            int v2 = arr_v[v];
            int v3 = v1;
            for(int v4 = 0; v4 < 0x20; ++v4) {
                if((v2 & 1) != 0) {
                    ++v3;
                }
                v2 >>>= 1;
            }
            ++v;
        }
        return v1;
    }

    public int[] getVecArray() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public int hashCode() {
        return this.length * 0x1F + this.v.hashCode();
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public boolean isZero() {
        for(int v = this.v.length - 1; v >= 0; --v) {
            if(this.v[v] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public Vector multiply(Permutation permutation0) {
        int[] arr_v = permutation0.getVector();
        if(this.length == arr_v.length) {
            Vector vector0 = new GF2Vector(this.length);
            for(int v = 0; v < arr_v.length; ++v) {
                if((this.v[arr_v[v] >> 5] & 1 << (arr_v[v] & 0x1F)) != 0) {
                    vector0.v[v >> 5] |= 1 << (v & 0x1F);
                }
            }
            return vector0;
        }
        throw new ArithmeticException("length mismatch");
    }

    public void setBit(int v) {
        if(v < this.length) {
            this.v[v >> 5] |= 1 << (v & 0x1F);
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public GF2mVector toExtensionFieldVector(GF2mField gF2mField0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public String toString() {
    }
}

