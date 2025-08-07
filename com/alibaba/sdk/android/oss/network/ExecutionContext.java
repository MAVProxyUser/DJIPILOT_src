package com.alibaba.sdk.android.oss.network;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import okhttp3.OkHttpClient;

public class ExecutionContext {
    private Context applicationContext;
    private OSSProgressCallback boN;
    private OSSRetryCallback bpQ;
    private OSSRequest bqd;
    private CancellationHandler bqe;
    private OSSCompletedCallback bqf;
    private OkHttpClient client;

    public ExecutionContext(OkHttpClient okHttpClient0, OSSRequest oSSRequest0) {
    }

    public ExecutionContext(OkHttpClient okHttpClient0, OSSRequest oSSRequest0, Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSCompletedCallback oSSCompletedCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSProgressCallback oSSProgressCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRetryCallback oSSRetryCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OkHttpClient okHttpClient0) {
        this.client = okHttpClient0;
    }

    public Context getApplicationContext() {
    }

    public OSSProgressCallback yw() {
        return this.boN;
    }

    public OSSRequest zB() {
    }

    public OkHttpClient zC() {
    }

    public CancellationHandler zD() {
    }

    public OSSCompletedCallback zE() {
    }

    public OSSRetryCallback zu() {
        return this.bpQ;
    }
}

