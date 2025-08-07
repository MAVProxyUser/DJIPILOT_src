package dji.internal.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import dji.internal.geo.sync.SyncFileInformationItem;
import dji.midware.util.NetworkUtils;
import java.io.File;
import java.io.InputStream;
import javax.crypto.spec.SecretKeySpec;

public class FlyZoneUtil {
    public static String InputStream2String(InputStream inputStream0, String s) {
    }

    public static boolean checkLatitude(double f) {
        double f1 = Math.abs(f);
        return ((0.000001 < f1)) && ((f1 <= 90.0));
    }

    public static boolean checkLongitude(double f) {
    }

    public static void decompressFiles(String s, SyncFileInformationItem syncFileInformationItem0, File file0) {
    }

    public static byte[] decrypt(byte[] arr_b, SecretKeySpec secretKeySpec0) {
    }

    public static String encryptHmacSha256(String s, String s1) {
    }

    public static byte[] getAESKeyFromString(String s) {
    }

    public static String getFileNameWithoutSuffix(String s) {
    }

    public static byte[] inputStream2Bytes(InputStream inputStream0) {
    }

    public static boolean isNetworkAvailable(Context context0) {
        NetworkInfo networkInfo0 = NetworkUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ConnectivityManager)context0.getSystemService("connectivity")));
        return networkInfo0 != null && (networkInfo0.isConnectedOrConnecting());
    }

    public static int transformLimitHeight(boolean z, int v) {
    }
}

