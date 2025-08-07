package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.ResponseBody;

public final class Response {
    private final Object body;
    private final ResponseBody errorBody;
    private final dji.thirdparty.okhttp3.Response rawResponse;

    private Response(dji.thirdparty.okhttp3.Response response0, Object object0, ResponseBody responseBody0) {
    }

    public Object body() {
    }

    public int code() {
    }

    public static Response error(int v, ResponseBody responseBody0) {
    }

    public static Response error(ResponseBody responseBody0, dji.thirdparty.okhttp3.Response response0) {
        if(responseBody0 != null) {
            if(response0 != null) {
                if(!response0.isSuccessful()) {
                    return new Response(response0, null, responseBody0);
                }
                throw new IllegalArgumentException("rawResponse should not be successful response");
            }
            throw new NullPointerException("rawResponse == null");
        }
        throw new NullPointerException("body == null");
    }

    public ResponseBody errorBody() {
    }

    public Headers headers() {
    }

    public boolean isSuccessful() {
    }

    public String message() {
    }

    public dji.thirdparty.okhttp3.Response raw() {
    }

    public static Response success(Object object0) {
    }

    public static Response success(Object object0, Headers headers0) {
    }

    public static Response success(Object object0, dji.thirdparty.okhttp3.Response response0) {
    }

    @Override
    public String toString() {
    }
}

