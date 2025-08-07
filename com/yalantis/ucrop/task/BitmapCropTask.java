package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.os.AsyncTask;
import android.util.Log;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.util.FileUtils;
import com.yalantis.ucrop.util.ImageHeaderParser;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;

public class BitmapCropTask extends AsyncTask {
    private static final String TAG;
    private final Bitmap.CompressFormat iNX;
    private final int iNY;
    private final int iOg;
    private final int iOh;
    private final String iOi;
    private final String iOj;
    private final ExifInfo iOk;
    private final RectF iOo;
    private final RectF iOp;
    private float iOq;
    private float iOr;
    private Bitmap iOs;
    private final BitmapCropCallback iOt;
    private int iOu;
    private int iOv;
    private final WeakReference mContext;

    public BitmapCropTask(Context context0, Bitmap bitmap0, ImageState imageState0, CropParameters cropParameters0, BitmapCropCallback bitmapCropCallback0) {
    }

    private void Illlllllllllllllllllllllllll(Bitmap bitmap0) throws FileNotFoundException {
    }

    protected Throwable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
    }

    private boolean bG(int v, int v1) {
    }

    private boolean cMb() throws IOException {
        if(this.iOg > 0 && this.iOh > 0) {
            float f = this.iOo.width() / this.iOq;
            float f1 = this.iOo.height() / this.iOq;
            if(((f > ((float)this.iOg))) || ((f1 > ((float)this.iOh)))) {
                float f2 = Math.min(((float)this.iOg) / f, ((float)this.iOh) / f1);
                Bitmap bitmap0 = Bitmap.createScaledBitmap(this.iOs, Math.round(((float)this.iOs.getWidth()) * f2), Math.round(((float)this.iOs.getHeight()) * f2), false);
                Bitmap bitmap1 = this.iOs;
                if(bitmap1 != bitmap0) {
                    bitmap1.recycle();
                }
                this.iOs = bitmap0;
                this.iOq /= f2;
            }
        }
        if(this.iOr != 0.0f) {
            Matrix matrix0 = new Matrix();
            matrix0.setRotate(this.iOr, ((float)(this.iOs.getWidth() / 2)), ((float)(this.iOs.getHeight() / 2)));
            Bitmap bitmap2 = Bitmap.createBitmap(this.iOs, 0, 0, this.iOs.getWidth(), this.iOs.getHeight(), matrix0, true);
            Bitmap bitmap3 = this.iOs;
            if(bitmap3 != bitmap2) {
                bitmap3.recycle();
            }
            this.iOs = bitmap2;
        }
        int v = Math.round((this.iOo.top - this.iOp.top) / this.iOq);
        int v1 = Math.round((this.iOo.left - this.iOp.left) / this.iOq);
        this.iOu = Math.round(this.iOo.width() / this.iOq);
        this.iOv = Math.round(this.iOo.height() / this.iOq);
        boolean z = this.bG(this.iOu, this.iOv);
        Log.i("BitmapCropTask", "Should crop: " + z);
        if(z) {
            ExifInterface exifInterface0 = new ExifInterface(this.iOi);
            this.Illlllllllllllllllllllllllll(Bitmap.createBitmap(this.iOs, v1, v, this.iOu, this.iOv));
            if(this.iNX.equals(Bitmap.CompressFormat.JPEG)) {
                ImageHeaderParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exifInterface0, this.iOu, this.iOv, this.iOj);
            }
            return true;
        }
        FileUtils.Illllllllllll(this.iOi, this.iOj);
        return false;
    }

    @Override  // android.os.AsyncTask
    protected Object doInBackground(Object[] arr_object) {
    }

    @Override  // android.os.AsyncTask
    protected void onPostExecute(Object object0) {
    }
}

