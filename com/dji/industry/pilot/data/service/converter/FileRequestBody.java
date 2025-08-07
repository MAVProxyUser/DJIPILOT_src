package com.dji.industry.pilot.data.service.converter;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

public class FileRequestBody extends RequestBody {
    private RequestBody cTC;
    private RetrofitCallback cTD;
    private BufferedSink cTE;

    public FileRequestBody(RequestBody requestBody0, RetrofitCallback retrofitCallback0) {
    }

    static RetrofitCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRequestBody fileRequestBody0) {
    }

    private Sink Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sink sink0) {
        return new ForwardingSink(sink0) {
            long bytesWritten;
            final FileRequestBody cTF;
            long contentLength;

            @Override  // okio.ForwardingSink
            public void write(Buffer buffer0, long v) throws IOException {
            }
        };
    }

    @Override  // okhttp3.RequestBody
    public long contentLength() throws IOException {
    }

    @Override  // okhttp3.RequestBody
    public MediaType contentType() {
    }

    @Override  // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink0) throws IOException {
        if((bufferedSink0 instanceof Buffer)) {
            this.cTC.writeTo(bufferedSink0);
            return;
        }
        if(this.cTE == null) {
            this.cTE = Okio.buffer(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedSink0));
        }
        this.cTC.writeTo(this.cTE);
        this.cTE.flush();
    }
}

