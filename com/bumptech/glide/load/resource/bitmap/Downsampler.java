package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.MarkEnforcingInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
import java.util.Set;

public abstract class Downsampler implements BitmapDecoder {
    private static final String TAG;
    private static final Set bya;
    private static final Queue byb;
    public static final Downsampler byc;
    public static final Downsampler byd;
    public static final Downsampler bye;
    private static final int byf;

    static {
    }

    private static BitmapFactory.Options Cz() {
    }

    protected abstract int Wwwwwwwwwwwwwww(int arg1, int arg2, int arg3, int arg4);

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) {
        boolean z;
        if(19 <= Build.VERSION.SDK_INT) {
            return true;
        }
        inputStream0.mark(0x400);
        try {
            ImageType imageHeaderParser$ImageType0 = new ImageHeaderParser(inputStream0).CF();
            z = Downsampler.bya.contains(imageHeaderParser$ImageType0);
        }
        catch(IOException iOException0) {
            try {
                if(Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot determine the image type from header", iOException0);
                }
            }
            catch(Throwable throwable0) {
                goto label_18;
            }
            try {
                inputStream0.reset();
                return false;
            }
            catch(IOException iOException1) {
            }
            if(Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot reset the input stream", iOException1);
            }
            return false;
        }
        catch(Throwable throwable0) {
            try {
            label_18:
                inputStream0.reset();
                throw throwable0;
            }
            catch(IOException iOException2) {
            }
            if(Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot reset the input stream", iOException2);
            }
            throw throwable0;
        }
        try {
            inputStream0.reset();
        }
        catch(IOException iOException3) {
            if(Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot reset the input stream", iOException3);
            }
        }
        return z;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }

    private static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkEnforcingInputStream markEnforcingInputStream0, RecyclableBufferedInputStream recyclableBufferedInputStream0, BitmapFactory.Options bitmapFactory$Options0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapFactory.Options bitmapFactory$Options0) {
    }

    private static Bitmap.Config Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, DecodeFormat decodeFormat0) {
        if(decodeFormat0 != DecodeFormat.ALWAYS_ARGB_8888 && decodeFormat0 != DecodeFormat.PREFER_ARGB_8888 && Build.VERSION.SDK_INT != 16) {
            boolean z = false;
            inputStream0.mark(0x400);
            try {
                z = new ImageHeaderParser(inputStream0).hasAlpha();
            }
            catch(IOException iOException0) {
                try {
                    if(Log.isLoggable("Downsampler", 5)) {
                        Log.w("Downsampler", "Cannot determine whether the image has alpha or not from header for format " + decodeFormat0, iOException0);
                    }
                }
                catch(Throwable throwable0) {
                    goto label_16;
                }
                try {
                    inputStream0.reset();
                    return Bitmap.Config.RGB_565;
                }
                catch(IOException iOException1) {
                }
                if(Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", iOException1);
                    return z ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                }
                return Bitmap.Config.RGB_565;
            }
            catch(Throwable throwable0) {
                try {
                label_16:
                    inputStream0.reset();
                    throw throwable0;
                }
                catch(IOException iOException2) {
                }
                if(Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Cannot reset the input stream", iOException2);
                }
                throw throwable0;
            }
            try {
                inputStream0.reset();
                return z ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            }
            catch(IOException iOException1) {
            }
            if(Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Cannot reset the input stream", iOException1);
                return z ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            }
            return z ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        }
        return Bitmap.Config.ARGB_8888;
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkEnforcingInputStream markEnforcingInputStream0, RecyclableBufferedInputStream recyclableBufferedInputStream0, BitmapFactory.Options bitmapFactory$Options0, BitmapPool bitmapPool0, int v, int v1, int v2, DecodeFormat decodeFormat0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapFactory.Options bitmapFactory$Options0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapFactory.Options bitmapFactory$Options0, Bitmap bitmap0) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) {
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.BitmapDecoder
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) throws Exception {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((InputStream)object0), bitmapPool0, v, v1, decodeFormat0);
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkEnforcingInputStream markEnforcingInputStream0, RecyclableBufferedInputStream recyclableBufferedInputStream0, BitmapFactory.Options bitmapFactory$Options0) {
        bitmapFactory$Options0.inJustDecodeBounds = true;
        Downsampler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(markEnforcingInputStream0, recyclableBufferedInputStream0, bitmapFactory$Options0);
        bitmapFactory$Options0.inJustDecodeBounds = false;
        return new int[]{bitmapFactory$Options0.outWidth, bitmapFactory$Options0.outHeight};
    }

    final class com.bumptech.glide.load.resource.bitmap.Downsampler.1 extends Downsampler {
        @Override  // com.bumptech.glide.load.resource.bitmap.Downsampler
        protected int Wwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        @Override  // com.bumptech.glide.load.resource.bitmap.Downsampler
        public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) throws Exception {
        }

        @Override  // com.bumptech.glide.load.resource.bitmap.BitmapDecoder
        public String getId() {
            return "AT_LEAST.com.bumptech.glide.load.data.bitmap";
        }
    }


    final class com.bumptech.glide.load.resource.bitmap.Downsampler.2 extends Downsampler {
        @Override  // com.bumptech.glide.load.resource.bitmap.Downsampler
        protected int Wwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        @Override  // com.bumptech.glide.load.resource.bitmap.Downsampler
        public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) throws Exception {
            return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((InputStream)object0), bitmapPool0, v, v1, decodeFormat0);
        }

        @Override  // com.bumptech.glide.load.resource.bitmap.BitmapDecoder
        public String getId() {
            return "AT_MOST.com.bumptech.glide.load.data.bitmap";
        }
    }


    final class com.bumptech.glide.load.resource.bitmap.Downsampler.3 extends Downsampler {
        @Override  // com.bumptech.glide.load.resource.bitmap.Downsampler
        protected int Wwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        @Override  // com.bumptech.glide.load.resource.bitmap.Downsampler
        public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) throws Exception {
        }

        @Override  // com.bumptech.glide.load.resource.bitmap.BitmapDecoder
        public String getId() {
        }
    }

}

