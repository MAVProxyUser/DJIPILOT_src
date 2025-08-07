package com.autonavi.base.amap.mapcore.tools;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;

public class GLFileUtil {
    public static void closeQuietly(Closeable closeable0) {
    }

    public static void copy(Context context0, String s, File file0) throws Exception {
    }

    public static void deleteFile(File file0) {
    }

    public static File getCacheDir(Context context0) {
    }

    public static File getFilesDir(Context context0) {
    }

    public static byte[] readFileContents(String s) {
        byte[] arr_b1;
        Throwable throwable1;
        FileInputStream fileInputStream0;
        try {
            File file0 = new File(s);
            boolean z = file0.exists();
            if(!z) {
                return null;
            }
            fileInputStream0 = new FileInputStream(file0);
        }
        catch(Exception unused_ex) {
            fileInputStream0 = null;
            GLFileUtil.closeQuietly(fileInputStream0);
            return null;
        }
        catch(Throwable throwable0) {
            throwable1 = throwable0;
            fileInputStream0 = null;
            GLFileUtil.closeQuietly(fileInputStream0);
            throw throwable1;
        }
        try {
            byte[] arr_b = new byte[0x400];
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            while(true) {
                int v = fileInputStream0.read(arr_b);
                if(v == -1) {
                    break;
                }
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            byteArrayOutputStream0.close();
            arr_b1 = byteArrayOutputStream0.toByteArray();
            goto label_27;
        }
        catch(Exception unused_ex) {
            GLFileUtil.closeQuietly(fileInputStream0);
            return null;
        }
        catch(Throwable throwable1) {
        }
        GLFileUtil.closeQuietly(fileInputStream0);
        throw throwable1;
    label_27:
        GLFileUtil.closeQuietly(fileInputStream0);
        return arr_b1;
    }

    public static void writeDatasToFile(String s, byte[] arr_b) {
    }
}

