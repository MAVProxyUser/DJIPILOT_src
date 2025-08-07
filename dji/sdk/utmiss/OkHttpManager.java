package dji.sdk.utmiss;

import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.OkHttpClient.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class OkHttpManager {
    static class Holder {
        public static final OkHttpManager lLC;

        static {
        }
    }

    public static final MediaType bZw;
    private Builder lLA;

    static {
    }

    private OkHttpManager() {
        TrustManager[] arr_trustManager = {new X509TrustManager() {
            final OkHttpManager lLB;

            @Override  // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
            }
        }};
        try {
            SSLContext sSLContext0 = SSLContext.getInstance("SSL");
            sSLContext0.init(null, arr_trustManager, new SecureRandom());
            SSLSocketFactory sSLSocketFactory0 = sSLContext0.getSocketFactory();
            this.lLA = new Builder().sslSocketFactory(sSLSocketFactory0);
        }
        catch(Exception unused_ex) {
        }
    }

    OkHttpManager(dji.sdk.utmiss.OkHttpManager.1 okHttpManager$10) {
    }

    public OkHttpClient PH() {
    }

    public OkHttpManager SX(int v) {
    }

    public OkHttpManager SY(int v) {
        this.lLA.addInterceptor(new RetryInterceptor(v));
        return this;
    }

    public static OkHttpManager getInstance() {
    }
}

