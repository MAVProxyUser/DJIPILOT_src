package com.bumptech.glide.load.model.stream;

import android.content.Context;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.Headers;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;

public abstract class BaseGlideUrlLoader implements StreamModelLoader {
    private final ModelLoader bxS;
    private final ModelCache bxT;

    public BaseGlideUrlLoader(Context context0) {
    }

    public BaseGlideUrlLoader(Context context0, ModelCache modelCache0) {
    }

    public BaseGlideUrlLoader(ModelLoader modelLoader0) {
    }

    public BaseGlideUrlLoader(ModelLoader modelLoader0, ModelCache modelCache0) {
    }

    protected Headers Wwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    protected abstract String Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);

    @Override  // com.bumptech.glide.load.model.ModelLoader
    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }
}

