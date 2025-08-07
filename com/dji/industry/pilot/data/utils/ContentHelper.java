package com.dji.industry.pilot.data.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.MediaStore.Files;
import android.provider.MediaStore.Images.Media;
import android.util.Log;
import androidx.documentfile.provider.DocumentFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;

public class ContentHelper {
    private static final String TAG;
    private static final String cUt;

    private static boolean Kkkkkkkkkkkkk(File file0) {
        FileOutputStream fileOutputStream0;
        boolean z = file0.exists();
        try {
            fileOutputStream0 = new FileOutputStream(file0, true);
        }
        catch(FileNotFoundException unused_ex) {
            return false;
        }
        try {
            fileOutputStream0.close();
        }
        catch(IOException unused_ex) {
        }
        boolean z1 = file0.canWrite();
        if(!z) {
            file0.delete();
        }
        return z1;
    }

    private static Uri Kkkkkkkkkkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    public static HashSet QQO(Context context0) {
    }

    private static String Sssssssss(Context context0) {
    }

    private static Uri Ssssssssss(Context context0) {
    }

    public static String Sssssssssss(Context context0) {
    }

    private static boolean Wwwwwwwww(Uri uri0) {
    }

    private static boolean Wwwwwwwwww(Uri uri0) {
    }

    private static boolean Wwwwwwwwwwww(Uri uri0) {
    }

    public static String Wwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static void Wwwwwwwwwwwwww(Context context0, Uri uri0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
        if(!file0.exists() && !file0.isDirectory()) {
            return false;
        }
        String[] arr_s = file0.list();
        if(arr_s != null && arr_s.length > 0) {
            return false;
        }
        if(file0.delete()) {
            return true;
        }
        if(Build.VERSION.SDK_INT >= 21) {
            DocumentFile documentFile0 = ContentHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, file0, true, true);
            return documentFile0 != null && (documentFile0.delete());
        }
        if(Build.VERSION.SDK_INT == 19) {
            ContentResolver contentResolver0 = context0.getContentResolver();
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("_data", file0.getAbsolutePath());
            contentResolver0.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues0);
            contentResolver0.delete(MediaStore.Files.getContentUri("external"), "_data=?", new String[]{file0.getAbsolutePath()});
        }
        return file0.exists() ^ 1;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
        int v;
        boolean z = file0.delete();
        if(!z && Build.VERSION.SDK_INT >= 21) {
            DocumentFile documentFile0 = ContentHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, file0, false, false);
            z = documentFile0 != null && (documentFile0.delete());
        }
        if(!z && Build.VERSION.SDK_INT == 19) {
            context0.getContentResolver();
            try {
                v = file0.exists();
            }
            catch(Exception exception0) {
                Log.e("ContentHelper", "Error when deleting file " + file0.getAbsolutePath(), exception0);
                return false;
            }
            z = v ^ 1;
        }
        if(z) {
            ContentHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, new String[]{file0.getPath()});
        }
        return z;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
        String s = ContentHelper.Sssssssssss(context0);
        return s == null ? false : file0.getPath().startsWith(s);
    }

    public static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, File file1) {
    }

    private static DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, boolean z, boolean z1) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, String[] arr_s) {
        String s1;
        Cursor cursor0;
        try {
            cursor0 = context0.getContentResolver().query(uri0, new String[]{"_data"}, s, arr_s, null);
        }
        catch(Throwable throwable0) {
            cursor0 = null;
            goto label_11;
        }
        if(cursor0 != null) {
            try {
                if(cursor0.moveToFirst()) {
                    s1 = cursor0.getString(cursor0.getColumnIndexOrThrow("_data"));
                    goto label_14;
                }
                goto label_17;
            }
            catch(Throwable throwable0) {
            }
        label_11:
            if(cursor0 != null) {
                cursor0.close();
            }
            throw throwable0;
        label_14:
            if(cursor0 != null) {
                cursor0.close();
            }
            return s1;
        }
    label_17:
        if(cursor0 != null) {
            cursor0.close();
        }
        return null;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String[] arr_s) {
        MediaScannerConnection.scanFile(context0, arr_s, null, null);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, File file1) {
    }
}

