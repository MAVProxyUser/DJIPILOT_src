package dji.thirdparty.afinal.utils;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;

public class Utils {
    private static final long INITIALCRC;
    private static final long POLY64REV;
    private static final String TAG;
    private static long[] sCrcTable;

    static {
    }

    public static byte[] copyOfRange(byte[] arr_b, int v, int v1) {
    }

    public static final long crc64Long(String s) {
        return s == null || s.length() == 0 ? 0L : Utils.crc64Long(Utils.getBytes(s));
    }

    public static final long crc64Long(byte[] arr_b) {
    }

    public static int getBitmapSize(Bitmap bitmap0) {
        return bitmap0.getRowBytes() * bitmap0.getHeight();
    }

    public static byte[] getBytes(String s) {
        byte[] arr_b = new byte[s.length() * 2];
        char[] arr_c = s.toCharArray();
        int v1 = 0;
        for(int v = 0; v < arr_c.length; ++v) {
            int v2 = arr_c[v];
            int v3 = v1 + 1;
            arr_b[v1] = (byte)(v2 & 0xFF);
            v1 = v3 + 1;
            arr_b[v3] = (byte)(v2 >> 8);
        }
        return arr_b;
    }

    public static File getDiskCacheDir(Context context0, String s) {
    }

    public static File getExternalCacheDir(Context context0) {
    }

    public static long getUsableSpace(File file0) {
    }

    public static boolean isSameKey(byte[] arr_b, byte[] arr_b1) {
        if(arr_b1.length < arr_b.length) {
            return false;
        }
        for(int v = 0; v < arr_b.length; ++v) {
            if(arr_b[v] != arr_b1[v]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] makeKey(String s) {
    }
}

