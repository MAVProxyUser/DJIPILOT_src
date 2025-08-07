package com.mapbox.mapboxsdk.module.http;

import android.os.Build.VERSION;
import android.os.Build;
import com.mapbox.mapboxsdk.http.HttpIdentifier;
import com.mapbox.mapboxsdk.http.HttpRequest;
import com.mapbox.mapboxsdk.http.HttpResponder;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient.Builder;
import okhttp3.OkHttpClient;
import okhttp3.Response;

public class HttpRequestImpl implements HttpRequest {
    static class OkHttpCallback implements Callback {
        private HttpResponder imb;

        OkHttpCallback(HttpResponder httpResponder0) {
        }

        private int Wwwwwwwwwwwwwwwwwwwww(Exception exception0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OkHttpCallback httpRequestImpl$OkHttpCallback0, Call call0, Exception exception0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Call call0, Exception exception0) {
        }

        @Override  // okhttp3.Callback
        public void onFailure(Call call0, IOException iOException0) {
        }

        @Override  // okhttp3.Callback
        public void onResponse(Call call0, Response response0) {
        }
    }

    private Call call;
    static OkHttpClient client;
    private static final String ilZ;
    static final OkHttpClient ima;

    static {
        HttpRequestImpl.ilZ = HttpRequestUtil.qJ(String.format("%s %s (%s) Android/%s (%s)", HttpIdentifier.getIdentifier(), "Mapbox/9.4.2", "617f6afcc", ((int)Build.VERSION.SDK_INT), Build.CPU_ABI));
        HttpRequestImpl.ima = new Builder().dispatcher(HttpRequestImpl.cwQ()).build();
        HttpRequestImpl.client = HttpRequestImpl.ima;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OkHttpClient okHttpClient0) {
    }

    @Override  // com.mapbox.mapboxsdk.http.HttpRequest
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpResponder httpResponder0, long v, String s, String s1, String s2, boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.http.HttpRequest
    public void cqu() {
    }

    private static Dispatcher cwQ() {
    }

    public static void oq(boolean z) {
    }

    public static void or(boolean z) {
    }
}

