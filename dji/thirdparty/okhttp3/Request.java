package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class Request {
    public static class Builder {
        RequestBody body;
        dji.thirdparty.okhttp3.Headers.Builder headers;
        String method;
        Map tags;
        HttpUrl url;

        public Builder() {
        }

        Builder(Request request0) {
        }

        public Builder addHeader(String s, String s1) {
        }

        public Request build() {
        }

        public Builder cacheControl(CacheControl cacheControl0) {
        }

        public Builder delete() {
            return this.delete(Util.EMPTY_REQUEST);
        }

        public Builder delete(RequestBody requestBody0) {
        }

        public Builder get() {
        }

        public Builder head() {
        }

        public Builder header(String s, String s1) {
        }

        public Builder headers(Headers headers0) {
            this.headers = headers0.newBuilder();
            return this;
        }

        public Builder method(String s, RequestBody requestBody0) {
        }

        public Builder patch(RequestBody requestBody0) {
        }

        public Builder post(RequestBody requestBody0) {
            return this.method("POST", requestBody0);
        }

        public Builder put(RequestBody requestBody0) {
        }

        public Builder removeHeader(String s) {
        }

        public Builder tag(Class class0, Object object0) {
        }

        public Builder tag(Object object0) {
        }

        public Builder url(HttpUrl httpUrl0) {
        }

        public Builder url(String s) {
        }

        public Builder url(URL uRL0) {
            if(uRL0 != null) {
                return this.url(HttpUrl.get(uRL0.toString()));
            }
            throw new NullPointerException("url == null");
        }
    }

    final RequestBody body;
    private volatile CacheControl cacheControl;
    final Headers headers;
    final String method;
    final Map tags;
    final HttpUrl url;

    Request(Builder request$Builder0) {
    }

    @Nullable
    public RequestBody body() {
        return this.body;
    }

    public CacheControl cacheControl() {
    }

    public String header(String s) {
    }

    public Headers headers() {
    }

    public List headers(String s) {
        return this.headers.values(s);
    }

    public boolean isHttps() {
        return this.url.isHttps();
    }

    public String method() {
    }

    public Builder newBuilder() {
    }

    public Object tag() {
    }

    @Nullable
    public Object tag(Class class0) {
        return class0.cast(this.tags.get(class0));
    }

    @Override
    public String toString() {
    }

    public HttpUrl url() {
    }
}

