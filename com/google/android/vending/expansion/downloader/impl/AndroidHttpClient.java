package com.google.android.vending.expansion.downloader.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpContext;

public final class AndroidHttpClient implements HttpClient {
    class CurlLogger implements HttpRequestInterceptor {
        private CurlLogger(AndroidHttpClient androidHttpClient0) {
        }

        CurlLogger(com.google.android.vending.expansion.downloader.impl.AndroidHttpClient.1 androidHttpClient$10) {
        }

        public void process(HttpRequest httpRequest0, HttpContext httpContext0) throws HttpException, IOException {
        }
    }

    static class LoggingConfiguration {
        private final int level;
        private final String tag;

        private LoggingConfiguration(String s, int v) {
            this.tag = s;
            this.level = v;
        }

        LoggingConfiguration(String s, int v, com.google.android.vending.expansion.downloader.impl.AndroidHttpClient.1 androidHttpClient$10) {
        }

        static boolean access$400(LoggingConfiguration androidHttpClient$LoggingConfiguration0) {
        }

        static void access$600(LoggingConfiguration androidHttpClient$LoggingConfiguration0, String s) {
            androidHttpClient$LoggingConfiguration0.println(s);
        }

        private boolean isLoggable() {
            return Log.isLoggable(this.tag, this.level);
        }

        private void println(String s) {
            Log.println(this.level, this.tag, s);
        }
    }

    public static long DEFAULT_SYNC_MIN_GZIP_BYTES;
    private static final int SOCKET_OPERATION_TIMEOUT;
    private static final String TAG;
    private volatile LoggingConfiguration curlConfiguration;
    private final HttpClient delegate;
    private RuntimeException mLeakedException;
    static Class sSslSessionCacheClass;
    private static final HttpRequestInterceptor sThreadCheckInterceptor;

    static {
        try {
            AndroidHttpClient.sSslSessionCacheClass = Class.forName("android.net.SSLSessionCache");
        }
        catch(Exception unused_ex) {
        }
        AndroidHttpClient.DEFAULT_SYNC_MIN_GZIP_BYTES = 0x100L;
        AndroidHttpClient.sThreadCheckInterceptor = new HttpRequestInterceptor() {
            {
                super();
            }

            public void process(HttpRequest httpRequest0, HttpContext httpContext0) {
                if(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
                    throw new RuntimeException("This thread forbids HTTP requests");
                }
            }
        };
    }

    private AndroidHttpClient(ClientConnectionManager clientConnectionManager0, HttpParams httpParams0) {

        class com.google.android.vending.expansion.downloader.impl.AndroidHttpClient.2 extends DefaultHttpClient {
            com.google.android.vending.expansion.downloader.impl.AndroidHttpClient.2(AndroidHttpClient androidHttpClient0, ClientConnectionManager clientConnectionManager0, HttpParams httpParams0) {
            }

            protected HttpContext createHttpContext() {
            }

            protected BasicHttpProcessor createHttpProcessor() {
            }
        }

    }

    static HttpRequestInterceptor access$000() {
        return AndroidHttpClient.sThreadCheckInterceptor;
    }

    static LoggingConfiguration access$300(AndroidHttpClient androidHttpClient0) {
    }

    static String access$500(HttpUriRequest httpUriRequest0, boolean z) throws IOException {
    }

    public void close() {
        if(this.mLeakedException != null) {
            this.getConnectionManager().shutdown();
            this.mLeakedException = null;
        }
    }

    public void disableCurlLogging() {
    }

    public void enableCurlLogging(String s, int v) {
    }

    public Object execute(HttpHost httpHost0, HttpRequest httpRequest0, ResponseHandler responseHandler0) throws IOException, ClientProtocolException {
    }

    public Object execute(HttpHost httpHost0, HttpRequest httpRequest0, ResponseHandler responseHandler0, HttpContext httpContext0) throws IOException, ClientProtocolException {
    }

    public Object execute(HttpUriRequest httpUriRequest0, ResponseHandler responseHandler0) throws IOException, ClientProtocolException {
    }

    public Object execute(HttpUriRequest httpUriRequest0, ResponseHandler responseHandler0, HttpContext httpContext0) throws IOException, ClientProtocolException {
    }

    public HttpResponse execute(HttpHost httpHost0, HttpRequest httpRequest0) throws IOException {
        return this.delegate.execute(httpHost0, httpRequest0);
    }

    public HttpResponse execute(HttpHost httpHost0, HttpRequest httpRequest0, HttpContext httpContext0) throws IOException {
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest0) throws IOException {
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest0, HttpContext httpContext0) throws IOException {
        return this.delegate.execute(httpUriRequest0, httpContext0);
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
        RuntimeException runtimeException0 = this.mLeakedException;
        if(runtimeException0 != null) {
            Log.e("AndroidHttpClient", "Leak found", runtimeException0);
            this.mLeakedException = null;
        }
    }

    public static AbstractHttpEntity getCompressedEntity(byte[] arr_b, ContentResolver contentResolver0) throws IOException {
        if(((long)arr_b.length) < AndroidHttpClient.getMinGzipSize(contentResolver0)) {
            return new ByteArrayEntity(arr_b);
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream0 = new GZIPOutputStream(byteArrayOutputStream0);
        gZIPOutputStream0.write(arr_b);
        gZIPOutputStream0.close();
        AbstractHttpEntity abstractHttpEntity0 = new ByteArrayEntity(byteArrayOutputStream0.toByteArray());
        abstractHttpEntity0.setContentEncoding("gzip");
        return abstractHttpEntity0;
    }

    public ClientConnectionManager getConnectionManager() {
    }

    public static long getMinGzipSize(ContentResolver contentResolver0) {
    }

    public HttpParams getParams() {
        return this.delegate.getParams();
    }

    public static InputStream getUngzippedContent(HttpEntity httpEntity0) throws IOException {
    }

    public static void modifyRequestToAcceptGzipResponse(HttpRequest httpRequest0) {
    }

    public static AndroidHttpClient newInstance(String s) {
    }

    public static AndroidHttpClient newInstance(String s, Context context0) {
    }

    public static long parseDate(String s) {
    }

    private static String toCurl(HttpUriRequest httpUriRequest0, boolean z) throws IOException {
    }
}

