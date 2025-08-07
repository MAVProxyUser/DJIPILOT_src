package com.facebook.stetho.okhttp3;

import com.facebook.stetho.inspector.network.NetworkEventReporter.InspectorRequest;
import com.facebook.stetho.inspector.network.NetworkEventReporter.InspectorResponse;
import com.facebook.stetho.inspector.network.NetworkEventReporter;
import com.facebook.stetho.inspector.network.RequestBodyHelper;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;
import okhttp3.Connection;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

public class StethoInterceptor implements Interceptor {
    static class ForwardingResponseBody extends ResponseBody {
        private final ResponseBody mBody;
        private final BufferedSource mInterceptedSource;

        public ForwardingResponseBody(ResponseBody responseBody0, InputStream inputStream0) {
            this.mBody = responseBody0;
            this.mInterceptedSource = Okio.buffer(Okio.source(inputStream0));
        }

        @Override  // okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.mBody.contentType();
        }

        @Override  // okhttp3.ResponseBody
        public BufferedSource source() {
        }
    }

    static class OkHttpInspectorRequest implements InspectorRequest {
        private final Request mRequest;
        private RequestBodyHelper mRequestBodyHelper;
        private final String mRequestId;

        public OkHttpInspectorRequest(String s, Request request0, RequestBodyHelper requestBodyHelper0) {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorRequest
        public byte[] body() throws IOException {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        @Nullable
        public String firstHeaderValue(String s) {
            return this.mRequest.header(s);
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorRequestCommon
        public String friendlyName() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorRequest
        public Integer friendlyNameExtra() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public int headerCount() {
            return this.mRequest.headers().size();
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public String headerName(int v) {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public String headerValue(int v) {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorRequestCommon
        public String id() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorRequest
        public String method() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorRequest
        public String url() {
            return this.mRequest.url().toString();
        }
    }

    static class OkHttpInspectorResponse implements InspectorResponse {
        private final Connection mConnection;
        private final Request mRequest;
        private final String mRequestId;
        private final Response mResponse;

        public OkHttpInspectorResponse(String s, Request request0, Response response0, Connection connection0) {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponse
        public int connectionId() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponse
        public boolean connectionReused() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public String firstHeaderValue(String s) {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponse
        public boolean fromDiskCache() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public int headerCount() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public String headerName(int v) {
            return this.mResponse.headers().name(v);
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorHeaders
        public String headerValue(int v) {
            return this.mResponse.headers().value(v);
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponseCommon
        public String reasonPhrase() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponseCommon
        public String requestId() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponseCommon
        public int statusCode() {
        }

        @Override  // com.facebook.stetho.inspector.network.NetworkEventReporter$InspectorResponse
        public String url() {
        }
    }

    private final NetworkEventReporter mEventReporter;

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

