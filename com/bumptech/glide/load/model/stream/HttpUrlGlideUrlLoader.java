package com.bumptech.glide.load.model.stream;

import android.content.Context;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.HttpUrlFetcher;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;

public class HttpUrlGlideUrlLoader implements ModelLoader {
    public static class Factory implements ModelLoaderFactory {
        private final ModelCache bxT;

        public Factory() {
            this.bxT = new ModelCache(500);
        }

        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public void Cu() {
        }

        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, GenericLoaderFactory genericLoaderFactory0) {
        }
    }

    private final ModelCache bxT;

    public HttpUrlGlideUrlLoader() {
        this(null);
    }

    public HttpUrlGlideUrlLoader(ModelCache modelCache0) {
    }

    @Override  // com.bumptech.glide.load.model.ModelLoader
    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GlideUrl glideUrl0, int v, int v1) {
        ModelCache modelCache0 = this.bxT;
        if(modelCache0 != null) {
            GlideUrl glideUrl1 = (GlideUrl)modelCache0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(glideUrl0, 0, 0);
            if(glideUrl1 == null) {
                this.bxT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(glideUrl0, 0, 0, glideUrl0);
                return new HttpUrlFetcher(glideUrl0);
            }
            glideUrl0 = glideUrl1;
        }
        return new HttpUrlFetcher(glideUrl0);
    }
}

