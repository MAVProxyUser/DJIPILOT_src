package okhttp3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.ByteString;

public final class MultipartBody extends RequestBody {
    public static final class Builder {
        private final ByteString boundary;
        private final List parts;
        private MediaType type;

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        public Builder(String s) {
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
            this.boundary = ByteString.encodeUtf8(s);
        }

        public Builder addFormDataPart(String s, String s1) {
        }

        public Builder addFormDataPart(String s, String s1, RequestBody requestBody0) {
        }

        public Builder addPart(Headers headers0, RequestBody requestBody0) {
        }

        public Builder addPart(Part multipartBody$Part0) {
        }

        public Builder addPart(RequestBody requestBody0) {
            return this.addPart(Part.create(requestBody0));
        }

        public MultipartBody build() {
        }

        public Builder setType(MediaType mediaType0) {
        }
    }

    public static final class Part {
        final RequestBody body;
        final Headers headers;

        private Part(Headers headers0, RequestBody requestBody0) {
        }

        public RequestBody body() {
        }

        public static Part create(Headers headers0, RequestBody requestBody0) {
        }

        public static Part create(RequestBody requestBody0) {
        }

        public static Part createFormData(String s, String s1) {
        }

        public static Part createFormData(String s, @Nullable String s1, RequestBody requestBody0) {
            if(s != null) {
                StringBuilder stringBuilder0 = new StringBuilder("form-data; name=");
                MultipartBody.appendQuotedString(stringBuilder0, s);
                if(s1 != null) {
                    stringBuilder0.append("; filename=");
                    MultipartBody.appendQuotedString(stringBuilder0, s1);
                }
                return Part.create(new okhttp3.Headers.Builder().addUnsafeNonAscii("Content-Disposition", stringBuilder0.toString()).build(), requestBody0);
            }
            throw new NullPointerException("name == null");
        }

        public Headers headers() {
        }
    }

    public static final MediaType ALTERNATIVE;
    private static final byte[] COLONSPACE;
    private static final byte[] CRLF;
    private static final byte[] DASHDASH;
    public static final MediaType DIGEST;
    public static final MediaType FORM;
    public static final MediaType MIXED;
    public static final MediaType PARALLEL;
    private final ByteString boundary;
    private long contentLength;
    private final MediaType contentType;
    private final MediaType originalType;
    private final List parts;

    static {
    }

    MultipartBody(ByteString byteString0, MediaType mediaType0, List list0) {
    }

    static StringBuilder appendQuotedString(StringBuilder stringBuilder0, String s) {
    }

    public String boundary() {
        return this.boundary.utf8();
    }

    @Override  // okhttp3.RequestBody
    public long contentLength() throws IOException {
    }

    @Override  // okhttp3.RequestBody
    public MediaType contentType() {
    }

    public Part part(int v) {
    }

    public List parts() {
    }

    public int size() {
    }

    public MediaType type() {
    }

    private long writeOrCountBytes(BufferedSink bufferedSink0, boolean z) throws IOException {
    }

    @Override  // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink0) throws IOException {
    }
}

