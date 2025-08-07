package com.google.zxing.common.reedsolomon;

public final class ReedSolomonDecoder {
    private final GenericGF field;

    public ReedSolomonDecoder(GenericGF genericGF0) {
        this.field = genericGF0;
    }

    public void decode(int[] arr_v, int v) throws ReedSolomonException {
    }

    private int[] findErrorLocations(GenericGFPoly genericGFPoly0) throws ReedSolomonException {
    }

    private int[] findErrorMagnitudes(GenericGFPoly genericGFPoly0, int[] arr_v) {
    }

    private GenericGFPoly[] runEuclideanAlgorithm(GenericGFPoly genericGFPoly0, GenericGFPoly genericGFPoly1, int v) throws ReedSolomonException {
    }
}

