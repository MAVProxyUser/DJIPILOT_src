package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.ResponseBody;
import okio.BufferedSource;

public final class RealResponseBody extends ResponseBody {
    private final long contentLength;
    private final String contentTypeString;
    private final BufferedSource source;

    public RealResponseBody(String s, long v, BufferedSource bufferedSource0) {
    }

    @Override  // dji.thirdparty.okhttp3.ResponseBody
    public long contentLength() {
    }

    @Override  // dji.thirdparty.okhttp3.ResponseBody
    public MediaType contentType() {
    }

    @Override  // dji.thirdparty.okhttp3.ResponseBody
    public BufferedSource source() {
    }
}

