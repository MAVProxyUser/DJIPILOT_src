package com.dji.industry.pilot.data.service.converter;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Source;

public class FileResponseBody extends ResponseBody {
    private ResponseBody bqn;
    private BufferedSource bqp;
    private RetrofitCallback cTG;

    public FileResponseBody(ResponseBody responseBody0, RetrofitCallback retrofitCallback0) {
        this.bqn = responseBody0;
        this.cTG = retrofitCallback0;
    }

    static RetrofitCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileResponseBody fileResponseBody0) {
    }

    static ResponseBody Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileResponseBody fileResponseBody0) {
    }

    private Source Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
        return new ForwardingSource(source0) {
            long bytesRead;
            long cTH;
            final FileResponseBody cTI;

            @Override  // okio.ForwardingSource
            public long read(Buffer buffer0, long v) throws IOException {
            }
        };
    }

    @Override  // okhttp3.ResponseBody
    public long contentLength() {
    }

    @Override  // okhttp3.ResponseBody
    public MediaType contentType() {
    }

    @Override  // okhttp3.ResponseBody
    public BufferedSource source() {
    }
}

