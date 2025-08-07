package net.tsz.afinal;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import net.tsz.afinal.http.AjaxCallBack;
import net.tsz.afinal.http.AjaxParams;
import net.tsz.afinal.http.HttpHandler;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HttpContext;

public class FinalHttp {
    static class InflatingEntity extends HttpEntityWrapper {
        public InflatingEntity(HttpEntity httpEntity0) {
        }

        public InputStream getContent() throws IOException {
        }

        public long getContentLength() {
            return -1L;
        }
    }

    private static final int DEFAULT_SOCKET_BUFFER_SIZE;
    private static final String ENCODING_GZIP;
    private static final String HEADER_ACCEPT_ENCODING;
    private String charset;
    private final Map clientHeaderMap;
    private static final Executor executor;
    private final DefaultHttpClient httpClient;
    private final HttpContext httpContext;
    private static int httpThreadCount;
    private static int maxConnections;
    private static int maxRetries;
    private static final ThreadFactory sThreadFactory;
    private static int socketTimeout;

    static {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxCallBack ajaxCallBack0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0) {
        return this.putSync(s, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ajaxParams0), null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0) {
        return this.postSync(s, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ajaxParams0), null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ajaxParams0), null, ajaxCallBack0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinalHttp finalHttp0) {
    }

    private HttpEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxParams ajaxParams0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, AjaxParams ajaxParams0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, AjaxParams ajaxParams0, String s1) {
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, AjaxCallBack ajaxCallBack0) {
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0, String s1, AjaxCallBack ajaxCallBack0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, ajaxParams0, s1, false, ajaxCallBack0);
    }

    public HttpHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0, String s1, boolean z, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, AjaxParams ajaxParams0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, AjaxParams ajaxParams0, AjaxCallBack ajaxCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Header[] arr_header, HttpEntity httpEntity0, String s1, AjaxCallBack ajaxCallBack0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultHttpClient defaultHttpClient0, HttpContext httpContext0, HttpUriRequest httpUriRequest0, String s, AjaxCallBack ajaxCallBack0) {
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
        Scheme scheme0 = new Scheme("https", sSLSocketFactory0, 443);
        this.httpClient.getConnectionManager().getSchemeRegistry().register(scheme0);
    }

    public void configTimeout(int v) {
    }

    public void configUserAgent(String s) {
    }

    public Object deleteSync(String s) {
    }

    public Object deleteSync(String s, Header[] arr_header) {
        HttpDelete httpDelete0 = new HttpDelete(s);
        if(arr_header != null) {
            httpDelete0.setHeaders(arr_header);
        }
        return this.sendSyncRequest(this.httpClient, this.httpContext, ((HttpUriRequest)httpDelete0), null);
    }

    public HttpClient getHttpClient() {
    }

    public HttpContext getHttpContext() {
        return this.httpContext;
    }

    public Object getSync(String s) {
    }

    public Object postSync(String s) {
    }

    public Object postSync(String s, HttpEntity httpEntity0, String s1) {
    }

    public Object postSync(String s, Header[] arr_header, HttpEntity httpEntity0, String s1) {
    }

    public Object putSync(String s) {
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

    protected Object sendSyncRequest(DefaultHttpClient defaultHttpClient0, HttpContext httpContext0, HttpUriRequest httpUriRequest0, String s) {
    }

    class net.tsz.afinal.FinalHttp.1 implements ThreadFactory {
        private final AtomicInteger mCount;

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

