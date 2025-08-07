package com.dji.proto;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import com.dji.util.Util;
import com.squareup.wire.Message;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import okio.ByteString;

public class DJIProtoUtil {
    public @interface EncryptType {
    }

    private static final String AES;
    public static final int hgO;
    public static final int hgP;
    private static final String hgQ;
    private static final int hgR;
    private static final int hgS;
    private static IDJIProtoInject hgT;
    private static final byte[] hgU;
    private static final String hgV;

    static {
    }

    public static byte[] Illlllllllllllllllllllll(byte[] arr_b) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwww(InputStream inputStream0) throws Exception {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) throws Exception {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
        return DJIProtoUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, EncryptionType.NONE, "", message0);
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InputStream inputStream0) throws Exception {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IDJIProtoInject iDJIProtoInject0) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s, Message message0) throws Exception {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, EncryptionType rootData$EncryptionType0, String s, Message message0) {
        PackageInfo packageInfo0;
        try {
            packageInfo0 = Util.getApplication().getApplicationContext().getPackageManager().getPackageInfo("com.dji.industry.pilot", 0);
            goto label_20;
        }
        catch(ClassNotFoundException classNotFoundException0) {
            classNotFoundException0.printStackTrace();
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            noSuchMethodException0.printStackTrace();
        }
        catch(InvocationTargetException invocationTargetException0) {
            invocationTargetException0.printStackTrace();
        }
        catch(IllegalAccessException illegalAccessException0) {
            illegalAccessException0.printStackTrace();
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            packageManager$NameNotFoundException0.printStackTrace();
        }
        packageInfo0 = null;
    label_20:
        Builder rootData$Builder0 = new Builder();
        rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rootData$EncryptionType0);
        rootData$Builder0.Lllllll(Integer.valueOf(v));
        rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType.ANDROID);
        rootData$Builder0.Llllll(Integer.valueOf(packageInfo0.versionCode));
        if(rootData$EncryptionType0 == EncryptionType.NONE) {
            rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString.of(message0.encode()));
            return rootData$Builder0.bZe().encode();
        }
        if(rootData$EncryptionType0 == EncryptionType.AES) {
            byte[] arr_b = DJIProtoUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0.encode(), s);
            rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString.of(arr_b, 0, arr_b.length));
            return rootData$Builder0.bZe().encode();
        }
        rootData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString.of(message0.encode()));
        return rootData$Builder0.bZe().encode();
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) throws Exception {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Message message0) throws Exception {
        return null;
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InputStream inputStream0) throws Exception {
    }
}

