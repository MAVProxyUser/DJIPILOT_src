package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;

public class FileDescriptorBitmapDecoder implements ResourceDecoder {
    private final BitmapPool bqs;
    private DecodeFormat bqu;
    private final VideoBitmapDecoder byi;

    public FileDescriptorBitmapDecoder(Context context0) {
    }

    public FileDescriptorBitmapDecoder(Context context0, DecodeFormat decodeFormat0) {
    }

    public FileDescriptorBitmapDecoder(BitmapPool bitmapPool0, DecodeFormat decodeFormat0) {
    }

    public FileDescriptorBitmapDecoder(VideoBitmapDecoder videoBitmapDecoder0, BitmapPool bitmapPool0, DecodeFormat decodeFormat0) {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) throws IOException {
    }

    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParcelFileDescriptor parcelFileDescriptor0, int v, int v1) throws IOException {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public String getId() {
    }
}

