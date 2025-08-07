package okhttp3.internal.http;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;
import okio.ByteString;

public final class HttpHeaders {
    private static final ByteString QUOTED_STRING_DELIMITERS;
    private static final ByteString TOKEN_DELIMITERS;

    static {
        HttpHeaders.QUOTED_STRING_DELIMITERS = ByteString.encodeUtf8("\"\\");
        HttpHeaders.TOKEN_DELIMITERS = ByteString.encodeUtf8("\t ,=");
    }

    public static long contentLength(Headers headers0) {
    }

    public static long contentLength(Response response0) {
    }

    public static boolean hasBody(Response response0) {
    }

    public static boolean hasVaryAll(Headers headers0) {
        return HttpHeaders.varyFields(headers0).contains("*");
    }

    public static boolean hasVaryAll(Response response0) {
    }

    private static void parseChallengeHeader(List list0, Buffer buffer0) {
    }

    public static List parseChallenges(Headers headers0, String s) {
    }

    public static int parseSeconds(String s, int v) {
        long v1;
        try {
            v1 = Long.parseLong(s);
        }
        catch(NumberFormatException unused_ex) {
            return v;
        }
        if(v1 > 0x7FFFFFFFL) {
            return 0x7FFFFFFF;
        }
        return v1 >= 0L ? ((int)v1) : 0;
    }

    private static String readQuotedString(Buffer buffer0) {
    }

    private static String readToken(Buffer buffer0) {
    }

    public static void receiveHeaders(CookieJar cookieJar0, HttpUrl httpUrl0, Headers headers0) {
    }

    private static String repeat(char c, int v) {
        char[] arr_c = new char[v];
        Arrays.fill(arr_c, c);
        return new String(arr_c);
    }

    private static int skipAll(Buffer buffer0, byte b) {
        int v = 0;
        while(!buffer0.exhausted() && buffer0.getByte(0L) == b) {
            ++v;
            buffer0.readByte();
        }
        return v;
    }

    public static int skipUntil(String s, int v, String s1) {
    }

    public static int skipWhitespace(String s, int v) {
    }

    private static boolean skipWhitespaceAndCommas(Buffer buffer0) {
    }

    private static long stringToLong(String s) {
    }

    public static Set varyFields(Headers headers0) {
        int v = headers0.size();
        Set set0 = Collections.emptySet();
        for(int v1 = 0; v1 < v; ++v1) {
            if("Vary".equalsIgnoreCase(headers0.name(v1))) {
                String s = headers0.value(v1);
                if(set0.isEmpty()) {
                    set0 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                }
                String[] arr_s = s.split(",");
                for(int v2 = 0; v2 < arr_s.length; ++v2) {
                    set0.add(arr_s[v2].trim());
                }
            }
        }
        return set0;
    }

    private static Set varyFields(Response response0) {
    }

    public static Headers varyHeaders(Headers headers0, Headers headers1) {
    }

    public static Headers varyHeaders(Response response0) {
    }

    public static boolean varyMatches(Response response0, Headers headers0, Request request0) {
    }
}

