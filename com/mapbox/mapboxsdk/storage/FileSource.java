package com.mapbox.mapboxsdk.storage;

import android.content.Context;
import android.os.AsyncTask;
import com.mapbox.mapboxsdk.utils.FileUtils.OnCheckFileWritePermissionListener;
import java.util.concurrent.locks.Lock;

public class FileSource {
    static class FileDirsPathsTask extends AsyncTask {
        private FileDirsPathsTask() {
        }

        FileDirsPathsTask(com.mapbox.mapboxsdk.storage.FileSource.1 fileSource$10) {
        }

        protected void Wwwww(String[] arr_s) {
        }

        protected String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context[] arr_context) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        @Override  // android.os.AsyncTask
        protected void onCancelled() {
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }
    }

    public interface ResourceTransformCallback {
        String onURL(int arg1, String arg2);
    }

    public interface ResourcesCachePathChangeCallback {
        void onError(String arg1);

        void onSuccess(String arg1);
    }

    private static final String TAG;
    private static FileSource inA;
    private static final String inv;
    private static final Lock inw;
    private static final Lock inx;
    private static String iny;
    private static String inz;
    private long nativePtr;

    static {
    }

    private FileSource(String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, ResourcesCachePathChangeCallback fileSource$ResourcesCachePathChangeCallback0) {
        FileSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, s, fileSource$ResourcesCachePathChangeCallback0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, ResourcesCachePathChangeCallback fileSource$ResourcesCachePathChangeCallback0) {

        final class com.mapbox.mapboxsdk.storage.FileSource.2 implements ResourcesCachePathChangeCallback {
            final ResourcesCachePathChangeCallback inC;
            final boolean inD;
            final FileSource inE;

            com.mapbox.mapboxsdk.storage.FileSource.2(boolean z, FileSource fileSource0, ResourcesCachePathChangeCallback fileSource$ResourcesCachePathChangeCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.storage.FileSource$ResourcesCachePathChangeCallback
            public void onError(String s) {
            }

            @Override  // com.mapbox.mapboxsdk.storage.FileSource$ResourcesCachePathChangeCallback
            public void onSuccess(String s) {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, ResourcesCachePathChangeCallback fileSource$ResourcesCachePathChangeCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ResourcesCachePathChangeCallback fileSource$ResourcesCachePathChangeCallback0) {

        final class com.mapbox.mapboxsdk.storage.FileSource.1 implements OnCheckFileWritePermissionListener {
            final String aZB;
            final Context inB;
            final ResourcesCachePathChangeCallback inC;

            com.mapbox.mapboxsdk.storage.FileSource.1(Context context0, String s, ResourcesCachePathChangeCallback fileSource$ResourcesCachePathChangeCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.utils.FileUtils$OnCheckFileWritePermissionListener
            public void cxo() {
            }

            @Override  // com.mapbox.mapboxsdk.utils.FileUtils$OnCheckFileWritePermissionListener
            public void onError() {
            }
        }

    }

    static void access$100() {
        FileSource.cxm();
    }

    public native void activate() {
    }

    private static String bQ(Context context0) {
    }

    private static String bR(Context context0) {
    }

    private static boolean bS(Context context0) {
    }

    public static void bT(Context context0) {
    }

    public static String bU(Context context0) {
    }

    public static String bV(Context context0) {
        String s;
        FileSource.inx.lock();
        try {
            if(FileSource.inz == null) {
                FileSource.inz = context0.getCacheDir().getAbsolutePath();
            }
            s = FileSource.inz;
        }
        catch(Throwable throwable0) {
            FileSource.inx.unlock();
            throw throwable0;
        }
        FileSource.inx.unlock();
        return s;
    }

    static String bW(Context context0) {
    }

    public static boolean cxk() {
    }

    private static void cxl() {
    }

    private static void cxm() {
    }

    static Lock cxn() {
    }

    public native void deactivate() {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public native String getAccessToken() {
    }

    public static FileSource getInstance(Context context0) {
        FileSource fileSource0;
        Class class0 = FileSource.class;
        synchronized(class0) {
            if(FileSource.inA == null) {
                FileSource.inA = new FileSource(FileSource.bU(context0));
            }
            fileSource0 = FileSource.inA;
        }
        return fileSource0;
    }

    private native void initialize(String arg1, String arg2) {
    }

    public native boolean isActivated() {
    }

    private static boolean qP(String s) {
    }

    static String qQ(String s) {
        FileSource.iny = s;
        return s;
    }

    static String qR(String s) {
    }

    public native void setAccessToken(String arg1) {
    }

    public native void setApiBaseUrl(String arg1) {
    }

    private native void setResourceCachePath(String arg1, ResourcesCachePathChangeCallback arg2) {
    }

    public native void setResourceTransform(ResourceTransformCallback arg1) {
    }
}

