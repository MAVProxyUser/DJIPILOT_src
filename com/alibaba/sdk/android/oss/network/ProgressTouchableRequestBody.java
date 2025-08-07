package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

public class ProgressTouchableRequestBody extends RequestBody {
    private static final int SEGMENT_SIZE;
    private OSSRequest bqd;
    private OSSProgressCallback bqm;
    private long contentLength;
    private String contentType;
    private InputStream inputStream;

    public ProgressTouchableRequestBody(InputStream inputStream0, long v, String s, ExecutionContext executionContext0) {
    }

    @Override  // okhttp3.RequestBody
    public long contentLength() throws IOException {
    }

    @Override  // okhttp3.RequestBody
    public MediaType contentType() {
    }

    @Override  // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink0) throws IOException {
        Source source0 = Okio.source(this.inputStream);
        long v = 0L;
        while(true) {
        label_2:
            long v1 = this.contentLength;
            if(v >= v1) {
                break;
            }
            long v2 = source0.read(bufferedSink0.buffer(), Math.min(v1 - v, 0x800L));
            if(v2 == -1L) {
                break;
            }
            v += v2;
            bufferedSink0.flush();
            OSSProgressCallback oSSProgressCallback0 = this.bqm;
            if(oSSProgressCallback0 == null || v == 0L) {
                goto label_2;
            }
            oSSProgressCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bqd, v, this.contentLength);
        }
        if(source0 != null) {
            source0.close();
        }
    }
}

