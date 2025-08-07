package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

public class BitmapResource implements Resource {
    private final Bitmap bitmap;
    private final BitmapPool bqs;

    public BitmapResource(Bitmap bitmap0, BitmapPool bitmapPool0) {
    }

    public static BitmapResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, BitmapPool bitmapPool0) {
    }

    public Bitmap get() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public Object get() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
        if(!this.bqs.Wwwwwwwwwwwwww(this.bitmap)) {
            this.bitmap.recycle();
        }
    }
}

