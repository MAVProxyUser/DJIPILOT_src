package com.dji.frame.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection.MediaScannerConnectionClient;
import android.media.MediaScannerConnection;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;

public class V_MediaUtil {
    private static final String cby;
    private static MediaScannerConnection cbz;

    static {
    }

    public static Bitmap Illllllll(String s, String s1) {
    }

    static MediaScannerConnection PG() {
    }

    public static void Wwwww(Context context0, String s) {
    }

    public static void Wwwwww(Context context0, String s) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, int v2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaScannerConnection mediaScannerConnection0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, MediaScannerConnection.MediaScannerConnectionClient mediaScannerConnection$MediaScannerConnectionClient0) {

        final class com.dji.frame.util.V_MediaUtil.1 implements MediaScannerConnection.MediaScannerConnectionClient {
            final MediaScannerConnection.MediaScannerConnectionClient cbA;
            final String val$filePath;

            com.dji.frame.util.V_MediaUtil.1(MediaScannerConnection.MediaScannerConnectionClient mediaScannerConnection$MediaScannerConnectionClient0, String s) {
            }

            @Override  // android.media.MediaScannerConnection$MediaScannerConnectionClient
            public void onMediaScannerConnected() {
            }

            @Override  // android.media.MediaScannerConnection$OnScanCompletedListener
            public void onScanCompleted(String s, Uri uri0) {
                this.cbA.onScanCompleted(this.val$filePath, uri0);
                V_MediaUtil.PG().disconnect();
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaScannerConnection mediaScannerConnection0, String s) {
        File file0 = new File(s);
        if(file0.isDirectory()) {
            try {
                for(Object object0: V_FileUtil.Kkkkkkkkkkkkkkkkkkkkkkkkkk(file0)) {
                    mediaScannerConnection0.scanFile(((File)object0).getAbsolutePath(), V_MediaUtil.cB(((File)object0).getAbsolutePath()));
                }
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileNotFoundException0.printStackTrace();
                return;
            }
        }
        else {
            mediaScannerConnection0.scanFile(s, V_MediaUtil.cB(s));
        }
    }

    public static String cB(String s) {
    }
}

