package com.amap.api.services.a;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.json.JSONException;

public class j {
    public static double a(double f) {
    }

    public static String a(LatLonPoint latLonPoint0) {
    }

    public static String a(Date date0) {
        return date0 == null ? "" : new SimpleDateFormat("HH:mm").format(date0);
    }

    public static String a(List list0) {
    }

    public static String a(List list0, String s) {
    }

    private static void a(int v, String s) throws AMapException, JSONException {
    }

    public static void a(Throwable throwable0, String s, String s1) {
    }

    public static boolean a(String s) {
    }

    public static void b(String s) throws AMapException {
    }

    public static Date c(String s) {
        if(s != null && !s.trim().equals("")) {
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("HHmm");
            try {
                return simpleDateFormat0.parse(s);
            }
            catch(ParseException parseException0) {
                j.a(parseException0, "CoreUtil", "parseString2Time");
            }
        }
        return null;
    }

    public static Date d(String s) {
    }
}

