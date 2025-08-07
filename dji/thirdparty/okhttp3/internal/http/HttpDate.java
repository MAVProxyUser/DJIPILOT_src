package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.internal.Util;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class HttpDate {
    private static final DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS;
    private static final String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
    public static final long MAX_DATE;
    private static final ThreadLocal STANDARD_DATE_FORMAT;

    static {
    }

    public static String format(Date date0) {
        return ((DateFormat)HttpDate.STANDARD_DATE_FORMAT.get()).format(date0);
    }

    public static Date parse(String s) {
    }

    class dji.thirdparty.okhttp3.internal.http.HttpDate.1 extends ThreadLocal {
        dji.thirdparty.okhttp3.internal.http.HttpDate.1() {
            super();
        }

        @Override
        protected Object initialValue() {
            return this.initialValue();
        }

        protected DateFormat initialValue() {
            DateFormat dateFormat0 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss \'GMT\'", Locale.US);
            dateFormat0.setLenient(false);
            dateFormat0.setTimeZone(Util.UTC);
            return dateFormat0;
        }
    }

}

