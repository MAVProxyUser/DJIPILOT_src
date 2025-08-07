package dji.thirdparty.okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import javax.annotation.Nullable;

public final class Response implements Closeable {
    public static class Builder {
        ResponseBody body;
        Response cacheResponse;
        int code;
        Handshake handshake;
        dji.thirdparty.okhttp3.Headers.Builder headers;
        String message;
        Response networkResponse;
        Response priorResponse;
        Protocol protocol;
        long receivedResponseAtMillis;
        Request request;
        long sentRequestAtMillis;

        public Builder() {
        }

        Builder(Response response0) {
            this.code = -1;
            this.request = response0.request;
            this.protocol = response0.protocol;
            this.code = response0.code;
            this.message = response0.message;
            this.handshake = response0.handshake;
            this.headers = response0.headers.newBuilder();
            this.body = response0.body;
            this.networkResponse = response0.networkResponse;
            this.cacheResponse = response0.cacheResponse;
            this.priorResponse = response0.priorResponse;
            this.sentRequestAtMillis = response0.sentRequestAtMillis;
            this.receivedResponseAtMillis = response0.receivedResponseAtMillis;
        }

        public Builder addHeader(String s, String s1) {
            this.headers.add(s, s1);
            return this;
        }

        public Builder body(ResponseBody responseBody0) {
        }

        public Response build() {
            if(this.request != null) {
                if(this.protocol != null) {
                    if(this.code >= 0) {
                        if(this.message != null) {
                            return new Response(this);
                        }
                        throw new IllegalStateException("message == null");
                    }
                    throw new IllegalStateException("code < 0: " + this.code);
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }

        public Builder cacheResponse(Response response0) {
        }

        private void checkPriorResponse(Response response0) {
        }

        private void checkSupportResponse(String s, Response response0) {
        }

        public Builder code(int v) {
        }

        public Builder handshake(Handshake handshake0) {
        }

        public Builder header(String s, String s1) {
        }

        public Builder headers(Headers headers0) {
        }

        public Builder message(String s) {
            this.message = s;
            return this;
        }

        public Builder networkResponse(@Nullable Response response0) {
            if(response0 != null) {
                this.checkSupportResponse("networkResponse", response0);
            }
            this.networkResponse = response0;
            return this;
        }

        public Builder priorResponse(Response response0) {
        }

        public Builder protocol(Protocol protocol0) {
        }

        public Builder receivedResponseAtMillis(long v) {
        }

        public Builder removeHeader(String s) {
        }

        public Builder request(Request request0) {
        }

        public Builder sentRequestAtMillis(long v) {
        }
    }

    final ResponseBody body;
    private volatile CacheControl cacheControl;
    final Response cacheResponse;
    final int code;
    final Handshake handshake;
    final Headers headers;
    final String message;
    final Response networkResponse;
    final Response priorResponse;
    final Protocol protocol;
    final long receivedResponseAtMillis;
    final Request request;
    final long sentRequestAtMillis;

    Response(Builder response$Builder0) {
    }

    public ResponseBody body() {
    }

    public CacheControl cacheControl() {
    }

    public Response cacheResponse() {
    }

    public List challenges() {
    }

    @Override
    public void close() {
    }

    public int code() {
        return this.code;
    }

    public Handshake handshake() {
        return this.handshake;
    }

    @Nullable
    public String header(String s) {
        return this.header(s, null);
    }

    public String header(String s, String s1) {
    }

    public Headers headers() {
        return this.headers;
    }

    public List headers(String s) {
    }

    public boolean isRedirect() {
    }

    public boolean isSuccessful() {
    }

    public String message() {
        return this.message;
    }

    public Response networkResponse() {
    }

    public Builder newBuilder() {
    }

    public ResponseBody peekBody(long v) throws IOException {
    }

    public Response priorResponse() {
    }

    public Protocol protocol() {
    }

    public long receivedResponseAtMillis() {
    }

    public Request request() {
    }

    public long sentRequestAtMillis() {
    }

    @Override
    public String toString() {
    }
}

