package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.resource.drawable.DrawableResource;

public class GifDrawableResource extends DrawableResource {
    public GifDrawableResource(GifDrawable gifDrawable0) {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
        ((GifDrawable)this.byP).stop();
        ((GifDrawable)this.byP).recycle();
    }
}

