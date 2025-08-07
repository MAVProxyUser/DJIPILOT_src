package dji.sdksharedlib.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateUtils {
    public static Date Bw(String s) {
    }

    public static Date Bx(String s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s) {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat(s, Locale.US);
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat0.format(new Date(v * 1000L));
    }

    private static Date Z(String s, String s1) {
        if(DateUtils.isEmpty(s)) {
            return null;
        }
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat(s1);
        try {
            return simpleDateFormat0.parse(s);
        }
        catch(ParseException unused_ex) {
            return null;
        }
    }

    public static String dXG() {
    }

    public static String dXH() {
    }

    public static int dXI() {
    }

    private static boolean isEmpty(String s) {
    }
}

