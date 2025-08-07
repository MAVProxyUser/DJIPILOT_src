package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import com.bumptech.glide.Priority;
import java.io.IOException;

public abstract class AssetPathFetcher implements DataFetcher {
    private static final String TAG;
    private final AssetManager assetManager;
    private final String buq;
    private Object data;

    public AssetPathFetcher(AssetManager assetManager0, String s) {
    }

    protected abstract void Illlllllllllllllll(Object arg1) throws IOException;

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
    }

    protected abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetManager arg1, String arg2) throws IOException;

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public String getId() {
    }
}

