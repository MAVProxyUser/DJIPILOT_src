package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

public class FitCenter extends BitmapTransformation {
    public FitCenter(Context context0) {
        super(context0);
    }

    public FitCenter(BitmapPool bitmapPool0) {
        super(bitmapPool0);
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapPool bitmapPool0, Bitmap bitmap0, int v, int v1) {
    }

    @Override  // com.bumptech.glide.load.Transformation
    public String getId() {
        return "FitCenter.com.bumptech.glide.load.resource.bitmap";
    }
}

