package net.tsz.afinal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import net.tsz.afinal.bitmap.core.BitmapCache;
import net.tsz.afinal.bitmap.core.BitmapDisplayConfig;
import net.tsz.afinal.bitmap.core.BitmapProcess;
import net.tsz.afinal.bitmap.display.Displayer;
import net.tsz.afinal.bitmap.download.Downloader;
import net.tsz.afinal.core.AsyncTask;

public class FinalBitmap {
    static class AsyncDrawable extends BitmapDrawable {
        private final WeakReference bitmapWorkerTaskReference;

        public AsyncDrawable(Resources resources0, Bitmap bitmap0, BitmapLoadAndDisplayTask finalBitmap$BitmapLoadAndDisplayTask0) {
        }

        public BitmapLoadAndDisplayTask ewD() {
        }
    }

    class BitmapLoadAndDisplayTask extends AsyncTask {
        private Object data;
        private final WeakReference imageViewReference;
        final FinalBitmap nJo;
        private final BitmapDisplayConfig nJp;

        public BitmapLoadAndDisplayTask(View view0, BitmapDisplayConfig bitmapDisplayConfig0) {
            this.imageViewReference = new WeakReference(view0);
            this.nJp = bitmapDisplayConfig0;
        }

        static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapLoadAndDisplayTask finalBitmap$BitmapLoadAndDisplayTask0) {
        }

