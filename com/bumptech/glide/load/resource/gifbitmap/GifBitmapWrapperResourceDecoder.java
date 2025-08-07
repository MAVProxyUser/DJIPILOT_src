package com.bumptech.glide.load.resource.gifbitmap;

import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.model.ImageVideoWrapper;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.bitmap.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.IOException;
import java.io.InputStream;

public class GifBitmapWrapperResourceDecoder implements ResourceDecoder {
    static class BufferedStreamFactory {
        public InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, byte[] arr_b) {
        }
    }

    static class ImageTypeParser {
        public ImageType Wwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
        }
    }

    private final BitmapPool bqs;
    private static final ImageTypeParser bzE;
    private static final BufferedStreamFactory bzF;
    static final int bzG;
    private final ResourceDecoder bzH;
    private final ResourceDecoder bzI;
    private final ImageTypeParser bzJ;
    private final BufferedStreamFactory bzK;
    private String id;

    static {
    }

    public GifBitmapWrapperResourceDecoder(ResourceDecoder resourceDecoder0, ResourceDecoder resourceDecoder1, BitmapPool bitmapPool0) {
    }

    GifBitmapWrapperResourceDecoder(ResourceDecoder resourceDecoder0, ResourceDecoder resourceDecoder1, BitmapPool bitmapPool0, ImageTypeParser gifBitmapWrapperResourceDecoder$ImageTypeParser0, BufferedStreamFactory gifBitmapWrapperResourceDecoder$BufferedStreamFactory0) {
    }

    private GifBitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v, int v1) throws IOException {
        Resource resource0 = this.bzI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, v, v1);
        if(resource0 != null) {
            GifDrawable gifDrawable0 = (GifDrawable)resource0.get();
            return gifDrawable0.getFrameCount() <= 1 ? new GifBitmapWrapper(new BitmapResource(gifDrawable0.CP(), this.bqs), null) : new GifBitmapWrapper(null, resource0);
        }
        return null;
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) throws IOException {
    }

    private GifBitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageVideoWrapper imageVideoWrapper0, int v, int v1) throws IOException {
    }

    private GifBitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageVideoWrapper imageVideoWrapper0, int v, int v1, byte[] arr_b) throws IOException {
    }

    private GifBitmapWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageVideoWrapper imageVideoWrapper0, int v, int v1, byte[] arr_b) throws IOException {
    }

    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageVideoWrapper imageVideoWrapper0, int v, int v1) throws IOException {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public String getId() {
        if(this.id == null) {
            this.id = this.bzI.getId() + this.bzH.getId();
        }
        return this.id;
    }
}

