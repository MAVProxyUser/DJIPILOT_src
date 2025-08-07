package com.google.zxing.datamatrix;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.DefaultPlacement;
import com.google.zxing.datamatrix.encoder.SymbolInfo;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import java.util.Map;

public final class DataMatrixWriter implements Writer {
    private static BitMatrix convertByteMatrixToBitMatrix(ByteMatrix byteMatrix0) {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1) {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) {
    }

    private static BitMatrix encodeLowLevel(DefaultPlacement defaultPlacement0, SymbolInfo symbolInfo0) {
        int v = symbolInfo0.getSymbolDataWidth();
        int v1 = symbolInfo0.getSymbolDataHeight();
        ByteMatrix byteMatrix0 = new ByteMatrix(symbolInfo0.getSymbolWidth(), symbolInfo0.getSymbolHeight());
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 % symbolInfo0.matrixHeight == 0) {
                int v5 = 0;
                for(int v4 = 0; v4 < symbolInfo0.getSymbolWidth(); ++v4) {
                    byteMatrix0.set(v5, v3, v4 % 2 == 0);
                    ++v5;
                }
                ++v3;
            }
            int v7 = 0;
            for(int v6 = 0; v6 < v; ++v6) {
                if(v6 % symbolInfo0.matrixWidth == 0) {
                    byteMatrix0.set(v7, v3, true);
                    ++v7;
                }
                byteMatrix0.set(v7, v3, defaultPlacement0.getBit(v6, v2));
                ++v7;
                if(v6 % symbolInfo0.matrixWidth == symbolInfo0.matrixWidth - 1) {
                    byteMatrix0.set(v7, v3, v2 % 2 == 0);
                    ++v7;
                }
            }
            ++v3;
            if(v2 % symbolInfo0.matrixHeight == symbolInfo0.matrixHeight - 1) {
                int v9 = 0;
                for(int v8 = 0; v8 < symbolInfo0.getSymbolWidth(); ++v8) {
                    byteMatrix0.set(v9, v3, true);
                    ++v9;
                }
                ++v3;
            }
        }
        return DataMatrixWriter.convertByteMatrixToBitMatrix(byteMatrix0);
    }
}

