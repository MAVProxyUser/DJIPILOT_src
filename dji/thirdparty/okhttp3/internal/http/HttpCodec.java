package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response.Builder;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.ResponseBody;
import java.io.IOException;
import okio.Sink;

public interface HttpCodec {
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS;

    void cancel();

    Sink createRequestBody(Request arg1, long arg2);

    void finishRequest() throws IOException;

    void flushRequest() throws IOException;

    ResponseBody openResponseBody(Response arg1) throws IOException;

    Builder readResponseHeaders(boolean arg1) throws IOException;

    void writeRequestHeaders(Request arg1) throws IOException;
}

