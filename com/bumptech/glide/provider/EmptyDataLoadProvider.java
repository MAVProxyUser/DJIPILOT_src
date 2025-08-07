package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;

public class EmptyDataLoadProvider implements DataLoadProvider {
    private static final DataLoadProvider bAw;

    static {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CA() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceDecoder CB() {
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public Encoder CC() {
        return null;
    }

    @Override  // com.bumptech.glide.provider.DataLoadProvider
    public ResourceEncoder CD() {
    }

    public static DataLoadProvider Dq() {
    }
}

