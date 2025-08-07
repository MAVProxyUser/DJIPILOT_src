package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class StreamLocalUriFetcher extends LocalUriFetcher {
    public StreamLocalUriFetcher(Context context0, Uri uri0) {
    }

    @Override  // com.bumptech.glide.load.data.LocalUriFetcher
    protected void Illlllllllllllllll(Object object0) throws IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    protected InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, ContentResolver contentResolver0) throws FileNotFoundException {
        return contentResolver0.openInputStream(uri0);
    }

    @Override  // com.bumptech.glide.load.data.LocalUriFetcher
    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, ContentResolver contentResolver0) throws FileNotFoundException {
    }
}

