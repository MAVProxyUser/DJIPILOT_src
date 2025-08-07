package com.facebook.stetho.server.http;

import com.facebook.stetho.server.SocketLike;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class LightHttpServer {
    static class HttpMessageReader {
        static class NewLineDetector {
            private static final int STATE_ON_CR;
            private static final int STATE_ON_CRLF;
            private static final int STATE_ON_OTHER;
            private int state;

            private NewLineDetector() {
                this.state = 1;
            }

            NewLineDetector(com.facebook.stetho.server.http.LightHttpServer.1 lightHttpServer$10) {
            }

            public void accept(char c) {
            }

            public int state() {
            }
        }

        private final StringBuilder mBuffer;
        private final BufferedInputStream mIn;
        private final NewLineDetector mNewLineDetector;

        public HttpMessageReader(BufferedInputStream bufferedInputStream0) {
        }

        public String readLine() throws IOException {
        }
    }

    public static class HttpMessageWriter {
        private static final byte[] CRLF;
        private final BufferedOutputStream mOut;

        static {
        }

        public HttpMessageWriter(BufferedOutputStream bufferedOutputStream0) {
            this.mOut = bufferedOutputStream0;
        }

        public void flush() throws IOException {
        }

        public void writeLine() throws IOException {
        }

        public void writeLine(String s) throws IOException {
        }
    }

    private static final String TAG;
    private final HandlerRegistry mHandlerRegistry;

    public LightHttpServer(HandlerRegistry handlerRegistry0) {
        this.mHandlerRegistry = handlerRegistry0;
    }

    private boolean dispatchToHandler(SocketLike socketLike0, LightHttpRequest lightHttpRequest0, LightHttpResponse lightHttpResponse0) throws IOException {
    }

    private static void readHeaders(LightHttpMessage lightHttpMessage0, HttpMessageReader lightHttpServer$HttpMessageReader0) throws IOException {
    }

    private static LightHttpRequest readRequestMessage(LightHttpRequest lightHttpRequest0, HttpMessageReader lightHttpServer$HttpMessageReader0) throws IOException {
    }

    public void serve(SocketLike socketLike0) throws IOException {
    }

    private static void writeFullResponse(LightHttpResponse lightHttpResponse0, HttpMessageWriter lightHttpServer$HttpMessageWriter0, OutputStream outputStream0) throws IOException {
        lightHttpResponse0.prepare();
        LightHttpServer.writeResponseMessage(lightHttpResponse0, lightHttpServer$HttpMessageWriter0);
        if(lightHttpResponse0.body != null) {
            lightHttpResponse0.body.writeTo(outputStream0);
        }
    }

    public static void writeResponseMessage(LightHttpResponse lightHttpResponse0, HttpMessageWriter lightHttpServer$HttpMessageWriter0) throws IOException {
    }

    class com.facebook.stetho.server.http.LightHttpServer.1 {
    }

}

