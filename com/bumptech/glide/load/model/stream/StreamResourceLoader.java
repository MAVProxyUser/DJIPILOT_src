package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ResourceLoader;

public class StreamResourceLoader extends ResourceLoader implements StreamModelLoader {
    public static class Factory implements ModelLoaderFactory {
        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public void Cu() {
        }

        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, GenericLoaderFactory genericLoaderFactory0) {
        }
    }

    public StreamResourceLoader(Context context0) {
        this(context0, Glide.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri.class, context0));
    }

    public StreamResourceLoader(Context context0, ModelLoader modelLoader0) {
    }
}

