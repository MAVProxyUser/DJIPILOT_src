package com.google.zxing.common.reedsolomon;

public final class GenericGF {
    public static final GenericGF AZTEC_DATA_10;
    public static final GenericGF AZTEC_DATA_12;
    public static final GenericGF AZTEC_DATA_6;
    public static final GenericGF AZTEC_DATA_8;
    public static final GenericGF AZTEC_PARAM;
    public static final GenericGF DATA_MATRIX_FIELD_256;
    public static final GenericGF MAXICODE_FIELD_64;
    public static final GenericGF QR_CODE_FIELD_256;
    private final int[] expTable;
    private final int generatorBase;
    private final int[] logTable;
    private final GenericGFPoly one;
    private final int primitive;
    private final int size;
    private final GenericGFPoly zero;

    static {
        GenericGF.AZTEC_DATA_12 = new GenericGF(4201, 0x1000, 1);
        GenericGF.AZTEC_DATA_10 = new GenericGF(0x409, 0x400, 1);
        GenericGF.AZTEC_DATA_6 = new GenericGF(67, 0x40, 1);
        GenericGF.AZTEC_PARAM = new GenericGF(19, 16, 1);
        GenericGF.QR_CODE_FIELD_256 = new GenericGF(285, 0x100, 0);
        GenericGF genericGF0 = new GenericGF(301, 0x100, 1);
        GenericGF.DATA_MATRIX_FIELD_256 = genericGF0;
        GenericGF.AZTEC_DATA_8 = genericGF0;
        GenericGF.MAXICODE_FIELD_64 = GenericGF.AZTEC_DATA_6;
    }

    public GenericGF(int v, int v1, int v2) {
    }

    static int addOrSubtract(int v, int v1) {
        return v ^ v1;
    }

    GenericGFPoly buildMonomial(int v, int v1) {
    }

    int exp(int v) {
        return this.expTable[v];
    }

    public int getGeneratorBase() {
    }

    GenericGFPoly getOne() {
    }

    public int getSize() {
    }

    GenericGFPoly getZero() {
    }

    int inverse(int v) {
    }

    int log(int v) {
    }

    int multiply(int v, int v1) {
    }

    @Override
    public String toString() {
    }
}

