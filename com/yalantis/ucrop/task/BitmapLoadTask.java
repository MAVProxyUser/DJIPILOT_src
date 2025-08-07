package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.util.FileUtils;
import java.io.File;
import java.io.IOException;

public class BitmapLoadTask extends AsyncTask {
    public static class BitmapWorkerResult {
        Bitmap iOB;
        Exception iOC;
        ExifInfo iOk;

        public BitmapWorkerResult(Bitmap bitmap0, ExifInfo exifInfo0) {
        }

        public BitmapWorkerResult(Exception exception0) {
        }
    }

    private static final String TAG;
    private final BitmapLoadCallback iOA;
    private Uri iOw;
    private Uri iOx;
    private final int iOy;
    private final int iOz;
    private final Context mContext;

    public BitmapLoadTask(Context context0, Uri uri0, Uri uri1, int v, int v1, BitmapLoadCallback bitmapLoadCallback0) {
    }

    protected BitmapWorkerResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, Uri uri1) throws NullPointerException, IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, Uri uri1) throws NullPointerException, IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapWorkerResult bitmapLoadTask$BitmapWorkerResult0) {
    }

    private void cMc() throws NullPointerException, IOException {
        String s = this.iOw.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + s);
        if(("http".equals(s)) || ("https".equals(s))) {
            goto label_20;
        }
        if("content".equals(s)) {
            String s1 = FileUtils.Wwwwwwwwwwwwwwww(this.mContext, this.iOw);
            if(!TextUtils.isEmpty(s1) && (new File(s1).exists())) {
                this.iOw = Uri.fromFile(new File(s1));
                return;
            }
            try {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iOw, this.iOx);
                return;
            }
            catch(IOException | NullPointerException nullPointerException0) {
                Log.e("BitmapWorkerTask", "Copying failed", nullPointerException0);
                throw nullPointerException0;
            }
        }
        if(!"file".equals(s)) {
            Log.e("BitmapWorkerTask", "Invalid Uri scheme " + s);
            throw new IllegalArgumentException("Invalid Uri scheme" + s);
            try {
            label_20:
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iOw, this.iOx);
                return;
            }
            catch(IOException | NullPointerException nullPointerException1) {
                Log.e("BitmapWorkerTask", "Downloading failed", nullPointerException1);
                throw nullPointerException1;
            }
        }
    }

    @Override  // android.os.AsyncTask
    protected Object doInBackground(Object[] arr_object) {
    }

    @Override  // android.os.AsyncTask
    protected void onPostExecute(Object object0) {
    }
}

