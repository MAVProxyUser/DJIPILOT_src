package com.bumptech.glide.load.model.file_descriptor;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.UriLoader;

public class FileDescriptorUriLoader extends UriLoader implements FileDescriptorModelLoader {
    public static class Factory implements ModelLoaderFactory {
        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public void Cu() {
        }

        @Override  // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, GenericLoaderFactory genericLoaderFactory0) {
        }
    }

    public FileDescriptorUriLoader(Context context0) {
    }

    public FileDescriptorUriLoader(Context context0, ModelLoader modelLoader0) {
        super(context0, modelLoader0);
    }

    @Override  // com.bumptech.glide.load.model.UriLoader
    public DataFetcher Wwwwwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    @Override  // com.bumptech.glide.load.model.UriLoader
    public DataFetcher Wwwwwwwwwwwwwwwww(Context context0, String s) {
    }
}

