package dji.thirdparty.afinal.http;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

class MultipartEntity implements HttpEntity {
    private static final char[] MULTIPART_CHARS;
    private String boundary;
    boolean isSetFirst;
    boolean isSetLast;
    ByteArrayOutputStream out;

    static {
        MultipartEntity.MULTIPART_CHARS = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }

    public MultipartEntity() {
        this.boundary = null;
        this.out = new ByteArrayOutputStream();
        this.isSetLast = false;
        this.isSetFirst = false;
        StringBuffer stringBuffer0 = new StringBuffer();
        SecureRandom secureRandom0 = new SecureRandom();
        for(int v = 0; v < 30; ++v) {
            stringBuffer0.append(MultipartEntity.MULTIPART_CHARS[secureRandom0.nextInt(MultipartEntity.MULTIPART_CHARS.length)]);
        }
        this.boundary = stringBuffer0.toString();
    }

    public void addPart(String s, File file0, boolean z) {
        try {
            this.addPart(s, file0.getName(), new FileInputStream(file0), z);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            fileNotFoundException0.printStackTrace();
        }
    }

    public void addPart(String s, String s1) {
    }

    public void addPart(String s, String s1, InputStream inputStream0, String s2, boolean z) {
    }

    public void addPart(String s, String s1, InputStream inputStream0, boolean z) {
        this.addPart(s, s1, inputStream0, "application/octet-stream", z);
    }

    public void addPart(String s, String s1, boolean z) {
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
    }

    public void writeLastBoundaryIfNeeds() {
    }

    public void writeTo(OutputStream outputStream0) throws IOException {
    }
}

