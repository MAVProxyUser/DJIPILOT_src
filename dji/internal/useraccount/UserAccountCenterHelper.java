package dji.internal.useraccount;

import android.os.Build.VERSION;
import android.os.Build;
import dji.midware.util.HmacEncryptUtil;
import dji.thirdparty.afinal.utils.HttpsHelper.DJIX509TrustManager;
import dji.thirdparty.afinal.utils.HttpsHelper;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.OkHttpClient.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.RequestBody;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocketFactory;

public class UserAccountCenterHelper {
    private static final String eMn;
    private static final String jMZ;
    private static final String jNa;
    private static final String jNb;
    private static final String jNc;
    private static final String jNd;
    private static final String jNe;
    private static final String jNf;
    private static final String jNg;
    private static final String jNh;
    private static final String jNi;
    private static final String jNj;
    private static final String jNk;

    public static RequestBody dgJ() {
    }

    public static OkHttpClient dgK() {
        String s = "android-" + Build.VERSION.RELEASE + "-" + "4.12";
        String s1 = Build.SERIAL;
        String s2 = System.currentTimeMillis() + "";
        Builder okHttpClient$Builder0 = new Builder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS);
        SSLSocketFactory sSLSocketFactory0 = HttpsHelper.getDJISSLSocketFactoryForJavax();
        DJIX509TrustManager httpsHelper$DJIX509TrustManager0 = HttpsHelper.getTrustManager();
        return okHttpClient$Builder0.addNetworkInterceptor(new Interceptor(s, s1, s2, "1cf7b397-4157-4b44-943f-93e313d9c919", HmacEncryptUtil.Q(("AppId-Mcmobile_sdkClientName-Mc" + s + "DeviceId-Mc" + s1 + "InvokeId-Mc" + "1cf7b397-4157-4b44-943f-93e313d9c919" + "Timestamp-Mc" + s2), "677f5381-234d-4591-80db-33cf3203cc06")) {
            final String jNl;
            final String jNm;
            final String jNn;
            final String jNo;
            final String jNp;

            @Override  // dji.thirdparty.okhttp3.Interceptor
            public Response intercept(Chain interceptor$Chain0) throws IOException {
            }
        }).sslSocketFactory(sSLSocketFactory0, httpsHelper$DJIX509TrustManager0).build();
    }

    public static HttpUrl wV(String s) {
    }

    public static RequestBody wW(String s) {
        return new dji.thirdparty.okhttp3.FormBody.Builder().add("token", s + "").build();
    }
}

