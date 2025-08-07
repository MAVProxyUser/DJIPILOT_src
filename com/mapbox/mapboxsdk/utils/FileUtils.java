package com.mapbox.mapboxsdk.utils;

import android.os.AsyncTask;
import java.io.File;

public class FileUtils {
    public static class CheckFileReadPermissionTask extends AsyncTask {
        private final OnCheckFileReadPermissionListener ipR;

        public CheckFileReadPermissionTask(OnCheckFileReadPermissionListener fileUtils$OnCheckFileReadPermissionListener0) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
        }

        protected Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File[] arr_file) {
        }

        @Override  // android.os.AsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        @Override  // android.os.AsyncTask
        protected void onCancelled() {
            this.ipR.onError();
        }

        @Override  // android.os.AsyncTask
        protected void onPostExecute(Object object0) {
        }
    }

    public static class CheckFileWritePermissionTask extends AsyncTask {
        private final OnCheckFileWritePermissionListener ipS;

        public CheckFileWritePermissionTask(OnCheckFileWritePermissionListener fileUtils$OnCheckFileWritePermissionListener0) {
            this.ipS = fileUtils$OnCheckFileWritePermissionListener0;
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
            if(boolean0.booleanValue()) {
                this.ipS.cxo();
                return;
            }
            this.ipS.onError();
        }

        protected Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File[] arr_file) {
            try {
                return Boolean.valueOf(arr_file[0].canWrite());
            }
            catch(Exception unused_ex) {
                return Boolean.valueOf(false);
            }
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

    public interface OnCheckFileReadPermissionListener {
        void cBB();

        void onError();
    }

    public interface OnCheckFileWritePermissionListener {
        void cxo();

        void onError();
    }

    private static final String TAG;

    public static void deleteFile(String s) {

        final class com.mapbox.mapboxsdk.utils.FileUtils.1 implements Runnable {
            final String aZB;

            com.mapbox.mapboxsdk.utils.FileUtils.1(String s) {
            }

            @Override
            public void run() {
            }
        }

    }
}

