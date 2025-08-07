package net.tsz.afinal.http;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

class MultipartEntity implements HttpEntity {
    private static final char[] MULTIPART_CHARS;
    private String boundary;
    boolean isSetFirst;
    boolean isSetLast;
    ByteArrayOutputStream out;

    static {
    }

    public void addPart(String s, File file0, boolean z) {
    }

    public void addPart(String s, String s1) {
    }

    public void addPart(String s, String s1, InputStream inputStream0, String s2, boolean z) {
    }

    public void addPart(String s, String s1, InputStream inputStream0, boolean z) {
    }

    public void consumeContent() throws IOException, UnsupportedOperationException {
    }

    public InputStream getContent() throws IOException, UnsupportedOperationException {
    }

    public Header getContentEncoding() {
    }

    public long getContentLength() {
    }

    public Header getContentType() {
    }

    public boolean isChunked() {
    }

    public boolean isRepeatable() {
    }

    public boolean isStreaming() {
    }

    public void writeFirstBoundaryIfNeeds() {
        if(!this.isSetFirst) {
            try {
                this.out.write(("--" + this.boundary + "\r\n").getBytes());
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        this.isSetFirst = true;
    }

    public void writeLastBoundaryIfNeeds() {
    }

    public void writeTo(OutputStream outputStream0) throws IOException {
    }
}

