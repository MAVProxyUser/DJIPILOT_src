package com.yalantis.ucrop.util;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Audio.Media;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import java.io.IOException;

public class FileUtils {
    static final String TAG;

    public static void Illllllllllll(String s, String s1) throws IOException {
    }

    public static boolean Wwwwwwwww(Uri uri0) {
    }

    public static boolean Wwwwwwwwww(Uri uri0) {
    }

    public static boolean Wwwwwwwwwww(Uri uri0) {
    }

    public static boolean Wwwwwwwwwwww(Uri uri0) {
        return "com.android.externalstorage.documents".equals(uri0.getAuthority());
    }

    public static String Wwwwwwwwwwwwwwww(Context context0, Uri uri0) {
        Uri uri1 = null;
        if(Build.VERSION.SDK_INT >= 19 && (DocumentsContract.isDocumentUri(context0, uri0))) {
            if(FileUtils.Wwwwwwwwwwww(uri0)) {
                String[] arr_s = DocumentsContract.getDocumentId(uri0).split(":");
                return "primary".equalsIgnoreCase(arr_s[0]) ? Environment.getExternalStorageDirectory() + "/" + arr_s[1] : null;
            }
            if(FileUtils.Wwwwwwwwww(uri0)) {
                String s = DocumentsContract.getDocumentId(uri0);
                return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(s).longValue()), null, null);
            }
            if(FileUtils.Wwwwwwwww(uri0)) {
                String[] arr_s1 = DocumentsContract.getDocumentId(uri0).split(":");
                String s1 = arr_s1[0];
                if("image".equals(s1)) {
                    return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{arr_s1[1]});
                }
                if("video".equals(s1)) {
                    return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{arr_s1[1]});
                }
                if("audio".equals(s1)) {
                    uri1 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri1, "_id=?", new String[]{arr_s1[1]});
            }
            return null;
        }
        if("content".equalsIgnoreCase(uri0.getScheme())) {
            return FileUtils.Wwwwwwwwwww(uri0) ? uri0.getLastPathSegment() : FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0, null, null);
        }
        return "file".equalsIgnoreCase(uri0.getScheme()) ? uri0.getPath() : null;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, String[] arr_s) {
    }
}