        protected Bitmap doInBackground(Object[] arr_object) {
            this.data = arr_object[0];
            String s = String.valueOf(this.data);
            Object object0 = FinalBitmap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap.this);
            __monitor_enter(object0);
            try {
                while(true) {
                label_4:
                    if(!FinalBitmap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap.this)) {
                        goto label_9;
                    }
                    boolean z = this.isCancelled();
                    break;
                }
            }
            catch(Throwable throwable0) {
                goto label_12;
            }
            if(!z) {
                try {
                    FinalBitmap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap.this).wait();
                }
                catch(InterruptedException unused_ex) {
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                goto label_4;
            }
            try {
            label_9:
                __monitor_exit(object0);
                goto label_14;
            label_12:
                __monitor_exit(object0);
            }
            catch(Throwable throwable0) {
                goto label_12;
            }
            throw throwable0;
        label_14:
            Bitmap bitmap0 = (this.isCancelled()) || this.getAttachedImageView() == null || (FinalBitmap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap.this)) ? null : FinalBitmap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap.this, s, this.nJp);
            if(bitmap0 != null) {
                FinalBitmap.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap.this).addToMemoryCache(s, bitmap0);
            }
            return bitmap0;
        }

        @Override  // net.tsz.afinal.core.AsyncTask
        public Object doInBackground(Object[] arr_object) {
        }

        private View getAttachedImageView() {
        }

        protected void onCancelled(Bitmap bitmap0) {
        }

        @Override  // net.tsz.afinal.core.AsyncTask
        public void onCancelled(Object object0) {
            this.onCancelled(((Bitmap)object0));
        }

        protected void onPostExecute(Bitmap bitmap0) {
        }

        @Override  // net.tsz.afinal.core.AsyncTask
        public void onPostExecute(Object object0) {
        }
    }

    class CacheExecutecTask extends AsyncTask {
        public static final int MESSAGE_CLEAR;
        public static final int MESSAGE_CLEAR_DISK;
        public static final int MESSAGE_CLEAR_KEY;
        public static final int MESSAGE_CLEAR_KEY_IN_DISK;
        public static final int MESSAGE_CLOSE;
        final FinalBitmap nJo;

        private CacheExecutecTask(FinalBitmap finalBitmap0) {
        }

        CacheExecutecTask(FinalBitmap finalBitmap0, CacheExecutecTask finalBitmap$CacheExecutecTask0) {
        }

        @Override  // net.tsz.afinal.core.AsyncTask
        public Object doInBackground(Object[] arr_object) {
            return this.doInBackground(arr_object);
        }

        protected Void doInBackground(Object[] arr_object) {
        }
    }

    class FinalBitmapConfig {
        public String cachePath;
        public int diskCacheSize;
        public int memCacheSize;
        public float memCacheSizePercent;
        final FinalBitmap nJo;
        public Displayer nJq;
        public Downloader nJr;
        public BitmapDisplayConfig nJs;
        public int poolSize;
        public boolean recycleImmediately;

        public FinalBitmapConfig(FinalBitmap finalBitmap0, Context context0) {
        }
    }

    private ExecutorService bitmapLoadAndDisplayExecutor;
    private HashMap configMap;
    private Context mContext;
    private boolean mExitTasksEarly;
    private boolean mInit;
    private boolean mPauseWork;
    private final Object mPauseWorkLock;
    private FinalBitmapConfig nJk;
    private BitmapCache nJl;
    private BitmapProcess nJm;
    private static FinalBitmap nJn;

    private FinalBitmap(Context context0) {
    }

    public FinalBitmap Ew(String s) {
    }

    public FinalBitmap Illlllllllllllllll(Bitmap bitmap0) {
        this.nJk.nJs.setLoadfailBitmap(bitmap0);
        return this;
    }

    public FinalBitmap Illllllllllllllllll(Bitmap bitmap0) {
    }

    static FinalBitmapConfig Wwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static BitmapCache Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0, String s) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0, String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalBitmap finalBitmap0, String s) {
    }

    public FinalBitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Displayer displayer0) {
    }

    public FinalBitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Downloader downloader0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    public FinalBitmap aag(int v) {
    }

    public FinalBitmap aah(int v) {
    }

    public FinalBitmap aai(int v) {
    }

    public FinalBitmap aaj(int v) {
    }

    public FinalBitmap aak(int v) {
        this.nJk.memCacheSize = v;
        return this;
    }

    public FinalBitmap aal(int v) {
    }

    public FinalBitmap aam(int v) {
    }

    public static boolean checkImageTask(Object object0, View view0) {
        BitmapLoadAndDisplayTask finalBitmap$BitmapLoadAndDisplayTask0 = FinalBitmap.cu(view0);
        if(finalBitmap$BitmapLoadAndDisplayTask0 != null) {
            Object object1 = BitmapLoadAndDisplayTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(finalBitmap$BitmapLoadAndDisplayTask0);
            if(object1 != null && (object1.equals(object0))) {
                return false;
            }
            finalBitmap$BitmapLoadAndDisplayTask0.cancel(true);
        }
        return true;
    }

    public void clearCache() {
    }

    public void clearCache(String s) {
    }

    private void clearCacheInBackgroud(String s) {
    }

    private void clearCacheInternalInBackgroud() {
    }

    public void clearDiskCache() {
    }

    public void clearDiskCache(String s) {
    }

    private void clearDiskCacheInBackgroud() {
    }

    private void clearDiskCacheInBackgroud(String s) {
    }

    public void clearMemoryCache() {
    }

    public void clearMemoryCache(String s) {
    }

    public void closeCache() {
        new CacheExecutecTask(this, null).O0(new Object[]{((int)2)});
    }

    private void closeCacheInternalInBackgroud() {
    }

    private static BitmapLoadAndDisplayTask cu(View view0) {
    }

    static BitmapLoadAndDisplayTask cv(View view0) {
    }

    public void display(View view0, String s) {
    }

    public void display(View view0, String s, int v, int v1) {
    }

    public void display(View view0, String s, int v, int v1, Bitmap bitmap0, Bitmap bitmap1) {
    }

    public void display(View view0, String s, Bitmap bitmap0) {
    }

    public void display(View view0, String s, Bitmap bitmap0, Bitmap bitmap1) {
    }

    public static FinalBitmap dx(Context context0) {
    }

    private FinalBitmap ewB() {

        class net.tsz.afinal.FinalBitmap.1 implements ThreadFactory {
            final FinalBitmap nJo;

            net.tsz.afinal.FinalBitmap.1(FinalBitmap finalBitmap0) {
            }

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    private BitmapDisplayConfig ewC() {
    }

    public void exitTasksEarly(boolean z) {
    }

    public FinalBitmap fj(float f) {
    }

    public Bitmap getBitmapFromCache(String s) {
    }

    public Bitmap getBitmapFromDiskCache(String s) {
    }

    public Bitmap getBitmapFromMemoryCache(String s) {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void pauseWork(boolean z) {
    }

    public void setExitTasksEarly(boolean z) {
    }

    public FinalBitmap xW(boolean z) {
    }
}

