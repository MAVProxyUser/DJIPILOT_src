package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

public abstract class ResponseBody implements Closeable {
    static final class BomAwareReader extends Reader {
        private final Charset charset;
        private boolean closed;
        private Reader delegate;
        private final BufferedSource source;

        BomAwareReader(BufferedSource bufferedSource0, Charset charset0) {
            this.source = bufferedSource0;
            this.charset = charset0;
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public int read(char[] arr_c, int v, int v1) throws IOException {
        }
    }

    private Reader reader;

    public final InputStream byteStream() {
    }

    public final byte[] bytes() throws IOException {
    }

    public final Reader charStream() {
    }

    private Charset charset() {
    }

    @Override
    public void close() {
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public static ResponseBody create(MediaType mediaType0, long v, BufferedSource bufferedSource0) {

        class dji.thirdparty.okhttp3.ResponseBody.1 extends ResponseBody {
            final BufferedSource val$content;
            final long val$contentLength;
            final MediaType val$contentType;

            dji.thirdparty.okhttp3.ResponseBody.1(MediaType mediaType0, long v, BufferedSource bufferedSource0) {
                this.val$contentType = mediaType0;
                this.val$contentLength = v;
                this.val$content = bufferedSource0;
                super();
            }

            @Override  // dji.thirdparty.okhttp3.ResponseBody
            public long contentLength() {
            }

            @Override  // dji.thirdparty.okhttp3.ResponseBody
            public MediaType contentType() {
            }

            @Override  // dji.thirdparty.okhttp3.ResponseBody
            public BufferedSource source() {
            }
        }

    }

    public static ResponseBody create(MediaType mediaType0, String s) {
    }

    public static ResponseBody create(MediaType mediaType0, ByteString byteString0) {
    }

    public static ResponseBody create(@Nullable MediaType mediaType0, byte[] arr_b) {
        Buffer buffer0 = new Buffer().write(arr_b);
        return ResponseBody.create(mediaType0, ((long)arr_b.length), buffer0);
    }

    public abstract BufferedSource source();

    public final String string() throws IOException {
        String s;
        BufferedSource bufferedSource0 = this.source();
        try {
            s = bufferedSource0.readString(Util.bomAwareCharset(bufferedSource0, this.charset()));
        }
        catch(Throwable throwable0) {
            Util.closeQuietly(bufferedSource0);
            throw throwable0;
        }
        Util.closeQuietly(bufferedSource0);
        return s;
    }
}

