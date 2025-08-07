package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Source;

public class ProgressTouchableResponseBody extends ResponseBody {
    private OSSRequest bqd;
    private final ResponseBody bqn;
    private OSSProgressCallback bqo;
    private BufferedSource bqp;

    public ProgressTouchableResponseBody(ResponseBody responseBody0, ExecutionContext executionContext0) {
    }

    static ResponseBody Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressTouchableResponseBody progressTouchableResponseBody0) {
    }

    static OSSRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressTouchableResponseBody progressTouchableResponseBody0) {
    }

    static OSSProgressCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressTouchableResponseBody progressTouchableResponseBody0) {
        return progressTouchableResponseBody0.bqo;
    }

    @Override  // okhttp3.ResponseBody
    public long contentLength() {
    }

    @Override  // okhttp3.ResponseBody
    public MediaType contentType() {
    }

    private Source source(Source source0) {
        return new ForwardingSource(source0) {
            private long bqq;
            final ProgressTouchableResponseBody bqr;

            {
                ProgressTouchableResponseBody.this = progressTouchableResponseBody0;
                super(source0);
                this.bqq = 0L;
            }

            @Override  // okio.ForwardingSource
            public long read(Buffer buffer0, long v) throws IOException {
            }
        };
    }

    @Override  // okhttp3.ResponseBody
    public BufferedSource source() {
    }
}

