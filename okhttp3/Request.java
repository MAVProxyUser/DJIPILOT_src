package okhttp3;

import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class Request {
    public static class Builder {
        RequestBody body;
        okhttp3.Headers.Builder headers;
        String method;
        Map tags;
        HttpUrl url;

        public Builder() {
        }

        Builder(Request request0) {
        }

        public Builder addHeader(String s, String s1) {
            this.headers.add(s, s1);
            return this;
        }

        public Request build() {
        }

        public Builder cacheControl(CacheControl cacheControl0) {
        }

        public Builder delete() {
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
        }

        public Builder put(RequestBody requestBody0) {
        }

        public Builder removeHeader(String s) {
        }

        public Builder tag(Class class0, Object object0) {
        }

        public Builder tag(Object object0) {
        }

        public Builder url(String s) {
        }

        public Builder url(URL uRL0) {
        }

        public Builder url(HttpUrl httpUrl0) {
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

    public RequestBody body() {
    }

    public CacheControl cacheControl() {
    }

    @Nullable
    public String header(String s) {
        return this.headers.get(s);
    }

    public List headers(String s) {
    }

    public Headers headers() {
        return this.headers;
    }

    public boolean isHttps() {
    }

    public String method() {
        return this.method;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public Object tag() {
    }

    public Object tag(Class class0) {
    }

    @Override
    public String toString() {
    }

    public HttpUrl url() {
    }
}

