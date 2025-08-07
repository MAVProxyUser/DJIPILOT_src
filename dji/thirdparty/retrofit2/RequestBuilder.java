package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.FormBody.Builder;
import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.MultipartBody.Part;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.RequestBody;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSink;

final class RequestBuilder {
    static class ContentTypeOverridingRequestBody extends RequestBody {
        private final MediaType contentType;
        private final RequestBody delegate;

        ContentTypeOverridingRequestBody(RequestBody requestBody0, MediaType mediaType0) {
        }

        @Override  // dji.thirdparty.okhttp3.RequestBody
        public long contentLength() throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.RequestBody
        public MediaType contentType() {
        }

        @Override  // dji.thirdparty.okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink0) throws IOException {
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
    private dji.thirdparty.okhttp3.MultipartBody.Builder multipartBuilder;
    private String relativeUrl;
    private final dji.thirdparty.okhttp3.Request.Builder requestBuilder;
    private dji.thirdparty.okhttp3.HttpUrl.Builder urlBuilder;

    static {
    }

    RequestBuilder(String s, HttpUrl httpUrl0, String s1, Headers headers0, MediaType mediaType0, boolean z, boolean z1, boolean z2) {
    }

    void addFormField(String s, String s1, boolean z) {
    }

    void addHeader(String s, String s1) {
        if("Content-Type".equalsIgnoreCase(s)) {
            MediaType mediaType0 = MediaType.parse(s1);
            if(mediaType0 != null) {
                this.contentType = mediaType0;
                return;
            }
            throw new IllegalArgumentException("Malformed content type: " + s1);
        }
        this.requestBuilder.addHeader(s, s1);
    }

    void addPart(Headers headers0, RequestBody requestBody0) {
    }

    void addPart(Part multipartBody$Part0) {
    }

    void addPathParam(String s, String s1, boolean z) {
    }

    void addQueryParam(String s, String s1, boolean z) {
        String s2 = this.relativeUrl;
        if(s2 != null) {
            this.urlBuilder = this.baseUrl.newBuilder(s2);
            if(this.urlBuilder != null) {
                this.relativeUrl = null;
                goto label_7;
            }
            throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
        }
    label_7:
        if(z) {
            this.urlBuilder.addEncodedQueryParameter(s, s1);
            return;
        }
        this.urlBuilder.addQueryParameter(s, s1);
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
        if(object0 != null) {
            this.relativeUrl = object0.toString();
            return;
        }
        throw new NullPointerException("@Url parameter is null.");
    }
}

