package com.mapbox.mapboxsdk.http;

import android.content.res.AssetManager;
import android.os.AsyncTask;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.log.Logger;

class LocalRequestTask extends AsyncTask {
    public interface OnLocalRequestResponse {
        void Illllllllllll(byte[] arg1);
    }

    private static final String TAG;
    private OnLocalRequestResponse ibh;

    LocalRequestTask(OnLocalRequestResponse localRequestTask$OnLocalRequestResponse0) {
    }

    protected void Illlllllllllll(byte[] arr_b) {
    }

    protected byte[] Wwwwwwwww(String[] arr_s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
        Logger.e("Mbgl-LocalRequestTask", "Load file failed", exception0);
        MapStrictMode.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("Load file failed", exception0);
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetManager assetManager0, String s) {
    }

    @Override  // android.os.AsyncTask
    protected Object doInBackground(Object[] arr_object) {
    }

    @Override  // android.os.AsyncTask
    protected void onPostExecute(Object object0) {
    }
}

