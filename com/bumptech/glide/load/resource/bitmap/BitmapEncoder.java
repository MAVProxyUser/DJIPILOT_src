package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.OutputStream;

public class BitmapEncoder implements ResourceEncoder {
    private static final String TAG;
    private static final int bxY;
    private Bitmap.CompressFormat bxZ;
    private int quality;

    public BitmapEncoder() {
    }

    public BitmapEncoder(Bitmap.CompressFormat bitmap$CompressFormat0, int v) {
        this.bxZ = bitmap$CompressFormat0;
        this.quality = v;
    }

    private Bitmap.CompressFormat Wwwwwwwwwww(Bitmap bitmap0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0, OutputStream outputStream0) {
    }

    @Override  // com.bumptech.glide.load.Encoder
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, OutputStream outputStream0) {
    }

    @Override  // com.bumptech.glide.load.Encoder
    public String getId() {
    }
}

