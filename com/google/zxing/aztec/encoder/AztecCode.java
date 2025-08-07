package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitMatrix;

public final class AztecCode {
    private int codeWords;
    private boolean compact;
    private int layers;
    private BitMatrix matrix;
    private int size;

    public int getCodeWords() {
        return this.codeWords;
    }

    public int getLayers() {
    }

    public BitMatrix getMatrix() {
        return this.matrix;
    }

    public int getSize() {
    }

    public boolean isCompact() {
    }

    public void setCodeWords(int v) {
        this.codeWords = v;
    }

    public void setCompact(boolean z) {
    }

    public void setLayers(int v) {
        this.layers = v;
    }

    public void setMatrix(BitMatrix bitMatrix0) {
    }

    public void setSize(int v) {
        this.size = v;
    }
}

