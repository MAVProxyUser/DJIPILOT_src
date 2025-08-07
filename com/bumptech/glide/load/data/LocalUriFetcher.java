package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.Priority;
import java.io.FileNotFoundException;
import java.io.IOException;

public abstract class LocalUriFetcher implements DataFetcher {
    private static final String TAG;
    private final Context context;
    private Object data;
    private final Uri uri;

    public LocalUriFetcher(Context context0, Uri uri0) {
    }

    protected abstract void Illlllllllllllllll(Object arg1) throws IOException;

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
    }

    protected abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri arg1, ContentResolver arg2) throws FileNotFoundException;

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

