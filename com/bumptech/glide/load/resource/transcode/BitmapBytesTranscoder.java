package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap.CompressFormat;
import com.bumptech.glide.load.engine.Resource;

public class BitmapBytesTranscoder implements ResourceTranscoder {
    private final Bitmap.CompressFormat bxZ;
    private final int quality;

    public BitmapBytesTranscoder() {
    }

    public BitmapBytesTranscoder(Bitmap.CompressFormat bitmap$CompressFormat0, int v) {
        this.bxZ = bitmap$CompressFormat0;
        this.quality = v;
    }

    @Override  // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    @Override  // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public String getId() {
        return "BitmapBytesTranscoder.com.bumptech.glide.load.resource.transcode";
    }
}

