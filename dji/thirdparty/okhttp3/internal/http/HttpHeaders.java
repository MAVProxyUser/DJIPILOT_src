package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.Challenge;
import dji.thirdparty.okhttp3.CookieJar;
import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.internal.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HttpHeaders {
    private static final Pattern PARAMETER;
    private static final String QUOTED_STRING;
    private static final String TOKEN;

    static {
        HttpHeaders.PARAMETER = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");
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

    public static List parseChallenges(Headers headers0, String s) {
        List list0 = new ArrayList();
        for(Object object0: headers0.values(s)) {
            String s1 = (String)object0;
            int v = s1.indexOf(0x20);
            if(v == -1) {
                continue;
            }
            String s2 = s1.substring(0, v);
            Matcher matcher0 = HttpHeaders.PARAMETER.matcher(s1);
            String s3 = null;
            String s4 = null;
            while(matcher0.find(v)) {
                if(s1.regionMatches(true, matcher0.start(1), "realm", 0, 5)) {
                    s3 = matcher0.group(3);
                }
                else if(s1.regionMatches(true, matcher0.start(1), "charset", 0, 7)) {
                    s4 = matcher0.group(3);
                }
                if(s3 != null && s4 != null) {
                    break;
                }
                v = matcher0.end();
            }
            if(s3 == null) {
                continue;
            }
            Challenge challenge0 = new Challenge(s2, s3);
            if(s4 != null) {
                if(!s4.equalsIgnoreCase("UTF-8")) {
                    continue;
                }
                challenge0 = challenge0.withCharset(Util.UTF_8);
            }
            list0.add(challenge0);
        }
        return list0;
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

    public static void receiveHeaders(CookieJar cookieJar0, HttpUrl httpUrl0, Headers headers0) {
    }

    public static int skipUntil(String s, int v, String s1) {
    }

    public static int skipWhitespace(String s, int v) {
    }

    private static long stringToLong(String s) {
        if(s == null) {
            return -1L;
        }
        try {
            return Long.parseLong(s);
        }
        catch(NumberFormatException unused_ex) {
            return -1L;
        }
    }

    public static Set varyFields(Headers headers0) {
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

