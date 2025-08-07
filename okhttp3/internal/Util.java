package okhttp3.internal;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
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
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            if(timeUnit0 != null) {
                long v2 = timeUnit0.toMillis(v);
                if(v2 <= 0x7FFFFFFFL) {
                    if(v2 == 0L && v1 > 0) {
                        throw new IllegalArgumentException(s + " too small.");
                    }
                    return (int)v2;
                }
                throw new IllegalArgumentException(s + " too large.");
            }
            throw new NullPointerException("unit == null");
        }
        throw new IllegalArgumentException(s + " < 0");
    }

    public static void checkOffsetAndCount(long v, long v1, long v2) {
    }

    public static void closeQuietly(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
                return;
            }
            catch(RuntimeException runtimeException0) {
                throw runtimeException0;
            }
            catch(Exception unused_ex) {
                return;
            }
        }
    }

    public static void closeQuietly(ServerSocket serverSocket0) {
    }

    public static void closeQuietly(Socket socket0) {
        if(socket0 != null) {
            try {
                socket0.close();
                return;
            }
            catch(AssertionError assertionError0) {
                if(!Util.isAndroidGetsocknameError(assertionError0)) {
                    throw assertionError0;
                }
            }
            catch(RuntimeException runtimeException0) {
                throw runtimeException0;
            }
            catch(Exception unused_ex) {
                return;
            }
        }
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
        while(v < v1) {
            if(s.charAt(v) == c) {
                return v;
            }
            ++v;
        }
        return v1;
    }

    public static int delimiterOffset(String s, int v, int v1, String s1) {
    }

    public static boolean discard(Source source0, int v, TimeUnit timeUnit0) {
        try {
            return Util.skipAll(source0, v, timeUnit0);
        }
        catch(IOException unused_ex) {
            return false;
        }
    }

    public static boolean equal(Object object0, Object object1) {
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
        for(int v = 0; v < arr_s.length; ++v) {
            if(comparator0.compare(arr_s[v], s) == 0) {
                return v;
            }
        }
        return -1;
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
    }

    public static X509TrustManager platformTrustManager() {
        try {
            TrustManagerFactory trustManagerFactory0 = TrustManagerFactory.getInstance("PKIX");
            trustManagerFactory0.init(((KeyStore)0));
            TrustManager[] arr_trustManager = trustManagerFactory0.getTrustManagers();
            if(arr_trustManager.length == 1 && ((arr_trustManager[0] instanceof X509TrustManager))) {
                return (X509TrustManager)arr_trustManager[0];
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(arr_trustManager));
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw Util.assertionError("No System TLS", generalSecurityException0);
        }
    }

    public static boolean skipAll(Source source0, int v, TimeUnit timeUnit0) throws IOException {
    }

    public static int skipLeadingAsciiWhitespace(String s, int v, int v1) {
    }

    public static int skipTrailingAsciiWhitespace(String s, int v, int v1) {
    }

    public static ThreadFactory threadFactory(String s, boolean z) {
        return new ThreadFactory(s, z) {
            final boolean val$daemon;
            final String val$name;

            {
                this.val$name = s;
                this.val$daemon = z;
                super();
            }

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        };
    }

    public static Headers toHeaders(List list0) {
    }

    public static String trimSubstring(String s, int v, int v1) {
    }

    public static boolean verifyAsIpAddress(String s) {
        return Util.VERIFY_AS_IP_ADDRESS.matcher(s).matches();
    }

    class okhttp3.internal.Util.1 implements Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }

        public int compare(String s, String s1) {
        }
    }

}

