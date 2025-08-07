package dji.thirdparty.afinal;

import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.AjaxParams;
import dji.thirdparty.afinal.http.HttpHandler;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

public class FinalHttp {
    static final class EasyX509TrustManager implements X509TrustManager {
        private X509TrustManager defaultTM;

        public EasyX509TrustManager(KeyStore keyStore0) throws NoSuchAlgorithmException, KeyStoreException {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
        }

        private X509TrustManager findTrustManager(TrustManager[] arr_trustManager) {
            for(int v = 0; v < arr_trustManager.length; ++v) {
                TrustManager trustManager0 = arr_trustManager[v];
                if((trustManager0 instanceof X509TrustManager)) {
                    return (X509TrustManager)trustManager0;
                }
            }
            return null;
        }

        @Override  // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
        }

        private boolean searchRootCert(X509Certificate x509Certificate0) {
        }
    }

    static class InflatingEntity extends HttpEntityWrapper {
        public InflatingEntity(HttpEntity httpEntity0) {
        }

        public InputStream getContent() throws IOException {
        }

        public long getContentLength() {
        }
    }

    static final class MySSLSocketFactory extends SSLSocketFactory {
        private SSLContext mSslContext;

        public MySSLSocketFactory(KeyStore keyStore0) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        }

        @Override  // org.apache.http.conn.ssl.SSLSocketFactory
        public Socket createSocket() throws IOException {
            return this.mSslContext.getSocketFactory().createSocket();
        }

        @Override  // org.apache.http.conn.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket0, String s, int v, boolean z) throws IOException, UnknownHostException {
            return this.mSslContext.getSocketFactory().createSocket(socket0, s, v, z);
        }
    }

    static final class SpaceRedirectHandler extends DefaultRedirectHandler {
        private SpaceRedirectHandler() {
        }

        SpaceRedirectHandler(dji.thirdparty.afinal.FinalHttp.1 finalHttp$10) {
        }

        public URI getLocationURI(HttpResponse httpResponse0, HttpContext httpContext0) throws ProtocolException {
        }

        public boolean isRedirectRequested(HttpResponse httpResponse0, HttpContext httpContext0) {
        }

        private URI sanitizeUrl(String s) throws ProtocolException {
            try {
                URL uRL0 = new URL(URLDecoder.decode(s, "UTF-8"));
                return new URI(uRL0.getProtocol(), uRL0.getUserInfo(), uRL0.getHost(), uRL0.getPort(), uRL0.getPath(), uRL0.getQuery(), uRL0.getRef());
            }
            catch(Exception exception0) {
                throw new ProtocolException(exception0.getMessage(), exception0);
            }
        }
    }

    private static final int DEFAULT_SOCKET_BUFFER_SIZE;
    private static final String ENCODING_GZIP;
    private static final String HEADER_ACCEPT_ENCODING;
    private static final String TAG;
    private String charset;
    private final Map clientHeaderMap;
    private static final Executor executor;
    private final DefaultHttpClient httpClient;
    private final HttpContext httpContext;
    private static int httpThreadCount;
    private static int maxConnections;
    private static int maxRetries;
    private static final ThreadFactory sThreadFactory;
    private static int socketConnectTimeout;
    private static int socketSoTimeout;
    private static int socketTimeout;

    static {
    }

    static Map access$000(FinalHttp finalHttp0) {
    }

    static String access$200() {
    }

    private HttpEntityEnclosingRequestBase addEntityToRequestBase(HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase0, HttpEntity httpEntity0) {
    }

    public void addHeader(String s, String s1) {
    }

    public void configCharset(String s) {
    }

    public void configCookieStore(CookieStore cookieStore0) {
    }

    public void configRequestExecutionRetryCount(int v) {
    }

    public void configSSLSocketFactory(SSLSocketFactory sSLSocketFactory0) {
    }

    public void configTimeout(int v) {
    }

    private void configUserAgent(String s) {
    }

    public void delete(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void delete(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public void delete(String s, Header[] arr_header, AjaxCallBack ajaxCallBack0) {
    }

    public Object deleteSync(String s) {
    }

    public Object deleteSync(String s, Header[] arr_header) {
    }

    public HttpHandler download(String s, AjaxParams ajaxParams0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler download(String s, AjaxParams ajaxParams0, String s1, boolean z, boolean z1, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler download(String s, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler download(String s, String s1, boolean z, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler downloadCheck(String s, String s1, boolean z, boolean z1, AjaxCallBack ajaxCallBack0) {
    }

    public void get(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void get(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public void get(String s, Header[] arr_header, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public HttpClient getHttpClient() {
    }

    public HttpContext getHttpContext() {
    }

    public Object getSync(String s) {
    }

    public Object getSync(String s, AjaxParams ajaxParams0) {
    }

    public Object getSync(String s, Header[] arr_header, AjaxParams ajaxParams0) {
    }

    public static String getUrlWithQueryString(String s, AjaxParams ajaxParams0) {
    }

    private HttpEntity paramsToEntity(AjaxParams ajaxParams0) {
    }

    public void post(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void post(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public void post(String s, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void post(String s, Header[] arr_header, AjaxParams ajaxParams0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void post(String s, Header[] arr_header, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler postDownload(String s, String s1, HttpEntity httpEntity0, String s2, boolean z, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler postDownload(String s, String s1, HttpEntity httpEntity0, String s2, boolean z, boolean z1, AjaxCallBack ajaxCallBack0) {
    }

    public Object postSync(String s) {
        return this.postSync(s, null);
    }

    public Object postSync(String s, AjaxParams ajaxParams0) {
    }

    public Object postSync(String s, HttpEntity httpEntity0, String s1) {
    }

    public Object postSync(String s, Header[] arr_header, AjaxParams ajaxParams0, String s1) {
        HttpPost httpPost0 = new HttpPost(s);
        if(ajaxParams0 != null) {
            ((HttpEntityEnclosingRequestBase)httpPost0).setEntity(this.paramsToEntity(ajaxParams0));
        }
        if(arr_header != null) {
            ((HttpEntityEnclosingRequestBase)httpPost0).setHeaders(arr_header);
        }
        return this.sendSyncRequest(this.httpClient, this.httpContext, ((HttpUriRequest)httpPost0), s1);
    }

    public Object postSync(String s, Header[] arr_header, HttpEntity httpEntity0, String s1) {
    }

    public void put(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void put(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public void put(String s, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void put(String s, Header[] arr_header, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public Object putSync(String s) {
        return this.putSync(s, null);
    }

    public Object putSync(String s, AjaxParams ajaxParams0) {
    }

    public Object putSync(String s, HttpEntity httpEntity0, String s1) {
        return this.putSync(s, null, httpEntity0, s1);
    }

    public Object putSync(String s, Header[] arr_header, HttpEntity httpEntity0, String s1) {
        HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase0 = this.addEntityToRequestBase(((HttpEntityEnclosingRequestBase)new HttpPut(s)), httpEntity0);
        if(arr_header != null) {
            httpEntityEnclosingRequestBase0.setHeaders(arr_header);
        }
        return this.sendSyncRequest(this.httpClient, this.httpContext, ((HttpUriRequest)httpEntityEnclosingRequestBase0), s1);
    }

    protected void sendRequest(DefaultHttpClient defaultHttpClient0, HttpContext httpContext0, HttpUriRequest httpUriRequest0, String s, AjaxCallBack ajaxCallBack0) {
        if(s != null) {
            httpUriRequest0.addHeader("Content-Type", s);
        }
        new HttpHandler(((AbstractHttpClient)defaultHttpClient0), httpContext0, ajaxCallBack0, this.charset).executeOnExecutor(FinalHttp.executor, new Object[]{httpUriRequest0});
    }

    protected Object sendSyncRequest(DefaultHttpClient defaultHttpClient0, HttpContext httpContext0, HttpUriRequest httpUriRequest0, String s) {
    }

    final class dji.thirdparty.afinal.FinalHttp.1 implements ThreadFactory {
        private final AtomicInteger mCount;

        @Override
        public Thread newThread(Runnable runnable0) {
            Thread thread0 = new Thread(runnable0, "FinalHttp #" + this.mCount.getAndIncrement());
            thread0.setPriority(4);
            return thread0;
        }
    }

}

