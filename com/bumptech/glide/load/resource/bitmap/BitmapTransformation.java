package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

public abstract class BitmapTransformation implements Transformation {
    private BitmapPool bqs;

    public BitmapTransformation(Context context0) {
    }

    public BitmapTransformation(BitmapPool bitmapPool0) {
    }

    protected abstract Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapPool arg1, Bitmap arg2, int arg3, int arg4);

    @Override  // com.bumptech.glide.load.Transformation
    public final Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0, int v, int v1) {
    }
}

