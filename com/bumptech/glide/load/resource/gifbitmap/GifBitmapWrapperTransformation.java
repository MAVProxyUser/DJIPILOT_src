package com.bumptech.glide.load.resource.gifbitmap;

import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

public class GifBitmapWrapperTransformation implements Transformation {
    private final Transformation bzO;
    private final Transformation bzP;

    GifBitmapWrapperTransformation(Transformation transformation0, Transformation transformation1) {
        this.bzO = transformation0;
        this.bzP = transformation1;
    }

    public GifBitmapWrapperTransformation(BitmapPool bitmapPool0, Transformation transformation0) {
    }

    @Override  // com.bumptech.glide.load.Transformation
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0, int v, int v1) {
    }

    @Override  // com.bumptech.glide.load.Transformation
    public String getId() {
    }
}

