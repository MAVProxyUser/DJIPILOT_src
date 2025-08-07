package retrofit2;

import java.io.IOException;
import okhttp3.FormBody.Builder;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody.Part;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

final class RequestBuilder {
    static class ContentTypeOverridingRequestBody extends RequestBody {
        private final MediaType contentType;
        private final RequestBody delegate;

        ContentTypeOverridingRequestBody(RequestBody requestBody0, MediaType mediaType0) {
        }

        @Override  // okhttp3.RequestBody
        public long contentLength() throws IOException {
        }

        @Override  // okhttp3.RequestBody
        public MediaType contentType() {
        }

        @Override  // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink0) throws IOException {
            this.delegate.writeTo(bufferedSink0);
        }
    }

    private static final char[] HEX_DIGITS;
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET;
    private final HttpUrl baseUrl;
    private RequestBody body;
    private MediaType contentType;
    private Builder formBuilder;
    private final boolean hasBody;
    private final String method;
    private okhttp3.MultipartBody.Builder multipartBuilder;
    private String relativeUrl;
    private final okhttp3.Request.Builder requestBuilder;
    private okhttp3.HttpUrl.Builder urlBuilder;

    static {
        RequestBuilder.HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    RequestBuilder(String s, HttpUrl httpUrl0, String s1, Headers headers0, MediaType mediaType0, boolean z, boolean z1, boolean z2) {
    }

    void addFormField(String s, String s1, boolean z) {
    }

    void addHeader(String s, String s1) {
    }

    void addPart(Headers headers0, RequestBody requestBody0) {
    }

    void addPart(Part multipartBody$Part0) {
        this.multipartBuilder.addPart(multipartBody$Part0);
    }

    void addPathParam(String s, String s1, boolean z) {
    }

    void addQueryParam(String s, String s1, boolean z) {
    }

    Request build() {
    }

    private static String canonicalizeForPath(String s, boolean z) {
    }

    private static void canonicalizeForPath(Buffer buffer0, String s, int v, int v1, boolean z) {
    }

    void setBody(RequestBody requestBody0) {
        this.body = requestBody0;
    }

    void setRelativeUrl(Object object0) {
    }
}

