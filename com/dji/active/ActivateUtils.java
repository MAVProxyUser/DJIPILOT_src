package com.dji.active;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ListView;
import dji.log.DJILogHelper;
import dji.midware.util.BytesUtil;
import java.security.SignatureException;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class ActivateUtils {
    private static final String bGa;
    private static final String bGb;
    private static final String bGc;
    private static final String bGd;
    private static final String bGe;
    private static final String bGf;
    private static final String bGg;
    private static final String bGh;

    public static boolean FM() {
    }

    public static boolean FN() {
    }

    public static boolean FO() {
    }

    public static boolean FP() {
        return "fr".equalsIgnoreCase(Locale.getDefault().getLanguage());
    }

    public static boolean Illlllllllllll(Context context0) {
    }

    public static boolean Illllllllllllll(Context context0) {
    }

    public static boolean Illlllllllllllll(Context context0) {
    }

    public static boolean Illllllllllllllll(Context context0) {
    }

    public static int Illlllllllllllllll(Context context0) {
        Display display0 = ((WindowManager)context0.getSystemService("window")).getDefaultDisplay();
        Point point0 = new Point();
        display0.getSize(point0);
        return point0.y;
    }

    public static String Kkkkkkkkkkkkkkkkkk(String s, String s1) throws SignatureException {
        try {
            Mac mac0 = Mac.getInstance("HmacSHA1");
            mac0.init(new SecretKeySpec(s1.getBytes(), "HmacSHA1"));
            Locale locale0 = Locale.ENGLISH;
            return BytesUtil.Llllllll(mac0.doFinal(s.getBytes())).toUpperCase(locale0);
        }
        catch(Exception exception0) {
            throw new SignatureException("Failed to generate HMAC : " + exception0.getMessage());
        }
    }

    public static int Wwwwwwwww(Context context0, int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListView listView0) {
    }

    public static void ad(String s) {
    }

    public static void log(String s) {
        DJILogHelper.getInstance().LOGE("ACTIVATE_NEW", "2024-03-19 05:11:50:911 @" + s, "active");
    }
}

