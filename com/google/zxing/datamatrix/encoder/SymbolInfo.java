package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;

public class SymbolInfo {
    static final SymbolInfo[] PROD_SYMBOLS;
    private final int dataCapacity;
    private final int dataRegions;
    private final int errorCodewords;
    public final int matrixHeight;
    public final int matrixWidth;
    private final boolean rectangular;
    private final int rsBlockData;
    private final int rsBlockError;
    private static SymbolInfo[] symbols;

    static {
    }

    public SymbolInfo(boolean z, int v, int v1, int v2, int v3, int v4) {
    }

    SymbolInfo(boolean z, int v, int v1, int v2, int v3, int v4, int v5, int v6) {
    }

    public int getCodewordCount() {
    }

    public final int getDataCapacity() {
        return this.dataCapacity;
    }

    public int getDataLengthForInterleavedBlock(int v) {
    }

    public final int getErrorCodewords() {
    }

    public final int getErrorLengthForInterleavedBlock(int v) {
    }

    private int getHorizontalDataRegions() {
        int v = this.dataRegions;
        int v1 = 1;
        if(v != 1) {
            v1 = 2;
            switch(v) {
                case 2: 
                case 4: {
                    return v1;
                }
                case 16: {
                    return 4;
                }
                case 36: {
                    return 6;
                }
                default: {
                    throw new IllegalStateException("Cannot handle this number of data regions");
                }
            }
        }
        return v1;
    }

    public int getInterleavedBlockCount() {
    }

    public final int getSymbolDataHeight() {
    }

    public final int getSymbolDataWidth() {
    }

    public final int getSymbolHeight() {
    }

    public final int getSymbolWidth() {
    }

    private int getVerticalDataRegions() {
    }

    public static SymbolInfo lookup(int v) {
    }

    public static SymbolInfo lookup(int v, SymbolShapeHint symbolShapeHint0) {
        return SymbolInfo.lookup(v, symbolShapeHint0, true);
    }

    public static SymbolInfo lookup(int v, SymbolShapeHint symbolShapeHint0, Dimension dimension0, Dimension dimension1, boolean z) {
    }

    private static SymbolInfo lookup(int v, SymbolShapeHint symbolShapeHint0, boolean z) {
    }

    public static SymbolInfo lookup(int v, boolean z, boolean z1) {
    }

    public static void overrideSymbolSet(SymbolInfo[] arr_symbolInfo) {
        SymbolInfo.symbols = arr_symbolInfo;
    }

    @Override
    public final String toString() {
    }
}

