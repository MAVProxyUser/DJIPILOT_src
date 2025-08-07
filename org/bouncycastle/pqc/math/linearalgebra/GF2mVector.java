package org.bouncycastle.pqc.math.linearalgebra;

public class GF2mVector extends Vector {
    private GF2mField field;
    private int[] vector;

    public GF2mVector(GF2mField gF2mField0, byte[] arr_b) {
    }

    public GF2mVector(GF2mField gF2mField0, int[] arr_v) {
    }

    public GF2mVector(GF2mVector gF2mVector0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public Vector add(Vector vector0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public byte[] getEncoded() {
        int v = 8;
        int v1 = 1;
        while(this.field.getDegree() > v) {
            ++v1;
            v += 8;
        }
        byte[] arr_b = new byte[this.vector.length * v1];
        int v2 = 0;
        for(int v3 = 0; v2 < this.vector.length; v3 = v4) {
            int v4 = v3;
            int v5 = 0;
            while(v5 < v) {
                arr_b[v4] = (byte)(this.vector[v2] >>> v5);
                v5 += 8;
                ++v4;
            }
            ++v2;
        }
        return arr_b;
    }

    public GF2mField getField() {
    }

    public int[] getIntArrayForm() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public int hashCode() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public boolean isZero() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public Vector multiply(Permutation permutation0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Vector
    public String toString() {
    }
}

