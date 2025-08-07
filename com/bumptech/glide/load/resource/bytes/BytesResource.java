package com.bumptech.glide.load.resource.bytes;

import com.bumptech.glide.load.engine.Resource;

public class BytesResource implements Resource {
    private final byte[] bytes;

    public BytesResource(byte[] arr_b) {
    }

    public byte[] CN() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public Object get() {
        return this.CN();
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}

