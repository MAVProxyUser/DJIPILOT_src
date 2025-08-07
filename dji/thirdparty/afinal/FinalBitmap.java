package dji.thirdparty.afinal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import dji.thirdparty.afinal.bitmap.core.BitmapCache;
import dji.thirdparty.afinal.bitmap.core.BitmapDisplayConfig;
import dji.thirdparty.afinal.bitmap.core.BitmapProcess;
import dji.thirdparty.afinal.bitmap.display.Displayer;
import dji.thirdparty.afinal.bitmap.download.Downloader;
import dji.thirdparty.afinal.core.AsyncTask;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class FinalBitmap {
    static class AsyncDrawable extends BitmapDrawable {
        private final WeakReference bitmapWorkerTaskReference;

        public AsyncDrawable(Resources resources0, Bitmap bitmap0, BitmapLoadAndDisplayTask finalBitmap$BitmapLoadAndDisplayTask0) {
        }

        public BitmapLoadAndDisplayTask getBitmapWorkerTask() {
        }
    }

    class BitmapLoadAndDisplayTask extends AsyncTask {
        private Object data;
        private final BitmapDisplayConfig displayConfig;
        private final WeakReference imageViewReference;

        public BitmapLoadAndDisplayTask(FinalBitmap finalBitmap0, View view0, BitmapDisplayConfig bitmapDisplayConfig0) {
        }

        static Object access$100(BitmapLoadAndDisplayTask finalBitmap$BitmapLoadAndDisplayTask0) {
        }

        protected Bitmap doInBackground(Object[] arr_object) {
        }

        @Override  // dji.thirdparty.afinal.core.AsyncTask
        public Object doInBackground(Object[] arr_object) {
        }

        private View getAttachedImageView() {
        }

        protected void onCancelled(Bitmap bitmap0) {
        }

        @Override  // dji.thirdparty.afinal.core.AsyncTask
        public void onCancelled(Object object0) {
        }

        protected void onPostExecute(Bitmap bitmap0) {
        }

        @Override  // dji.thirdparty.afinal.core.AsyncTask
        public void onPostExecute(Object object0) {
        }
    }

    class CacheExecutecTask extends AsyncTask {
        public static final int MESSAGE_CLEAR;
        public static final int MESSAGE_CLEAR_DISK;
        public static final int MESSAGE_CLEAR_KEY;
        public static final int MESSAGE_CLEAR_KEY_IN_DISK;
        public static final int MESSAGE_CLOSE;

        private CacheExecutecTask(FinalBitmap finalBitmap0) {
        }

        CacheExecutecTask(FinalBitmap finalBitmap0, dji.thirdparty.afinal.FinalBitmap.1 finalBitmap$10) {
        }

        @Override  // dji.thirdparty.afinal.core.AsyncTask
        public Object doInBackground(Object[] arr_object) {
        }

        protected Void doInBackground(Object[] arr_object) {
            switch(((int)(((Integer)arr_object[0])))) {
                case 1: {
                    FinalBitmap.access$200(FinalBitmap.this);
                    return null;
                }
                case 2: {
                    FinalBitmap.access$300(FinalBitmap.this);
                    return null;
                }
                case 3: {
                    FinalBitmap.access$400(FinalBitmap.this);
                    return null;
                }
                case 4: {
                    FinalBitmap.access$500(FinalBitmap.this, String.valueOf(arr_object[1]));
                    return null;
                }
                case 5: {
                    FinalBitmap.access$600(FinalBitmap.this, String.valueOf(arr_object[1]));
                    return null;
                }
                default: {
                    return null;
                }
            }
        }
    }

    class FinalBitmapConfig {
        public String cachePath;
        public BitmapDisplayConfig defaultDisplayConfig;
        public int diskCacheSize;
        public Displayer displayer;
        public Downloader downloader;
        public int memCacheSize;
        public float memCacheSizePercent;
        public int poolSize;
        public boolean recycleImmediately;

        public FinalBitmapConfig(FinalBitmap finalBitmap0, Context context0) {
        }
    }

    private ExecutorService bitmapLoadAndDisplayExecutor;
    private HashMap configMap;
    private BitmapProcess mBitmapProcess;
    private FinalBitmapConfig mConfig;
    private Context mContext;
    private boolean mExitTasksEarly;
    private static FinalBitmap mFinalBitmap;
    private BitmapCache mImageCache;
    private boolean mInit;
    private boolean mPauseWork;
    private final Object mPauseWorkLock;

    private FinalBitmap(Context context0) {
    }

    static Bitmap access$1000(FinalBitmap finalBitmap0, String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    static BitmapCache access$1100(FinalBitmap finalBitmap0) {
    }

    static FinalBitmapConfig access$1200(FinalBitmap finalBitmap0) {
    }

    static BitmapLoadAndDisplayTask access$1300(View view0) {
    }

    static void access$200(FinalBitmap finalBitmap0) {
        finalBitmap0.clearCacheInternalInBackgroud();
    }

    static void access$300(FinalBitmap finalBitmap0) {
    }

    static void access$400(FinalBitmap finalBitmap0) {
    }

    static void access$500(FinalBitmap finalBitmap0, String s) {
    }

    static void access$600(FinalBitmap finalBitmap0, String s) {
        finalBitmap0.clearDiskCacheInBackgroud(s);
    }

    static Object access$700(FinalBitmap finalBitmap0) {
    }

    static boolean access$800(FinalBitmap finalBitmap0) {
    }

    static boolean access$900(FinalBitmap finalBitmap0) {
    }

    private static boolean checkImageTask(Object object0, View view0) {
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
        BitmapCache bitmapCache0 = this.mImageCache;
        if(bitmapCache0 != null) {
            bitmapCache0.clearDiskCache();
        }
    }

    private void clearDiskCacheInBackgroud(String s) {
        BitmapCache bitmapCache0 = this.mImageCache;
        if(bitmapCache0 != null) {
            bitmapCache0.clearDiskCache(s);
        }
    }

    public void clearMemoryCache() {
    }

    public void clearMemoryCache(String s) {
    }

    private void closeCache() {
    }

    private void closeCacheInternalInBackgroud() {
    }

    public FinalBitmap configBitmapLoadThreadSize(int v) {
    }

    public FinalBitmap configBitmapMaxHeight(int v) {
    }

    public FinalBitmap configBitmapMaxWidth(int v) {
        this.mConfig.defaultDisplayConfig.setBitmapWidth(v);
        return this;
    }

    public FinalBitmap configDiskCachePath(String s) {
    }

    public FinalBitmap configDiskCacheSize(int v) {
    }

    public FinalBitmap configDisplayer(Displayer displayer0) {
    }

    public FinalBitmap configDownlader(Downloader downloader0) {
    }

    public FinalBitmap configLoadfailImage(int v) {
    }

    public FinalBitmap configLoadfailImage(Bitmap bitmap0) {
        this.mConfig.defaultDisplayConfig.setLoadfailBitmap(bitmap0);
        return this;
    }

    public FinalBitmap configLoadingImage(int v) {
    }

    public FinalBitmap configLoadingImage(Bitmap bitmap0) {
    }

    public FinalBitmap configMemoryCachePercent(float f) {
    }

    public FinalBitmap configMemoryCacheSize(int v) {
    }

    public FinalBitmap configRecycleImmediately(boolean z) {
        this.mConfig.recycleImmediately = z;
        return this;
    }

    public static FinalBitmap create(Context context0) {
    }

    public void display(View view0, String s) {
    }

    public void display(View view0, String s, int v, int v1) {
    }

    public void display(View view0, String s, int v, int v1, Bitmap bitmap0, Bitmap bitmap1) {
        BitmapDisplayConfig bitmapDisplayConfig0 = (BitmapDisplayConfig)this.configMap.get(v + "_" + v1 + "_" + bitmap0 + "_" + bitmap1);
        if(bitmapDisplayConfig0 == null) {
            bitmapDisplayConfig0 = this.getDisplayConfig();
            bitmapDisplayConfig0.setBitmapHeight(v1);
            bitmapDisplayConfig0.setBitmapWidth(v);
            bitmapDisplayConfig0.setLoadingBitmap(bitmap0);
            bitmapDisplayConfig0.setLoadfailBitmap(bitmap1);
            this.configMap.put(v + "_" + v1 + "_" + bitmap0 + "_" + bitmap1, bitmapDisplayConfig0);
        }
        this.doDisplay(view0, s, bitmapDisplayConfig0);
    }

    public void display(View view0, String s, Bitmap bitmap0) {
    }

    public void display(View view0, String s, Bitmap bitmap0, Bitmap bitmap1) {
    }

    public void display(View view0, String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    private void doDisplay(View view0, String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    public void exitTasksEarly(boolean z) {
        this.mExitTasksEarly = z;
        if(z) {
            this.pauseWork(false);
        }
    }

    public Bitmap getBitmapFromCache(String s) {
    }

    public Bitmap getBitmapFromDiskCache(String s) {
        return this.getBitmapFromDiskCache(s, null);
    }

    public Bitmap getBitmapFromDiskCache(String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    public Bitmap getBitmapFromMemoryCache(String s) {
        return this.mImageCache.getBitmapFromMemoryCache(s);
    }

    private static BitmapLoadAndDisplayTask getBitmapTaskFromImageView(View view0) {
    }

    private BitmapDisplayConfig getDisplayConfig() {
        BitmapDisplayConfig bitmapDisplayConfig0 = new BitmapDisplayConfig();
        bitmapDisplayConfig0.setAnimation(this.mConfig.defaultDisplayConfig.getAnimation());
        bitmapDisplayConfig0.setAnimationType(this.mConfig.defaultDisplayConfig.getAnimationType());
        bitmapDisplayConfig0.setBitmapHeight(this.mConfig.defaultDisplayConfig.getBitmapHeight());
        bitmapDisplayConfig0.setBitmapWidth(this.mConfig.defaultDisplayConfig.getBitmapWidth());
        bitmapDisplayConfig0.setLoadfailBitmap(this.mConfig.defaultDisplayConfig.getLoadfailBitmap());
        bitmapDisplayConfig0.setLoadingBitmap(this.mConfig.defaultDisplayConfig.getLoadingBitmap());
        return bitmapDisplayConfig0;
    }

    private FinalBitmap init() {

        class dji.thirdparty.afinal.FinalBitmap.1 implements ThreadFactory {
            private final AtomicInteger mCount;

            dji.thirdparty.afinal.FinalBitmap.1(FinalBitmap finalBitmap0) {
            }

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void pauseWork(boolean z) {
    }

    private Bitmap processBitmap(String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }

    private void setExitTasksEarly(boolean z) {
    }
}

