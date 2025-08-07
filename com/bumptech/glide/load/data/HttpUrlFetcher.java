package com.bumptech.glide.load.data;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.model.GlideUrl;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

public class HttpUrlFetcher implements DataFetcher {
    static class DefaultHttpUrlConnectionFactory implements HttpUrlConnectionFactory {
        private DefaultHttpUrlConnectionFactory() {
        }

        DefaultHttpUrlConnectionFactory(com.bumptech.glide.load.data.HttpUrlFetcher.1 httpUrlFetcher$10) {
        }

        @Override  // com.bumptech.glide.load.data.HttpUrlFetcher$HttpUrlConnectionFactory
        public HttpURLConnection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0) throws IOException {
        }
    }

    interface HttpUrlConnectionFactory {
        HttpURLConnection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL arg1) throws IOException;
    }

    private static final String TAG;
    private volatile boolean bqc;
    private HttpURLConnection buA;
    private InputStream buB;
    private static final int buw;
    private static final HttpUrlConnectionFactory bux;
    private final GlideUrl buy;
    private final HttpUrlConnectionFactory buz;

    static {
        HttpUrlFetcher.bux = new DefaultHttpUrlConnectionFactory(null);
    }

    public HttpUrlFetcher(GlideUrl glideUrl0) {
    }

    HttpUrlFetcher(GlideUrl glideUrl0, HttpUrlConnectionFactory httpUrlFetcher$HttpUrlConnectionFactory0) {
    }

    public InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority priority0) throws Exception {
    }

    private InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpURLConnection httpURLConnection0) throws IOException {
    }

    private InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0, int v, URL uRL1, Map map0) throws IOException {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
    }

    @Override  // com.bumptech.glide.load.data.DataFetcher
    public String getId() {
    }

    class com.bumptech.glide.load.data.HttpUrlFetcher.1 {
    }

}

