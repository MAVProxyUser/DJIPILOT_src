package dji.thirdparty.okhttp3.logging;

import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.nio.charset.Charset;
import okio.Buffer;

public final class HttpLoggingInterceptor implements Interceptor {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Level extends Enum {
        private static final Level[] $VALUES;
        public static final enum Level BASIC;
        public static final enum Level BODY;
        public static final enum Level HEADERS;
        public static final enum Level NONE;

        static {
            Level.NONE = new Level("NONE", 0);
            Level.BASIC = new Level("BASIC", 1);
            Level.HEADERS = new Level("HEADERS", 2);
            Level.BODY = new Level("BODY", 3);
            Level.$VALUES = new Level[]{Level.NONE, Level.BASIC, Level.HEADERS, Level.BODY};
        }

        private Level(String s, int v) {
        }

        public static Level valueOf(String s) {
            return (Level)Enum.valueOf(Level.class, s);
        }

        public static Level[] values() {
        }
    }

    public interface Logger {
        public static final Logger DEFAULT;

        static {
        }

        void log(String arg1);

        final class dji.thirdparty.okhttp3.logging.HttpLoggingInterceptor.Logger.1 implements Logger {
            @Override  // dji.thirdparty.okhttp3.logging.HttpLoggingInterceptor$Logger
            public void log(String s) {
            }
        }

    }

    private static final Charset UTF8;
    private volatile Level level;
    private final Logger logger;

    static {
    }

    public HttpLoggingInterceptor() {
    }

    public HttpLoggingInterceptor(Logger httpLoggingInterceptor$Logger0) {
    }

    private boolean bodyEncoded(Headers headers0) {
    }

    public Level getLevel() {
        return this.level;
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }

    static boolean isPlaintext(Buffer buffer0) {
    }

    public HttpLoggingInterceptor setLevel(Level httpLoggingInterceptor$Level0) {
    }
}

