package com.dji.industry.pilot.playback.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;

public class RotateTransformation extends BitmapTransformation {
    private float gmT;
    private boolean gmU;

    public RotateTransformation(Context context0, float f, boolean z) {
        super(context0);
        this.gmT = 0.0f;
        this.gmU = false;
        this.gmT = f;
        this.gmU = z;
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapPool bitmapPool0, Bitmap bitmap0, int v, int v1) {
        Matrix matrix0 = new Matrix();
        if(this.gmU) {
            float f = this.gmT;
            if((f > 0.0f)) {
                matrix0.postRotate(f);
                return Bitmap.createBitmap(bitmap0, 0, 0, bitmap0.getWidth(), bitmap0.getHeight(), matrix0, true);
            }
            matrix0.preRotate(f * -1.0f);
            return Bitmap.createBitmap(bitmap0, 0, 0, bitmap0.getWidth(), bitmap0.getHeight(), matrix0, true);
        }
        matrix0.setRotate(this.gmT);
        return Bitmap.createBitmap(bitmap0, 0, 0, bitmap0.getWidth(), bitmap0.getHeight(), matrix0, true);
    }

    @Override  // com.bumptech.glide.load.Transformation
    public String getId() {
    }
}

