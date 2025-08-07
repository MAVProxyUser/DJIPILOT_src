package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import java.util.Random;
import java.util.Vector;

public class GF2nONBField extends GF2nField {
    private static final int MAXLONG;
    private int mBit;
    private int mLength;
    int[][] mMult;
    private int mType;

    public GF2nONBField(int v, SecureRandom secureRandom0) throws RuntimeException {
        super(secureRandom0);
        if(v >= 3) {
            this.mDegree = v;
            this.mLength = this.mDegree / 0x40;
            this.mBit = this.mDegree & 0x3F;
            if(this.mBit == 0) {
                this.mBit = 0x40;
            }
            else {
                ++this.mLength;
            }
            this.computeType();
            if(this.mType < 3) {
                this.mMult = new int[this.mDegree][2];
                for(int v1 = 0; v1 < this.mDegree; ++v1) {
                    int[][] arr2_v = this.mMult;
                    arr2_v[v1][0] = -1;
                    arr2_v[v1][1] = -1;
                }
                this.computeMultMatrix();
                this.computeFieldPolynomial();
                this.fields = new Vector();
                this.matrices = new Vector();
                return;
            }
            throw new RuntimeException("\nThe type of this field is " + this.mType);
        }
        throw new IllegalArgumentException("k must be at least 3");
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    protected void computeCOBMatrix(GF2nField gF2nField0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    protected void computeFieldPolynomial() {
    }

    private void computeMultMatrix() {
    }

    private void computeType() throws RuntimeException {
    }

    private int elementOfOrder(int v, int v1) {
        Random random0 = new Random();
        int v2 = 0;
        while(v2 == 0) {
            v2 = random0.nextInt() % (v1 - 1);
            if(v2 >= 0) {
                continue;
            }
            v2 += v1 - 1;
        }
        while(true) {
            int v3 = IntegerFunctions.order(v2, v1);
            if(v3 % v == 0 && v3 != 0) {
                break;
            }
            while(v2 == 0) {
                v2 = random0.nextInt() % (v1 - 1);
                if(v2 >= 0) {
                    continue;
                }
                v2 += v1 - 1;
            }
        }
        int v5 = v2;
        for(int v4 = 2; v4 <= v / v3; ++v4) {
            v5 *= v2;
        }
        return v5;
    }

    int getONBBit() {
    }

    int getONBLength() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    protected GF2nElement getRandomRoot(GF2Polynomial gF2Polynomial0) {
    }

    int[][] invMatrix(int[][] arr2_v) {
    }
}

