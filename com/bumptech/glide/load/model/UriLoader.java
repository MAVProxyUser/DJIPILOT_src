package com.bumptech.glide.load.model;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.data.DataFetcher;

public abstract class UriLoader implements ModelLoader {
    private final ModelLoader bxQ;
    private final Context context;

    public UriLoader(Context context0, ModelLoader modelLoader0) {
    }

    private static boolean Cccc(String s) {
    }

    protected abstract DataFetcher Wwwwwwwwwwwwwwwww(Context arg1, Uri arg2);

    protected abstract DataFetcher Wwwwwwwwwwwwwwwww(Context arg1, String arg2);

    @Override  // com.bumptech.glide.load.model.ModelLoader
    public DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    public final DataFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, int v, int v1) {
        String s = uri0.getScheme();
        if(UriLoader.Cccc(s)) {
            return AssetUriParser.Wwwwwwwwwwwwwwww(uri0) ? this.Wwwwwwwwwwwwwwwww(this.context, AssetUriParser.Wwwwwwwwwwwwwww(uri0)) : this.Wwwwwwwwwwwwwwwww(this.context, uri0);
        }
        return this.bxQ == null || !"http".equals(s) && !"https".equals(s) ? null : this.bxQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new GlideUrl(uri0.toString()), v, v1);
    }
}

