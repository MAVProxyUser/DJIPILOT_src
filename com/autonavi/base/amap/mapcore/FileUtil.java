package com.autonavi.base.amap.mapcore;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.os.Build.VERSION;
import com.amap.api.maps.MapsInitializer;
import java.io.File;

public class FileUtil {
    private static final String TAG;
    private static final char UNIX_SEPARATOR;
    private static final char WINDOWS_SEPARATOR;

    public static boolean checkCanWrite(File file0) {
    }

    public static void copy(Context context0, String s, File file0) throws Exception {
    }

    public static void createNoMediaFileIfNotExist(String s) {
    }

    public static boolean deleteFile(File file0) {
    }

    public static String getExternalStroragePath(Context context0) {
    }

    public static String getMapBaseStorage(Context context0) {
        if(context0 == null) {
            return null;
        }
        String s = Build.VERSION.SDK_INT <= 18 ? "map_base_path" : "map_base_path_v44";
        SharedPreferences sharedPreferences0 = context0.getSharedPreferences("base_path", 0);
        String s1 = MapsInitializer.sdcardDir == null || MapsInitializer.sdcardDir.trim().length() <= 0 ? sharedPreferences0.getString(s, "") : MapsInitializer.sdcardDir + File.separatorChar;
        if(s1 != null && s1.length() > 2) {
            File file0 = new File(s1);
            if(!file0.exists()) {
                file0.mkdir();
            }
            if(file0.isDirectory()) {
                if(FileUtil.checkCanWrite(file0)) {
                    return s1;
                }
                String s2 = context0.getCacheDir().toString() + "/amap/";
                if(s2 != null && s2.length() > 2) {
                    File file1 = new File(s2);
                    if(!file1.exists()) {
                        file1.mkdir();
                    }
                    if(file1.isDirectory()) {
                        return s2;
                    }
                }
            }
        }
        String s3 = FileUtil.getExternalStroragePath(context0) + "/amap/";
        if(s3 != null && s3.length() > 2) {
            File file2 = new File(s3);
            if(!file2.exists()) {
                file2.mkdir();
            }
            if((file2.isDirectory()) && (file2.canWrite())) {
                SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
                sharedPreferences$Editor0.putString(s, s3);
                sharedPreferences$Editor0.commit();
                return s3;
            }
        }
        String s4 = context0.getCacheDir().toString() + "/amap/";
        if(s4 != null && s4.length() > 2) {
            File file3 = new File(s4);
            if(!file3.exists()) {
                file3.mkdir();
            }
            file3.isDirectory();
        }
        return s4;
    }

    public static String getName(String s) {
    }

    public static int indexOfLastSeparator(String s) {
        return s == null ? -1 : Math.max(s.lastIndexOf(0x2F), s.lastIndexOf(92));
    }

    public static byte[] readFileContents(String s) {
    }

    public static byte[] readFileContentsFromAssets(Context context0, String s) {
    }

    public static void saveFile(String s, String s1, boolean z) {
    }

    public static void writeDatasToFile(String s, byte[] arr_b) {
    }
}

