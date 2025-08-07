package okhttp3;

import java.io.File;
import java.io.IOException;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.ByteString;

public abstract class RequestBody {
    public long contentLength() throws IOException {
        return -1L;
    }

    public abstract MediaType contentType();

    public static RequestBody create(MediaType mediaType0, File file0) {

        class okhttp3.RequestBody.3 extends RequestBody {
            final MediaType val$contentType;
            final File val$file;

            okhttp3.RequestBody.3(MediaType mediaType0, File file0) {
            }

            @Override  // okhttp3.RequestBody
            public long contentLength() {
            }

            @Override  // okhttp3.RequestBody
            public MediaType contentType() {
            }

            @Override  // okhttp3.RequestBody
            public void writeTo(BufferedSink bufferedSink0) throws IOException {
            }
        }

    }

    public static RequestBody create(MediaType mediaType0, String s) {
    }

    public static RequestBody create(@Nullable MediaType mediaType0, ByteString byteString0) {
        return new RequestBody(mediaType0, byteString0) {
            final ByteString val$content;
            final MediaType val$contentType;

            @Override  // okhttp3.RequestBody
            public long contentLength() throws IOException {
            }

            @Override  // okhttp3.RequestBody
            @Nullable
            public MediaType contentType() {
                return this.val$contentType;
            }

            @Override  // okhttp3.RequestBody
            public void writeTo(BufferedSink bufferedSink0) throws IOException {
            }
        };
    }

    public static RequestBody create(MediaType mediaType0, byte[] arr_b) {
    }

    public static RequestBody create(MediaType mediaType0, byte[] arr_b, int v, int v1) {

        class okhttp3.RequestBody.2 extends RequestBody {
            final int val$byteCount;
            final byte[] val$content;
            final MediaType val$contentType;
            final int val$offset;

            okhttp3.RequestBody.2(MediaType mediaType0, int v, byte[] arr_b, int v1) {
            }

            @Override  // okhttp3.RequestBody
            public long contentLength() {
            }

            @Override  // okhttp3.RequestBody
            public MediaType contentType() {
            }

            @Override  // okhttp3.RequestBody
            public void writeTo(BufferedSink bufferedSink0) throws IOException {
                bufferedSink0.write(this.val$content, this.val$offset, this.val$byteCount);
            }
        }

    }

    public abstract void writeTo(BufferedSink arg1) throws IOException;
}

