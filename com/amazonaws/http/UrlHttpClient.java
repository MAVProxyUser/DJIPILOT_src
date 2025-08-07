package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.logging.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

public class UrlHttpClient implements HttpClient {
    public final class CurlBuilder {
        private String content;
        private boolean contentOverflow;
        private final HashMap headers;
        private String method;
        private final URL url;

        public CurlBuilder(UrlHttpClient urlHttpClient0, URL uRL0) {
        }

        public String build() {
        }

        public boolean isValid() {
        }

        public CurlBuilder setContent(String s) {
        }

        public CurlBuilder setContentOverflow(boolean z) {
        }

        public CurlBuilder setHeaders(Map map0) {
        }

        public CurlBuilder setMethod(String s) {
            this.method = s;
            return this;
        }
    }

    private static final int BUFFER_SIZE_MULTIPLIER;
    private static final int DEFAULT_BUFFER_SIZE;
    private static final String TAG;
    private final ClientConfiguration config;
    private static final Log log;
    private SSLContext sc;

    static {
    }

    public UrlHttpClient(ClientConfiguration clientConfiguration0) {
    }

    HttpURLConnection applyHeadersAndMethod(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0) throws ProtocolException {
    }

    HttpURLConnection applyHeadersAndMethod(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0, CurlBuilder urlHttpClient$CurlBuilder0) throws ProtocolException {
        if(httpRequest0.getHeaders() != null && !httpRequest0.getHeaders().isEmpty()) {
            if(urlHttpClient$CurlBuilder0 != null) {
                urlHttpClient$CurlBuilder0.setHeaders(httpRequest0.getHeaders());
            }
            for(Object object0: httpRequest0.getHeaders().entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                String s = (String)map$Entry0.getKey();
                if((s.equals("Content-Length")) || (s.equals("Host"))) {
                    continue;
                }
                httpURLConnection0.setRequestProperty(s, ((String)map$Entry0.getValue()));
            }
        }
        String s1 = httpRequest0.getMethod();
        httpURLConnection0.setRequestMethod(s1);
        if(urlHttpClient$CurlBuilder0 != null) {
            urlHttpClient$CurlBuilder0.setMethod(s1);
        }
        return httpURLConnection0;
    }

    void configureConnection(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0) {
        httpURLConnection0.setConnectTimeout(this.config.getConnectionTimeout());
        httpURLConnection0.setReadTimeout(this.config.getSocketTimeout());
        httpURLConnection0.setInstanceFollowRedirects(false);
        httpURLConnection0.setUseCaches(false);
        if(httpRequest0.isStreaming()) {
            httpURLConnection0.setChunkedStreamingMode(0);
        }
        if(((httpURLConnection0 instanceof HttpsURLConnection)) && this.config.getTrustManager() != null) {
            this.enableCustomTrustManager(((HttpsURLConnection)httpURLConnection0));
        }
    }

    HttpResponse createHttpResponse(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0) throws IOException {
        String s = httpURLConnection0.getResponseMessage();
        int v = httpURLConnection0.getResponseCode();
        InputStream inputStream0 = httpURLConnection0.getErrorStream();
        if(inputStream0 == null && !"HEAD".equals(httpRequest0.getMethod())) {
            try {
                inputStream0 = httpURLConnection0.getInputStream();
            }
            catch(IOException unused_ex) {
            }
        }
        Builder httpResponse$Builder0 = HttpResponse.builder().statusCode(v).statusText(s).content(inputStream0);
        for(Object object0: httpURLConnection0.getHeaderFields().entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(map$Entry0.getKey() == null) {
                continue;
            }
            httpResponse$Builder0.header(((String)map$Entry0.getKey()), ((String)((List)map$Entry0.getValue()).get(0)));
        }
        return httpResponse$Builder0.build();
    }

    private void enableCustomTrustManager(HttpsURLConnection httpsURLConnection0) {
    }

    @Override  // com.amazonaws.http.HttpClient
    public HttpResponse execute(HttpRequest httpRequest0) throws IOException {
    }

    protected HttpURLConnection getUrlConnection(URL uRL0) throws IOException {
    }

    protected void printToLog(String s) {
    }

    @Override  // com.amazonaws.http.HttpClient
    public void shutdown() {
    }

    private void write(InputStream inputStream0, OutputStream outputStream0, CurlBuilder urlHttpClient$CurlBuilder0, ByteBuffer byteBuffer0) throws IOException {
    }

    void writeContentToConnection(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0) throws IOException {
    }

    void writeContentToConnection(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0, CurlBuilder urlHttpClient$CurlBuilder0) throws IOException {
    }
}

