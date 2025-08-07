package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

public class DefaultPlacement {
    private final byte[] bits;
    private final CharSequence codewords;
    private final int numcols;
    private final int numrows;

    public DefaultPlacement(CharSequence charSequence0, int v, int v1) {
        this.codewords = charSequence0;
        this.numcols = v;
        this.numrows = v1;
        this.bits = new byte[v * v1];
        Arrays.fill(this.bits, -1);
    }

    private void corner1(int v) {
    }

    private void corner2(int v) {
    }

    private void corner3(int v) {
        this.module(this.numrows - 3, 0, v, 1);
        this.module(this.numrows - 2, 0, v, 2);
        this.module(this.numrows - 1, 0, v, 3);
        this.module(0, this.numcols - 2, v, 4);
        this.module(0, this.numcols - 1, v, 5);
        this.module(1, this.numcols - 1, v, 6);
        this.module(2, this.numcols - 1, v, 7);
        this.module(3, this.numcols - 1, v, 8);
    }

    private void corner4(int v) {
    }

    public final boolean getBit(int v, int v1) {
    }

    final byte[] getBits() {
    }

    final int getNumcols() {
    }

    final int getNumrows() {
    }

    private boolean hasBit(int v, int v1) {
    }

    private void module(int v, int v1, int v2, int v3) {
    }

    public final void place() {
        int v = 4;
        int v1 = 0;
        int v2 = 0;
        do {
        label_3:
            if(v == this.numrows && v1 == 0) {
                this.corner1(v2);
                ++v2;
            }
            if(v == this.numrows - 2 && v1 == 0 && this.numcols % 4 != 0) {
                this.corner2(v2);
                ++v2;
            }
            if(v == this.numrows - 2 && v1 == 0 && this.numcols % 8 == 4) {
                this.corner3(v2);
                ++v2;
            }
            if(v == this.numrows + 4 && v1 == 2 && this.numcols % 8 == 0) {
                this.corner4(v2);
                ++v2;
            }
            do {
                if(v < this.numrows && v1 >= 0 && !this.hasBit(v1, v)) {
                    this.utah(v, v1, v2);
                    ++v2;
                }
                v += -2;
                v1 += 2;
            }
            while(v >= 0 && v1 < this.numcols);
            int v3 = v + 1;
            int v4 = v1 + 3;
            do {
                if(v3 >= 0 && v4 < this.numcols && !this.hasBit(v4, v3)) {
                    this.utah(v3, v4, v2);
                    ++v2;
                }
                v3 += 2;
                v4 += -2;
            }
            while(v3 < this.numrows && v4 >= 0);
            v = v3 + 3;
            v1 = v4 + 1;
            int v5 = this.numrows;
            if(v < v5) {
                goto label_3;
            }
            int v6 = this.numcols;
        }
        while(v1 < v6);
        if(!this.hasBit(v6 - 1, v5 - 1)) {
            this.setBit(this.numcols - 1, this.numrows - 1, true);
            this.setBit(this.numcols - 2, this.numrows - 2, true);
        }
    }

    private void setBit(int v, int v1, boolean z) {
    }

    private void utah(int v, int v1, int v2) {
    }
}

