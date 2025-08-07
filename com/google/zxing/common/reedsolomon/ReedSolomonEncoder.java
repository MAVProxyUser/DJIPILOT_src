package com.google.zxing.common.reedsolomon;

import java.util.ArrayList;
import java.util.List;

public final class ReedSolomonEncoder {
    private final List cachedGenerators;
    private final GenericGF field;

    public ReedSolomonEncoder(GenericGF genericGF0) {
        this.field = genericGF0;
        this.cachedGenerators = new ArrayList();
        GenericGFPoly genericGFPoly0 = new GenericGFPoly(genericGF0, new int[]{1});
        this.cachedGenerators.add(genericGFPoly0);
    }

    private GenericGFPoly buildGenerator(int v) {
        if(v >= this.cachedGenerators.size()) {
            GenericGFPoly genericGFPoly0 = (GenericGFPoly)this.cachedGenerators.get(this.cachedGenerators.size() - 1);
            for(int v1 = this.cachedGenerators.size(); v1 <= v; ++v1) {
                int[] arr_v = new int[2];
                arr_v[0] = 1;
                int v2 = v1 - 1 + this.field.getGeneratorBase();
                arr_v[1] = this.field.exp(v2);
                genericGFPoly0 = genericGFPoly0.multiply(new GenericGFPoly(this.field, arr_v));
                this.cachedGenerators.add(genericGFPoly0);
            }
        }
        return (GenericGFPoly)this.cachedGenerators.get(v);
    }

    public void encode(int[] arr_v, int v) {
        if(v != 0) {
            int v1 = arr_v.length - v;
            if(v1 > 0) {
                GenericGFPoly genericGFPoly0 = this.buildGenerator(v);
                int[] arr_v1 = new int[v1];
                System.arraycopy(arr_v, 0, arr_v1, 0, v1);
                int[] arr_v2 = new GenericGFPoly(this.field, arr_v1).multiplyByMonomial(v, 1).divide(genericGFPoly0)[1].getCoefficients();
                int v2 = v - arr_v2.length;
                for(int v3 = 0; v3 < v2; ++v3) {
                    arr_v[v1 + v3] = 0;
                }
                System.arraycopy(arr_v2, 0, arr_v, v1 + v2, arr_v2.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}

