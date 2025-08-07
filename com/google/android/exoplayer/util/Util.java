package com.google.android.exoplayer.util;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.text.ParseException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Util {
    public static final String DEVICE;
    private static final Pattern ESCAPED_CHARACTER_PATTERN;
    public static final String MANUFACTURER;
    private static final long MAX_BYTES_TO_DRAIN;
    public static final String MODEL;
    public static final int SDK_INT;
    public static final int TYPE_DASH;
    public static final int TYPE_HLS;
    public static final int TYPE_OTHER;
    public static final int TYPE_SS;
    private static final Pattern XS_DATE_TIME_PATTERN;
    private static final Pattern XS_DURATION_PATTERN;

    static {
    }

    public static boolean areEqual(Object object0, Object object1) {
    }

    public static int binarySearchCeil(List list0, Object object0, boolean z, boolean z1) {
    }

    public static int binarySearchCeil(long[] arr_v, long v, boolean z, boolean z1) {
    }

    public static int binarySearchFloor(List list0, Object object0, boolean z, boolean z1) {
        int v = Collections.binarySearch(list0, object0);
        if(v < 0) {
            v = -(v + 2);
            return z1 ? Math.max(0, v) : v;
        }
        if(!z) {
            --v;
        }
        return z1 ? Math.max(0, v) : v;
    }

    public static int binarySearchFloor(long[] arr_v, long v, boolean z, boolean z1) {
    }

    public static int ceilDivide(int v, int v1) {
    }

    public static long ceilDivide(long v, long v1) {
        return (v + v1 - 1L) / v1;
    }

    public static void closeQuietly(DataSource dataSource0) {
    }

    public static void closeQuietly(OutputStream outputStream0) {
    }

    public static boolean contains(Object[] arr_object, Object object0) {
        for(int v = 0; v < arr_object.length; ++v) {
            if(Util.areEqual(arr_object[v], object0)) {
                return true;
            }
        }
        return false;
    }

    public static String escapeFileName(String s) {
    }

    public static byte[] executePost(String s, byte[] arr_b, Map map0) throws IOException {
    }

    public static int[] firstIntegersArray(int v) {
    }

    public static int getBottomInt(long v) {
    }

    public static byte[] getBytesFromHexString(String s) {
        byte[] arr_b = new byte[s.length() / 2];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_b[v] = (byte)((Character.digit(s.charAt(v * 2), 16) << 4) + Character.digit(s.charAt(v * 2 + 1), 16));
        }
        return arr_b;
    }

    public static String getCommaDelimitedSimpleClassNames(Object[] arr_object) {
    }

    public static String getHexStringFromBytes(byte[] arr_b, int v, int v1) {
    }

    public static int getIntegerCodeForString(String s) {
    }

    public static long getLong(int v, int v1) {
    }

    public static DataSpec getRemainderDataSpec(DataSpec dataSpec0, int v) {
    }

    public static int getTopInt(long v) {
    }

    public static String getUserAgent(Context context0, String s) {
    }

    public static int inferContentType(String s) {
    }

    public static boolean isAndroidTv(Context context0) {
        return context0.getPackageManager().hasSystemFeature("android.software.leanback");
    }

    public static boolean isLocalFileUri(Uri uri0) {
    }

    public static void maybeTerminateInputStream(HttpURLConnection httpURLConnection0, long v) {
    }

    public static ExecutorService newSingleThreadExecutor(String s) {
        return Executors.newSingleThreadExecutor(new ThreadFactory(s) {
            final String val$threadName;

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        });
    }

    public static ScheduledExecutorService newSingleThreadScheduledExecutor(String s) {

        final class com.google.android.exoplayer.util.Util.2 implements ThreadFactory {
            final String val$threadName;

            com.google.android.exoplayer.util.Util.2(String s) {
                this.val$threadName = s;
                super();
            }

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        }

    }

    public static long parseXsDateTime(String s) throws ParseException {
    }

    public static long parseXsDuration(String s) {
    }

    public static long scaleLargeTimestamp(long v, long v1, long v2) {
    }

    public static long[] scaleLargeTimestamps(List list0, long v, long v1) {
    }

    public static void scaleLargeTimestampsInPlace(long[] arr_v, long v, long v1) {
    }

    private static boolean shouldEscapeCharacter(char c) {
    }

    public static int[] toArray(List list0) {
    }

    public static byte[] toByteArray(InputStream inputStream0) throws IOException {
    }

    public static String toLowerInvariant(String s) {
    }

    public static String unescapeFileName(String s) {
        int v = s.length();
        int v1 = 0;
        int v3 = 0;
        for(int v2 = 0; v2 < v; ++v2) {
            if(s.charAt(v2) == 37) {
                ++v3;
            }
        }
        if(v3 == 0) {
            return s;
        }
        int v4 = v - v3 * 2;
        StringBuilder stringBuilder0 = new StringBuilder(v4);
        Matcher matcher0 = Util.ESCAPED_CHARACTER_PATTERN.matcher(s);
        while(v3 > 0 && (matcher0.find())) {
            int v5 = (char)Integer.parseInt(matcher0.group(1), 16);
            stringBuilder0.append(s, v1, matcher0.start());
            stringBuilder0.append(((char)v5));
            v1 = matcher0.end();
            --v3;
        }
        if(v1 < v) {
            stringBuilder0.append(s, v1, v);
        }
        return stringBuilder0.length() == v4 ? stringBuilder0.toString() : null;
    }
}

