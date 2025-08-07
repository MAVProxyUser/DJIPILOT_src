package com.bumptech.glide.load.resource.transcode;

import android.content.Context;
import com.bumptech.glide.load.engine.Resource;

public class BitmapToGlideDrawableTranscoder implements ResourceTranscoder {
    private final GlideBitmapDrawableTranscoder bzR;

    public BitmapToGlideDrawableTranscoder(Context context0) {
        this(new GlideBitmapDrawableTranscoder(context0));
    }

    public BitmapToGlideDrawableTranscoder(GlideBitmapDrawableTranscoder glideBitmapDrawableTranscoder0) {
    }

    @Override  // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    @Override  // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public String getId() {
    }
}

