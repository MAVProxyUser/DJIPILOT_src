package com.dji.industry.pilot.playback.util;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.documentfile.provider.DocumentFile;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;

public class ContentHelper {
    private static final String TAG;
    private static final String cUt;

    private static boolean Kkkkkkkkkkkkk(File file0) {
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
        File[] arr_file = context0.getExternalFilesDirs("external");
        int v = 0;
        while(v < arr_file.length) {
            File file0 = arr_file[v];
            if(file0 != null && !file0.equals(context0.getExternalFilesDir("external"))) {
                int v1 = file0.getAbsolutePath().lastIndexOf("/Android/data");
                if(v1 < 0) {
                    Log.w("asd", "Unexpected external file dir: " + file0.getAbsolutePath());
                    goto label_10;
                }
                return new File(file0.getAbsolutePath().substring(0, v1)).getPath();
            }
        label_10:
            ++v;
        }
        return null;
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
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
        String[] arr_s = file0.list();
        if(arr_s != null) {
            boolean z = true;
            for(int v = 0; v < arr_s.length; ++v) {
                String s = arr_s[v];
                File file1 = new File(file0, s);
                if(!file1.isDirectory() && !ContentHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, file1)) {
                    Log.w("ContentHelper", "Failed to delete file" + s);
                    z = false;
                }
            }
            return z;
        }
        return true;
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, File file1) {
    }

    private static DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, boolean z, boolean z1) {
        String s1;
        Uri uri0 = ContentHelper.Ssssssssss(context0);
        if(uri0 == null) {
            return null;
        }
        DocumentFile documentFile0 = DocumentFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, uri0);
        String s = ContentHelper.Sssssssss(context0);
        if(s == null) {
            Iterator iterator0 = ContentHelper.QQO(context0).iterator();
            String s2 = null;
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                File file1 = (File)object0;
                if(file1 == null || file0.getPath().indexOf(file1.getPath()) == -1) {
                    continue;
                }
                s2 = file0.getAbsolutePath().substring(file0.getPath().length());
            }
            s1 = s2;
        }
        else if(file0.getPath().indexOf(s) != -1) {
            s1 = file0.getAbsolutePath().substring(s.length());
        }
        else {
            s1 = null;
        }
        if(s1 == null) {
            Log.d("ContentHelper", "unable to find the document file, filePath:" + file0.getPath() + " root: " + s);
            return null;
        }
        if(s1.startsWith(File.separator)) {
            s1 = s1.substring(1);
        }
        String[] arr_s = s1.split("/");
        int v = 0;
        while(v < arr_s.length) {
            if(documentFile0.Kkkkkkkkkk(arr_s[v]) != null) {
                documentFile0 = documentFile0.Kkkkkkkkkk(arr_s[v]);
            }
            else if(v < arr_s.length - 1) {
                if(z1) {
                    documentFile0 = documentFile0.Kkkkkkkkkkk(arr_s[v]);
                    ++v;
                    continue;
                }
                return null;
            }
            else {
                if(!z) {
                    return documentFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("image", arr_s[v]);
                }
                documentFile0 = documentFile0.Kkkkkkkkkkk(arr_s[v]);
            }
            ++v;
            continue;
        }
        return documentFile0;
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, String s, String[] arr_s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String[] arr_s) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, File file1) {
    }
}

