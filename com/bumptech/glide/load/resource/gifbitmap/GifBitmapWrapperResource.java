package com.bumptech.glide.load.resource.gifbitmap;

import com.bumptech.glide.load.engine.Resource;

public class GifBitmapWrapperResource implements Resource {
    private final GifBitmapWrapper bzD;

    public GifBitmapWrapperResource(GifBitmapWrapper gifBitmapWrapper0) {
        if(gifBitmapWrapper0 != null) {
            this.bzD = gifBitmapWrapper0;
            return;
        }
        throw new NullPointerException("Data must not be null");
    }

    public GifBitmapWrapper Dc() {
        return this.bzD;
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public Object get() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}

