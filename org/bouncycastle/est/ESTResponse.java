package org.bouncycastle.est;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class ESTResponse {
    class PrintingInputStream extends InputStream {
        private final InputStream src;

        private PrintingInputStream(ESTResponse eSTResponse0, InputStream inputStream0) {
        }

        PrintingInputStream(ESTResponse eSTResponse0, InputStream inputStream0, org.bouncycastle.est.ESTResponse.1 eSTResponse$10) {
        }

        @Override
        public int available() throws IOException {
            return this.src.available();
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public int read() throws IOException {
        }
    }

    private String HttpVersion;
    private static final Long ZERO;
    private Long absoluteReadLimit;
    private Long contentLength;
    private final Headers headers;
    private InputStream inputStream;
    private final byte[] lineBuffer;
    private final ESTRequest originalRequest;
    private long read;
    private final Source source;
    private int statusCode;
    private String statusMessage;

    static {
    }

    public ESTResponse(ESTRequest eSTRequest0, Source source0) throws IOException {
    }

    static long access$100(ESTResponse eSTResponse0) {
    }

    static long access$108(ESTResponse eSTResponse0) {
    }

    static Long access$200(ESTResponse eSTResponse0) {
    }

    public void close() throws IOException {
    }

    public Long getContentLength() {
    }

    public String getHeader(String s) {
    }

    public Headers getHeaders() {
    }

    public String getHttpVersion() {
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public ESTRequest getOriginalRequest() {
    }

    public Source getSource() {
    }

    public int getStatusCode() {
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    private void process() throws IOException {

        class org.bouncycastle.est.ESTResponse.1 extends InputStream {
            org.bouncycastle.est.ESTResponse.1() {
                ESTResponse.this = eSTResponse0;
                super();
            }

            @Override
            public int read() throws IOException {
            }
        }

    }

    protected String readStringIncluding(char c) throws IOException {
        int v = 0;
        while(true) {
        label_1:
            int v1 = this.inputStream.read();
            this.lineBuffer[v] = (byte)v1;
            if(v + 1 >= this.lineBuffer.length) {
                throw new IOException("Server sent line > " + this.lineBuffer.length);
            }
            if(v1 != c && v1 > -1) {
                ++v;
                goto label_1;
            }
            if(v1 != -1) {
                return new String(this.lineBuffer, 0, v + 1).trim();
            }
            throw new EOFException();
        }
        throw new IOException("Server sent line > " + this.lineBuffer.length);
    }

    protected InputStream wrapWithCounter(InputStream inputStream0, Long long0) {

        class org.bouncycastle.est.ESTResponse.2 extends InputStream {
            final Long val$absoluteReadLimit;
            final InputStream val$in;

            org.bouncycastle.est.ESTResponse.2(ESTResponse eSTResponse0, InputStream inputStream0, Long long0) {
            }

            @Override
            public void close() throws IOException {
                if(ESTResponse.access$200(ESTResponse.this) != null && ((long)ESTResponse.access$200(ESTResponse.this)) - 1L > ESTResponse.access$100(ESTResponse.this)) {
                    throw new IOException("Stream closed before limit fully read, Read: " + ESTResponse.access$100(ESTResponse.this) + " ContentLength: " + ESTResponse.access$200(ESTResponse.this));
                }
                if(this.val$in.available() <= 0) {
                    this.val$in.close();
                    return;
                }
                throw new IOException("Stream closed with extra content in pipe that exceeds content length.");
            }

            @Override
            public int read() throws IOException {
            }
        }

    }
}

