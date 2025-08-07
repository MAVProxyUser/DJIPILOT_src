package com.google.zxing.pdf417.encoder;

import com.google.zxing.WriterException;
import java.nio.charset.Charset;

public final class PDF417 {
    private static final int[][] CODEWORD_TABLE;
    private static final float DEFAULT_MODULE_WIDTH;
    private static final float HEIGHT;
    private static final float PREFERRED_RATIO;
    private static final int START_PATTERN;
    private static final int STOP_PATTERN;
    private BarcodeMatrix barcodeMatrix;
    private boolean compact;
    private Compaction compaction;
    private Charset encoding;
    private int maxCols;
    private int maxRows;
    private int minCols;
    private int minRows;

    static {
    }

    public PDF417() {
        this(false);
    }

    public PDF417(boolean z) {
    }

    private static int calculateNumberOfRows(int v, int v1, int v2) {
    }

    private int[] determineDimensions(int v, int v1) throws WriterException {
        int v2 = this.minCols;
        float f = 0.0f;
        int[] arr_v = null;
        while(v2 <= this.maxCols) {
            int v3 = PDF417.calculateNumberOfRows(v, v1, v2);
            if(v3 < this.minRows) {
                break;
            }
            if(v3 <= this.maxRows) {
                float f1 = ((float)(v2 * 17 + 69)) * 0.357f / (((float)v3) * 2.0f);
                if(arr_v == null || Math.abs(f1 - 3.0f) <= Math.abs(f - 3.0f)) {
                    arr_v = new int[]{v2, v3};
                    f = f1;
                }
            }
            ++v2;
        }
        if(arr_v == null) {
            int v4 = PDF417.calculateNumberOfRows(v, v1, this.minCols);
            int v5 = this.minRows;
            if(v4 < v5) {
                arr_v = new int[]{this.minCols, v5};
            }
        }
        if(arr_v != null) {
            return arr_v;
        }
        throw new WriterException("Unable to fit message in columns");
    }

    private static void encodeChar(int v, int v1, BarcodeRow barcodeRow0) {
    }

    private void encodeLowLevel(CharSequence charSequence0, int v, int v1, int v2, BarcodeMatrix barcodeMatrix0) {
        int v7;
        int v6;
        int v5;
        int v3 = 0;
        for(int v4 = 0; v3 < v1; v4 = v9) {
            barcodeMatrix0.startRow();
            PDF417.encodeChar(0x1FEA8, 17, barcodeMatrix0.getCurrentRow());
            if(v3 % 3 == 0) {
                v5 = v3 / 3 * 30;
                v6 = (v1 - 1) / 3 + v5;
                v7 = v - 1;
            }
            else if(v3 % 3 == 1) {
                v5 = v3 / 3 * 30;
                v6 = v2 * 3 + v5 + (v1 - 1) % 3;
                v7 = (v1 - 1) / 3;
            }
            else {
                int v8 = v3 / 3 * 30;
                v6 = v - 1 + v8;
                v5 = v8 + v2 * 3;
                v7 = (v1 - 1) % 3;
            }
            BarcodeRow barcodeRow0 = barcodeMatrix0.getCurrentRow();
            PDF417.encodeChar(PDF417.CODEWORD_TABLE[v3 % 3][v6], 17, barcodeRow0);
            int v9 = v4;
            for(int v10 = 0; v10 < v; ++v10) {
                int[] arr_v = PDF417.CODEWORD_TABLE[v3 % 3];
                PDF417.encodeChar(arr_v[charSequence0.charAt(v9)], 17, barcodeMatrix0.getCurrentRow());
                ++v9;
            }
            if(this.compact) {
                PDF417.encodeChar(0x3FA29, 1, barcodeMatrix0.getCurrentRow());
            }
            else {
                BarcodeRow barcodeRow1 = barcodeMatrix0.getCurrentRow();
                PDF417.encodeChar(PDF417.CODEWORD_TABLE[v3 % 3][v5 + v7], 17, barcodeRow1);
                PDF417.encodeChar(0x3FA29, 18, barcodeMatrix0.getCurrentRow());
            }
            ++v3;
        }
    }

    public void generateBarcodeLogic(String s, int v) throws WriterException {
    }

    public BarcodeMatrix getBarcodeMatrix() {
        return this.barcodeMatrix;
    }

    private static int getNumberOfPadCodewords(int v, int v1, int v2, int v3) {
    }

    public void setCompact(boolean z) {
    }

    public void setCompaction(Compaction compaction0) {
    }

    public void setDimensions(int v, int v1, int v2, int v3) {
    }

    public void setEncoding(Charset charset0) {
    }
}

