package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

public final class RealResponseBody extends ResponseBody {
    private final long contentLength;
    private final String contentTypeString;
    private final BufferedSource source;

    public RealResponseBody(String s, long v, BufferedSource bufferedSource0) {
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

