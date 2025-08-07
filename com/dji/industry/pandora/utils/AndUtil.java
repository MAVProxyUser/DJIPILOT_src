package com.dji.industry.pandora.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.Html;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import com.dji.industry.pandora.Pandora;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.model.LocationCoordinate2D;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class AndUtil {
    public static final Set cqW;
    public static final int cqX;
    private static final FileFilter cqY;

    static {
    }

    private static String IIlllllllll(String s, String s1) {
    }

    public static List Illllllllllllllllllllllllllll(List list0) {
        if(list0 == null) {
            return null;
        }
        HashSet hashSet0 = new HashSet();
        List list1 = new ArrayList();
        for(Object object0: list0) {
            if(!hashSet0.add(object0)) {
                continue;
            }
            list1.add(object0);
        }
        return list1;
    }

    public static boolean J(View view0) {
    }

    public static boolean K(View view0) {
    }

    public static List Kk(List list0) {
    }

    public static List Kkk(List list0) {
    }

    public static void Kkkkkkkkkkkkkkkkkkkk(Activity activity0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    public static void L(View view0) {
    }

    public static boolean OO0(Context context0) {
    }

    public static String OO00(Context context0) {
    }

    public static Activity OO000(Context context0) {
    }

    public static int OO0000(Context context0) {
        return AndUtil.OO000000(context0).getHeight();
    }

    public static int OO00000(Context context0) {
        return AndUtil.OO000000(context0).getWidth();
    }

    public static Size OO000000(Context context0) {
    }

    public static float QQOO(float f) {
    }

    public static float QQOOO(float f) {
    }

    public static boolean QQOOOO(float f) {
    }

    public static boolean TA() {
    }

    public static int TB() {
    }

    public static void TC() {
    }

    public static float TD() {
    }

    public static boolean TE() {
    }

    public static boolean TF() {
        return (Pandora.getContext().getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static String TG() {
    }

    public static String TH() {
    }

    public static void Tz() {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        return Pandora.getContext().getPackageManager().queryIntentActivities(intent0, 0x10000).size() > 0;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object[] arr_object) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1) {
        return Math.abs(point0.x - point1.x) < 60 && Math.abs(point0.y - point1.y) < 60;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f) {
    }

    public static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object[] arr_object) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0, int v, Object[] arr_object) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0, String s, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJILatLng dJILatLng0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, LocationCoordinate2D locationCoordinate2D0) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public static String dA(String s) {
    }

    public static boolean dB(String s) {
    }

    public static String dC(String s) {
    }

    public static String dD(String s) {
        try {
            return new String(Base64.decode(s.getBytes("UTF-8"), 2), "UTF-8");
        }
        catch(Exception unused_ex) {
            return s;
        }
    }

    public static byte[] dE(String s) {
    }

    public static float getDimension(int v) {
        return Pandora.getContext() == null || v <= 0 ? 0.0f : Pandora.getContext().getResources().getDimension(v);
    }

    public static String getTimeZone() {
    }

    public static int getVersionCode() {
    }

    public static String getVersionName() {
        PackageManager packageManager0 = Pandora.getContext().getPackageManager();
        try {
            PackageInfo packageInfo0 = packageManager0.getPackageInfo("com.dji.industry.pilot", 0);
            if(packageInfo0 != null) {
                return packageInfo0.versionName;
            }
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            packageManager$NameNotFoundException0.printStackTrace();
        }
        return null;
    }

    // String Decryptor: 53 succeeded, 0 failed
    public static String iY(int v) {
    }

    public static CharSequence iZ(int v) {
        if(Pandora.getContext() != null && v > 0) {
            return Build.VERSION.SDK_INT < 24 ? Html.fromHtml(Pandora.getContext().getString(v)) : Html.fromHtml(Pandora.getContext().getString(v), 0);
        }
        return "";
    }

    public static String[] ja(int v) {
    }

    public static int jb(int v) {
    }

    public static Drawable jc(int v) {
        return Pandora.getContext() == null || v <= 0 ? null : Pandora.getContext().getResources().getDrawable(v);
    }

    public static String jd(int v) {
    }

    public static void v(View view0) {
    }

    final class com.dji.industry.pandora.utils.AndUtil.1 implements FileFilter {
        @Override
        public boolean accept(File file0) {
            String s = file0.getName();
            if(s.startsWith("cpu")) {
                int v = 3;
                while(v < s.length()) {
                    if(s.charAt(v) >= 0x30 && s.charAt(v) <= 57) {
                        ++v;
                        continue;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
    }

}

