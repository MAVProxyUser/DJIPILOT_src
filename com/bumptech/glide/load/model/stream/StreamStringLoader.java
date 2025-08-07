package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.StringLoader;
import java.io.InputStream;

public class StreamStringLoader extends StringLoader implements StreamModelLoader {
    public static class Factory implements ModelLoaderFactory {
        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public void Cu() {
        }

        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, GenericLoaderFactory genericLoaderFactory0) {
            return new StreamStringLoader(genericLoaderFactory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri.class, InputStream.class));
        }
    }

    public StreamStringLoader(Context context0) {
    }

    public StreamStringLoader(ModelLoader modelLoader0) {
    }
}

