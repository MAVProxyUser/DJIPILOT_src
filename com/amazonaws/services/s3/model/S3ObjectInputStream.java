package com.amazonaws.services.s3.model;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.HttpRequestBase;

public class S3ObjectInputStream extends SdkFilterInputStream {
    private boolean eof;
    private final HttpRequestBase httpRequest;

    public S3ObjectInputStream(InputStream inputStream0) {
        this(inputStream0, null);
    }

    public S3ObjectInputStream(InputStream inputStream0, HttpRequestBase httpRequestBase0) {
    }

    public S3ObjectInputStream(InputStream inputStream0, HttpRequestBase httpRequestBase0, boolean z) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void abort() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int available() throws IOException {
    }

    private void doAbort() {
    }

    public HttpRequestBase getHttpRequest() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = super.read(arr_b, v, v1);
        if(v2 == -1) {
            this.eof = true;
        }
        return v2;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }

    private static boolean wrapWithByteCounting(InputStream inputStream0) {
    }
}

