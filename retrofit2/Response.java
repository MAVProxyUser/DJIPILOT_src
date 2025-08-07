package retrofit2;

import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Response.Builder;
import okhttp3.ResponseBody;

public final class Response {
    private final Object body;
    private final ResponseBody errorBody;
    private final okhttp3.Response rawResponse;

    private Response(okhttp3.Response response0, Object object0, ResponseBody responseBody0) {
    }

    public Object body() {
    }

    public int code() {
        return this.rawResponse.code();
    }

    public static Response error(int v, ResponseBody responseBody0) {
    }

    public static Response error(ResponseBody responseBody0, okhttp3.Response response0) {
    }

    public ResponseBody errorBody() {
    }

    public Headers headers() {
    }

    public boolean isSuccessful() {
    }

    public String message() {
    }

    public okhttp3.Response raw() {
    }

    public static Response success(Object object0) {
    }

    public static Response success(@Nullable Object object0, Headers headers0) {
        Utils.checkNotNull(headers0, "headers == null");
        return Response.success(object0, new Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(headers0).request(new okhttp3.Request.Builder().url("http://localhost/").build()).build());
    }

    public static Response success(Object object0, okhttp3.Response response0) {
    }

    @Override
    public String toString() {
    }
}

