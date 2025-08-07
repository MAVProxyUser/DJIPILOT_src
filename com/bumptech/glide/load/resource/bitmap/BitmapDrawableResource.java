package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableResource;

public class BitmapDrawableResource extends DrawableResource {
    private final BitmapPool bqs;

    public BitmapDrawableResource(BitmapDrawable bitmapDrawable0, BitmapPool bitmapPool0) {
        super(bitmapDrawable0);
        this.bqs = bitmapPool0;
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}

