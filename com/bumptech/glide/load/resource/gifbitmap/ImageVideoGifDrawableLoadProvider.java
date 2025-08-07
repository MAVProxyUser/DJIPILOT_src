package com.bumptech.glide.load.resource.gifbitmap;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.provider.DataLoadProvider;

public class ImageVideoGifDrawableLoadProvider implements DataLoadProvider {
    private final ResourceEncoder bvB;
    private final Encoder bvC;
    private final ResourceDecoder bvz;
    private final ResourceDecoder bzQ;

    public ImageVideoGifDrawableLoadProvider(DataLoadProvider dataLoadProvider0, DataLoadProvider dataLoadProvider1, BitmapPool bitmapPool0) {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CA() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CB() {
        return this.bzQ;
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public Encoder CC() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceEncoder CD() {
    }
}

