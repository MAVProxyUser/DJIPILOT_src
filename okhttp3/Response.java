package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.internal.http.HttpHeaders;

public final class Response implements Closeable {
    public static class Builder {
        ResponseBody body;
        Response cacheResponse;
        int code;
        Handshake handshake;
        okhttp3.Headers.Builder headers;
        String message;
        Response networkResponse;
        Response priorResponse;
        Protocol protocol;
        long receivedResponseAtMillis;
        Request request;
        long sentRequestAtMillis;

        public Builder() {
            this.code = -1;
            this.headers = new okhttp3.Headers.Builder();
        }

        Builder(Response response0) {
        }

        public Builder addHeader(String s, String s1) {
        }

        public Builder body(@Nullable ResponseBody responseBody0) {
            this.body = responseBody0;
            return this;
        }

        public Response build() {
        }

        public Builder cacheResponse(@Nullable Response response0) {
            if(response0 != null) {
                this.checkSupportResponse("cacheResponse", response0);
            }
            this.cacheResponse = response0;
            return this;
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
        }

        public Builder networkResponse(Response response0) {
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

    @Nullable
    public ResponseBody body() {
        return this.body;
    }

    public CacheControl cacheControl() {
    }

    public Response cacheResponse() {
    }

    public List challenges() {
        int v = this.code;
        if(v == 401) {
            return HttpHeaders.parseChallenges(this.headers(), "WWW-Authenticate");
        }
        return v == 407 ? HttpHeaders.parseChallenges(this.headers(), "Proxy-Authenticate") : Collections.emptyList();
    }

    @Override
    public void close() {
    }

    public int code() {
    }

    public Handshake handshake() {
    }

    public String header(String s) {
    }

    public String header(String s, String s1) {
    }

    public List headers(String s) {
        return this.headers.values(s);
    }

    public Headers headers() {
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
        return this.protocol;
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

