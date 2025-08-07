package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.widget.ImageView;
import androidx.collection.LruCache;
import com.google.android.gms.internal.base.zak;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

public final class ImageManager {
    final class ImageReceiver extends ResultReceiver {
        private final Uri mUri;
        private final ArrayList zamq;
        private final ImageManager zamr;

        ImageReceiver(ImageManager imageManager0, Uri uri0) {
        }

        @Override  // android.os.ResultReceiver
        public final void onReceiveResult(int v, Bundle bundle0) {
        }

        static ArrayList zaa(ImageReceiver imageManager$ImageReceiver0) {
        }

        public final void zab(zaa zaa0) {
        }

        public final void zac(zaa zaa0) {
        }

        public final void zace() {
        }
    }

    public interface OnImageLoadedListener {
        void onImageLoaded(Uri arg1, Drawable arg2, boolean arg3);
    }

    static final class com.google.android.gms.common.images.ImageManager.zaa extends LruCache {
        @Override  // androidx.collection.LruCache
        public final void entryRemoved(boolean z, Object object0, Object object1, Object object2) {
        }

        @Override  // androidx.collection.LruCache
        public final int sizeOf(Object object0, Object object1) {
            Bitmap bitmap0 = (Bitmap)object1;
            return bitmap0.getHeight() * bitmap0.getRowBytes();
        }
    }

    final class zab implements Runnable {
        private final Uri mUri;
        private final ImageManager zamr;
        private final ParcelFileDescriptor zams;

        public zab(ImageManager imageManager0, Uri uri0, ParcelFileDescriptor parcelFileDescriptor0) {
        }

        @Override
        public final void run() {
        }
    }

    final class zac implements Runnable {
        private final ImageManager zamr;
        private final zaa zamt;

        public zac(ImageManager imageManager0, zaa zaa0) {
        }

        @Override
        public final void run() {
        }
    }

    final class zad implements Runnable {
        private final Bitmap mBitmap;
        private final Uri mUri;
        private final CountDownLatch zadr;
        private final ImageManager zamr;
        private boolean zamu;

        public zad(ImageManager imageManager0, Uri uri0, Bitmap bitmap0, boolean z, CountDownLatch countDownLatch0) {
        }

        @Override
        public final void run() {
        }
    }

    private final Context mContext;
    private final Handler mHandler;
    private static final Object zamh;
    private static HashSet zami;
    private static ImageManager zamj;
    private final ExecutorService zamk;
    private final com.google.android.gms.common.images.ImageManager.zaa zaml;
    private final zak zamm;
    private final Map zamn;
    private final Map zamo;
    private final Map zamp;

    static {
    }

    private ImageManager(Context context0, boolean z) {
    }

    public static ImageManager create(Context context0) {
    }

    public final void loadImage(ImageView imageView0, int v) {
    }

    public final void loadImage(ImageView imageView0, Uri uri0) {
    }

    public final void loadImage(ImageView imageView0, Uri uri0, int v) {
        com.google.android.gms.common.images.zac zac0 = new com.google.android.gms.common.images.zac(imageView0, uri0);
        zac0.zamx = v;
        this.zaa(zac0);
    }

    public final void loadImage(OnImageLoadedListener imageManager$OnImageLoadedListener0, Uri uri0) {
        this.zaa(new com.google.android.gms.common.images.zad(imageManager$OnImageLoadedListener0, uri0));
    }

    public final void loadImage(OnImageLoadedListener imageManager$OnImageLoadedListener0, Uri uri0, int v) {
    }

    static Bitmap zaa(ImageManager imageManager0, com.google.android.gms.common.images.zab zab0) {
    }

    private final Bitmap zaa(com.google.android.gms.common.images.zab zab0) {
        return this.zaml == null ? null : ((Bitmap)this.zaml.get(zab0));
    }

    static Map zaa(ImageManager imageManager0) {
    }

    private final void zaa(zaa zaa0) {
    }

    static Context zab(ImageManager imageManager0) {
    }

    static zak zac(ImageManager imageManager0) {
        return imageManager0.zamm;
    }

    static Object zacc() {
    }

    static HashSet zacd() {
    }

    static Map zad(ImageManager imageManager0) {
    }

    static Map zae(ImageManager imageManager0) {
        return imageManager0.zamo;
    }

    static ExecutorService zaf(ImageManager imageManager0) {
    }

    static Handler zag(ImageManager imageManager0) {
    }

    static com.google.android.gms.common.images.ImageManager.zaa zah(ImageManager imageManager0) {
        return imageManager0.zaml;
    }
}

