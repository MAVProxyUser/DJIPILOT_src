package com.bumptech.glide.load.model.stream;

import android.content.Context;
import com.bumptech.glide.load.data.ByteArrayFetcher;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;

public class StreamByteArrayLoader implements StreamModelLoader {
    public static class Factory implements ModelLoaderFactory {
        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public void Cu() {
        }

        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, GenericLoaderFactory genericLoaderFactory0) {
        }
    }

    private final String id;

    public StreamByteArrayLoader() {
    }

    public StreamByteArrayLoader(String s) {
    }

    @Override  // com.bumptech.glide.load.model.ModelLoader
    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        return new ByteArrayFetcher(arr_b, this.id);
    }
}

