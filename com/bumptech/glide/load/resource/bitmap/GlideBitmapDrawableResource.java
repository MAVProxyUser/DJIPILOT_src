package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.util.Util;

public class GlideBitmapDrawableResource extends DrawableResource {
    private final BitmapPool bqs;

    public GlideBitmapDrawableResource(GlideBitmapDrawable glideBitmapDrawable0, BitmapPool bitmapPool0) {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return Util.Wwwwwwww(((GlideBitmapDrawable)this.byP).getBitmap());
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}

