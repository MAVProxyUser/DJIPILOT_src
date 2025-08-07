package com.google.zxing.multi;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import java.util.List;
import java.util.Map;

public final class GenericMultipleBarcodeReader implements MultipleBarcodeReader {
    private static final int MAX_DEPTH;
    private static final int MIN_DIMENSION_TO_RECUR;
    private final Reader delegate;

    public GenericMultipleBarcodeReader(Reader reader0) {
    }

    @Override  // com.google.zxing.multi.MultipleBarcodeReader
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap0) throws NotFoundException {
    }

    @Override  // com.google.zxing.multi.MultipleBarcodeReader
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException {
    }

    private void doDecodeMultiple(BinaryBitmap binaryBitmap0, Map map0, List list0, int v, int v1, int v2) {
        int v8;
        int v7;
        float f6;
        int v3;
        Result result0;
        if(v2 > 4) {
            return;
        }
        try {
            result0 = this.delegate.decode(binaryBitmap0, map0);
        }
        catch(ReaderException unused_ex) {
            return;
        }
        for(Object object0: list0) {
            if(!((Result)object0).getText().equals(result0.getText())) {
                continue;
            }
            v3 = 1;
            goto label_10;
        }
        v3 = 0;
    label_10:
        if(v3 == 0) {
            list0.add(GenericMultipleBarcodeReader.translateResultPoints(result0, v, v1));
        }
        ResultPoint[] arr_resultPoint = result0.getResultPoints();
        if(arr_resultPoint != null && arr_resultPoint.length != 0) {
            int v4 = binaryBitmap0.getWidth();
            int v5 = binaryBitmap0.getHeight();
            float f = (float)v5;
            float f1 = 0.0f;
            float f2 = 0.0f;
            float f3 = (float)v4;
            for(int v6 = 0; v6 < arr_resultPoint.length; ++v6) {
                ResultPoint resultPoint0 = arr_resultPoint[v6];
                if(resultPoint0 != null) {
                    float f4 = resultPoint0.getX();
                    float f5 = resultPoint0.getY();
                    if((f4 < f3)) {
                        f3 = f4;
                    }
                    if((f5 < f)) {
                        f = f5;
                    }
                    if((f4 > f1)) {
                        f1 = f4;
                    }
                    if((f5 > f2)) {
                        f2 = f5;
                    }
                }
            }
            if((f3 > 100.0f)) {
                f6 = f;
                v7 = v5;
                v8 = v4;
                this.doDecodeMultiple(binaryBitmap0.crop(0, 0, ((int)f3), v5), map0, list0, v, v1, v2 + 1);
            }
            else {
                f6 = f;
                v7 = v5;
                v8 = v4;
            }
            if((f6 > 100.0f)) {
                this.doDecodeMultiple(binaryBitmap0.crop(0, 0, v8, ((int)f6)), map0, list0, v, v1, v2 + 1);
            }
            if((f1 < ((float)(v8 - 100)))) {
                this.doDecodeMultiple(binaryBitmap0.crop(((int)f1), 0, v8 - ((int)f1), v7), map0, list0, v + ((int)f1), v1, v2 + 1);
            }
            if((f2 < ((float)(v7 - 100)))) {
                this.doDecodeMultiple(binaryBitmap0.crop(0, ((int)f2), v8, v7 - ((int)f2)), map0, list0, v, v1 + ((int)f2), v2 + 1);
            }
        }
    }

    private static Result translateResultPoints(Result result0, int v, int v1) {
    }
}

