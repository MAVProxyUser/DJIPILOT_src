package com.google.zxing.pdf417.decoder.ec;

public final class ModulusGF {
    public static final ModulusGF PDF417_GF;
    private final int[] expTable;
    private final int[] logTable;
    private final int modulus;
    private final ModulusPoly one;
    private final ModulusPoly zero;

    static {
        ModulusGF.PDF417_GF = new ModulusGF(929, 3);
    }

    private ModulusGF(int v, int v1) {
    }

    int add(int v, int v1) {
        return (v + v1) % this.modulus;
    }

    ModulusPoly buildMonomial(int v, int v1) {
    }

    int exp(int v) {
    }

    ModulusPoly getOne() {
    }

    int getSize() {
    }

    ModulusPoly getZero() {
    }

    int inverse(int v) {
    }

    int log(int v) {
    }

    int multiply(int v, int v1) {
    }

    int subtract(int v, int v1) {
    }
}

