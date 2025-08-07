package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.resource.file.FileToStreamDecoder;
import com.bumptech.glide.provider.DataLoadProvider;

public class GifDrawableLoadProvider implements DataLoadProvider {
    private final StreamEncoder byJ;
    private final FileToStreamDecoder byK;
    private final GifResourceDecoder bzf;
    private final GifResourceEncoder bzg;

    public GifDrawableLoadProvider(Context context0, BitmapPool bitmapPool0) {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CA() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CB() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public Encoder CC() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceEncoder CD() {
    }
}

