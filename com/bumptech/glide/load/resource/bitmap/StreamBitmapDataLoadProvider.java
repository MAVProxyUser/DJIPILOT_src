package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.resource.file.FileToStreamDecoder;
import com.bumptech.glide.provider.DataLoadProvider;

public class StreamBitmapDataLoadProvider implements DataLoadProvider {
    private final StreamBitmapDecoder byI;
    private final StreamEncoder byJ;
    private final FileToStreamDecoder byK;
    private final BitmapEncoder byh;

    public StreamBitmapDataLoadProvider(BitmapPool bitmapPool0, DecodeFormat decodeFormat0) {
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
        return this.byh;
    }
}

