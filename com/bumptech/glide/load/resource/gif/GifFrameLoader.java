package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.GenericRequestBuilder;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.UUID;

class GifFrameLoader {
    static class DelayTarget extends SimpleTarget {
        private final long bzo;
        private Bitmap bzp;
        private final Handler handler;
        private final int index;

        public DelayTarget(Handler handler0, int v, long v1) {
            this.handler = handler0;
            this.index = v;
            this.bzo = v1;
        }

        public Bitmap CX() {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DelayTarget gifFrameLoader$DelayTarget0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, GlideAnimation glideAnimation0) {
        }

        @Override  // com.bumptech.glide.request.target.Target
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
        }
    }

    public interface FrameCallback {
        void ei(int arg1);
    }

    class FrameLoaderCallback implements Handler.Callback {
        public static final int bzq;
        public static final int bzr;
        final GifFrameLoader bzs;

        private FrameLoaderCallback(GifFrameLoader gifFrameLoader0) {
        }

        FrameLoaderCallback(GifFrameLoader gifFrameLoader0, com.bumptech.glide.load.resource.gif.GifFrameLoader.1 gifFrameLoader$10) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

    static class FrameSignature implements Key {
        private final UUID uuid;

        public FrameSignature() {
        }

        FrameSignature(UUID uUID0) {
        }

        @Override  // com.bumptech.glide.load.Key
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageDigest messageDigest0) throws UnsupportedEncodingException {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override  // com.bumptech.glide.load.Key
        public boolean equals(Object object0) {
        }

        @Override  // com.bumptech.glide.load.Key
        public int hashCode() {
            return this.uuid.hashCode();
        }
    }

    private final FrameCallback bzi;
    private final GifDecoder bzj;
    private boolean bzk;
    private GenericRequestBuilder bzl;
    private DelayTarget bzm;
    private boolean bzn;
    private final Handler handler;
    private boolean isRunning;

    public GifFrameLoader(Context context0, FrameCallback gifFrameLoader$FrameCallback0, GifDecoder gifDecoder0, int v, int v1) {
    }

    GifFrameLoader(FrameCallback gifFrameLoader$FrameCallback0, GifDecoder gifDecoder0, Handler handler0, GenericRequestBuilder genericRequestBuilder0) {
        this.isRunning = false;
        this.bzk = false;
        if(handler0 == null) {
            handler0 = new Handler(Looper.getMainLooper(), new FrameLoaderCallback(this, null));
        }
        this.bzi = gifFrameLoader$FrameCallback0;
        this.bzj = gifDecoder0;
        this.handler = handler0;
        this.bzl = genericRequestBuilder0;
    }

    public Bitmap CV() {
    }

    private void CW() {
    }

    private static GenericRequestBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, GifDecoder gifDecoder0, int v, int v1, BitmapPool bitmapPool0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transformation transformation0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DelayTarget gifFrameLoader$DelayTarget0) {
    }

    public void clear() {
    }

    public void start() {
        if(this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.bzn = false;
        this.CW();
    }

    public void stop() {
    }

    class com.bumptech.glide.load.resource.gif.GifFrameLoader.1 {
    }

}

