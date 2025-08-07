package dji.internal.network;

import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okio.Buffer;

public final class HttpInterceptor implements Interceptor {
    class Header {
        final HttpInterceptor jGx;
        String name;
        String value;

        public Header(HttpInterceptor httpInterceptor0, String s, String s1) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Level extends Enum {
        public static final enum Level BASIC;
        public static final enum Level BODY;
        public static final enum Level HEADERS;
        public static final enum Level NONE;
        private static final Level[] jGy;

        static {
        }

        private Level(String s, int v) {
        }

        public static Level valueOf(String s) {
        }

        public static Level[] values() {
        }
    }

    public interface Logger {
        public static final Logger jGz;

        static {
        }

        void log(String arg1);

        final class dji.internal.network.HttpInterceptor.Logger.1 implements Logger {
            dji.internal.network.HttpInterceptor.Logger.1() {
                super();
            }

            @Override  // dji.internal.network.HttpInterceptor$Logger
            public void log(String s) {
            }
        }

    }

    private static final Charset UTF8;
    private List jGu;
    private final Logger jGv;
    private volatile Level jGw;

    static {
    }

    public HttpInterceptor() {
    }

    public HttpInterceptor(Logger httpInterceptor$Logger0) {
        this.jGw = Level.NONE;
        this.jGv = httpInterceptor$Logger0;
        this.jGu = new ArrayList();
    }

    public HttpInterceptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level httpInterceptor$Level0) {
    }

    public void addHeader(String s, String s1) {
    }

    private boolean bodyEncoded(Headers headers0) {
    }

    public Level deI() {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }

    private static boolean isPlaintext(Buffer buffer0) throws EOFException {
    }
}

