package dji.pilot.flyunlimit.util;

import com.dji.http.interceptor.LDMInterceptor;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.utils.HttpsHelper;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.OkHttpClient.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class FlyfrbHttpHelper {
    public @interface HttpMethod {
    }

    private static final String lzA;
    public static final String lzB;
    public static final String lzC;
    public static final String lzD;
    public static final MediaType lzE;
    public static final String lzF;
    private static String lzG;
    private static OkHttpClient lzH;
    private static final String lzt;
    private static final String lzu;
    private static final String lzv;
    private static final String lzw;
    private static final String lzx;
    private static final String lzy;
    private static final String lzz;

    static {
    }

    public static boolean Kkkkkkk(String s, String s1, String s2) {
    }

    public static OkHttpClient PH() {
        OkHttpClient okHttpClient0;
        Class class0 = FlyfrbHttpHelper.class;
        synchronized(class0) {
            if(FlyfrbHttpHelper.lzH == null) {
                FlyfrbHttpHelper.lzH = new Builder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(HttpsHelper.getDJISSLSocketFactoryForJavax(), HttpsHelper.getTrustManager()).addInterceptor(new LDMInterceptor()).build();
            }
            okHttpClient0 = FlyfrbHttpHelper.lzH;
        }
        return okHttpClient0;
    }

    public static dji.thirdparty.okhttp3.Request.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpUrl httpUrl0, String s, long v, String s1) {
        return FlyfrbHttpHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, httpUrl0, s, v, s1);
    }

    public static dji.thirdparty.okhttp3.Request.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.thirdparty.okhttp3.Request.Builder request$Builder0, HttpUrl httpUrl0, String s, long v, String s1) {
    }

    public static dji.thirdparty.okhttp3.Request.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, long v, String s2) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Response response0) throws IOException {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, String s) {
    }

    public static String dLM() {
    }

    public static FinalHttp dLN() {
    }

    public static String dLO() {
    }
}

