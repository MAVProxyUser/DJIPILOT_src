package com.dji.scan.qr;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import java.util.Map;

public class BarcodeResult {
    private static final float hjq;
    private static final float hjr;
    protected Result hjs;
    protected SourceData hjt;
    private final int hju;

    public BarcodeResult(Result result0, SourceData sourceData0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, ResultPoint resultPoint0, ResultPoint resultPoint1, int v) {
    }

    public Result cab() {
        return this.hjs;
    }

    public int cac() {
    }

    public BarcodeFormat getBarcodeFormat() {
    }

    public Bitmap getBitmap() {
        return this.hjt.zd(2);
    }

    public byte[] getRawBytes() {
    }

    public Map getResultMetadata() {
    }

    public ResultPoint[] getResultPoints() {
    }

    public String getText() {
    }

    public long getTimestamp() {
        return this.hjs.getTimestamp();
    }

    @Override
    public String toString() {
    }

    public Bitmap za(int v) {
        Bitmap bitmap0 = this.getBitmap();
        ResultPoint[] arr_resultPoint = this.hjs.getResultPoints();
        if(arr_resultPoint != null && arr_resultPoint.length > 0 && bitmap0 != null) {
            Bitmap bitmap1 = Bitmap.createBitmap(bitmap0.getWidth(), bitmap0.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas0 = new Canvas(bitmap1);
            canvas0.drawBitmap(bitmap0, 0.0f, 0.0f, null);
            Paint paint0 = new Paint();
            paint0.setColor(v);
            if(arr_resultPoint.length == 2) {
                paint0.setStrokeWidth(4.0f);
                BarcodeResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, arr_resultPoint[0], arr_resultPoint[1], 2);
                return bitmap1;
            }
            if(arr_resultPoint.length == 4 && (this.hjs.getBarcodeFormat() == BarcodeFormat.UPC_A || this.hjs.getBarcodeFormat() == BarcodeFormat.EAN_13)) {
                BarcodeResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, arr_resultPoint[0], arr_resultPoint[1], 2);
                BarcodeResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, arr_resultPoint[2], arr_resultPoint[3], 2);
                return bitmap1;
            }
            paint0.setStrokeWidth(10.0f);
            for(int v1 = 0; v1 < arr_resultPoint.length; ++v1) {
                ResultPoint resultPoint0 = arr_resultPoint[v1];
                if(resultPoint0 != null) {
                    canvas0.drawPoint(resultPoint0.getX() / 2.0f, resultPoint0.getY() / 2.0f, paint0);
                }
            }
            return bitmap1;
        }
        return bitmap0;
    }
}

