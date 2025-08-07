package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.net.Uri;

public class SkiaImageDecoder implements ImageDecoder {
    private static final String ASSET_PREFIX;
    private static final String FILE_PREFIX;
    private static final String RESOURCE_PREFIX;
    private final Bitmap.Config bitmapConfig;

    public SkiaImageDecoder() {
    }

    public SkiaImageDecoder(Bitmap.Config bitmap$Config0) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageDecoder
    public Bitmap decode(Context context0, Uri uri0) throws Exception {
    }
}

