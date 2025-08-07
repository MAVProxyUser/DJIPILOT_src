package com.bumptech.glide.load.resource.gifbitmap;

import com.bumptech.glide.load.engine.Resource;

public class GifBitmapWrapper {
    private final Resource bzB;
    private final Resource bzC;

    public GifBitmapWrapper(Resource resource0, Resource resource1) {
        if(resource0 != null && resource1 != null) {
            throw new IllegalArgumentException("Can only contain either a bitmap resource or a gif resource, not both");
        }
        if(resource0 == null && resource1 == null) {
            throw new IllegalArgumentException("Must contain either a bitmap resource or a gif resource");
        }
        this.bzC = resource0;
        this.bzB = resource1;
    }

    public Resource Da() {
    }

    public Resource Db() {
        return this.bzB;
    }

    public int getSize() {
    }
}

