package dji.thirdparty.okhttp3;

import java.io.File;
import java.io.IOException;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.ByteString;

public abstract class RequestBody {
    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract MediaType contentType();

    public static RequestBody create(MediaType mediaType0, File file0) {

        class dji.thirdparty.okhttp3.RequestBody.3 extends RequestBody {
            final MediaType val$contentType;
            final File val$file;

            dji.thirdparty.okhttp3.RequestBody.3(MediaType mediaType0, File file0) {
            }

            @Override  // dji.thirdparty.okhttp3.RequestBody
            public long contentLength() {
                return this.val$file.length();
            }

            @Override  // dji.thirdparty.okhttp3.RequestBody
            public MediaType contentType() {
            }

            @Override  // dji.thirdparty.okhttp3.RequestBody
            public void writeTo(BufferedSink bufferedSink0) throws IOException {
            }
        }

    }

    public static RequestBody create(MediaType mediaType0, String s) {
    }

    public static RequestBody create(MediaType mediaType0, ByteString byteString0) {

        class dji.thirdparty.okhttp3.RequestBody.1 extends RequestBody {
            final ByteString val$content;
            final MediaType val$contentType;

            dji.thirdparty.okhttp3.RequestBody.1(MediaType mediaType0, ByteString byteString0) {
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

    }

    public static RequestBody create(@Nullable MediaType mediaType0, byte[] arr_b) {
        return RequestBody.create(mediaType0, arr_b, 0, arr_b.length);
    }

    public static RequestBody create(MediaType mediaType0, byte[] arr_b, int v, int v1) {

        class dji.thirdparty.okhttp3.RequestBody.2 extends RequestBody {
            final int val$byteCount;
            final byte[] val$content;
            final MediaType val$contentType;
            final int val$offset;

            dji.thirdparty.okhttp3.RequestBody.2(MediaType mediaType0, int v, byte[] arr_b, int v1) {
            }

            @Override  // dji.thirdparty.okhttp3.RequestBody
            public long contentLength() {
            }

            @Override  // dji.thirdparty.okhttp3.RequestBody
            public MediaType contentType() {
            }

            @Override  // dji.thirdparty.okhttp3.RequestBody
            public void writeTo(BufferedSink bufferedSink0) throws IOException {
            }
        }

    }

    public abstract void writeTo(BufferedSink arg1) throws IOException;
}

