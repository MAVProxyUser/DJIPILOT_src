package dji.thirdparty.okhttp3.internal;

import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.RequestBody;
import dji.thirdparty.okhttp3.ResponseBody;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.X509TrustManager;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;

public final class Util {
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final RequestBody EMPTY_REQUEST;
    public static final ResponseBody EMPTY_RESPONSE;
    public static final String[] EMPTY_STRING_ARRAY;
    public static final Charset ISO_8859_1;
    public static final Comparator NATURAL_ORDER;
    public static final TimeZone UTC;
    private static final Charset UTF_16_BE;
    private static final ByteString UTF_16_BE_BOM;
    private static final Charset UTF_16_LE;
    private static final ByteString UTF_16_LE_BOM;
    private static final Charset UTF_32_BE;
    private static final ByteString UTF_32_BE_BOM;
    private static final Charset UTF_32_LE;
    private static final ByteString UTF_32_LE_BOM;
    public static final Charset UTF_8;
    private static final ByteString UTF_8_BOM;
    private static final Pattern VERIFY_AS_IP_ADDRESS;
    private static final Method addSuppressedExceptionMethod;

    static {
    }

    public static void addSuppressedIfPossible(Throwable throwable0, Throwable throwable1) {
    }

    public static AssertionError assertionError(String s, Exception exception0) {
    }

    public static Charset bomAwareCharset(BufferedSource bufferedSource0, Charset charset0) throws IOException {
    }

    public static String canonicalizeHost(String s) {
    }

    public static int checkDuration(String s, long v, TimeUnit timeUnit0) {
    }

    public static void checkOffsetAndCount(long v, long v1, long v2) {
    }

    public static void closeQuietly(Closeable closeable0) {
    }

    public static void closeQuietly(ServerSocket serverSocket0) {
    }

    public static void closeQuietly(Socket socket0) {
    }

    public static String[] concat(String[] arr_s, String s) {
    }

    private static boolean containsInvalidHostnameAsciiCodes(String s) {
    }

    public static int decodeHexDigit(char c) {
    }

    private static boolean decodeIpv4Suffix(String s, int v, int v1, byte[] arr_b, int v2) {
    }

    private static InetAddress decodeIpv6(String s, int v, int v1) {
    }

    public static int delimiterOffset(String s, int v, int v1, char c) {
    }

    public static int delimiterOffset(String s, int v, int v1, String s1) {
    }

    public static boolean discard(Source source0, int v, TimeUnit timeUnit0) {
    }

    public static boolean equal(Object object0, Object object1) {
        return object0 == object1 || object0 != null && (object0.equals(object1));
    }

    public static String format(String s, Object[] arr_object) {
    }

    public static String hostHeader(HttpUrl httpUrl0, boolean z) {
    }

    public static List immutableList(List list0) {
    }

    public static List immutableList(Object[] arr_object) {
    }

    public static Map immutableMap(Map map0) {
    }

    public static int indexOf(Comparator comparator0, String[] arr_s, String s) {
    }

    public static int indexOfControlOrNonAscii(String s) {
    }

    private static String inet6AddressToAscii(byte[] arr_b) {
    }

    public static String[] intersect(Comparator comparator0, String[] arr_s, String[] arr_s1) {
    }

    public static boolean isAndroidGetsocknameError(AssertionError assertionError0) {
    }

    public static boolean nonEmptyIntersection(Comparator comparator0, String[] arr_s, String[] arr_s1) {
        if(arr_s != null && arr_s1 != null && arr_s.length != 0 && arr_s1.length != 0) {
            for(int v = 0; v < arr_s.length; ++v) {
                String s = arr_s[v];
                for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                    if(comparator0.compare(s, arr_s1[v1]) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static X509TrustManager platformTrustManager() {
    }

    public static boolean skipAll(Source source0, int v, TimeUnit timeUnit0) throws IOException {
    }

    public static int skipLeadingAsciiWhitespace(String s, int v, int v1) {
        while(v < v1) {
            switch(s.charAt(v)) {
                case 9: 
                case 10: 
                case 12: 
                case 13: 
                case 0x20: {
                    break;
                }
                default: {
                    return v;
                }
            }
            ++v;
        }
        return v1;
    }

    public static int skipTrailingAsciiWhitespace(String s, int v, int v1) {
    }

    public static ThreadFactory threadFactory(String s, boolean z) {

        class dji.thirdparty.okhttp3.internal.Util.2 implements ThreadFactory {
            final boolean val$daemon;
            final String val$name;

            dji.thirdparty.okhttp3.internal.Util.2(String s, boolean z) {
                this.val$name = s;
                this.val$daemon = z;
                super();
            }

            @Override
            public Thread newThread(Runnable runnable0) {
                Thread thread0 = new Thread(runnable0, this.val$name);
                thread0.setDaemon(this.val$daemon);
                return thread0;
            }
        }

    }

    public static String trimSubstring(String s, int v, int v1) {
    }

    public static boolean verifyAsIpAddress(String s) {
    }

    class dji.thirdparty.okhttp3.internal.Util.1 implements Comparator {
        dji.thirdparty.okhttp3.internal.Util.1() {
            super();
        }

        @Override
        public int compare(Object object0, Object object1) {
        }

        public int compare(String s, String s1) {
            return s.compareTo(s1);
        }
    }

}

