package com.amazonaws.http;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.methods.AbortableHttpRequest;

public class HttpMethodReleaseInputStream extends SdkInputStream {
    private boolean alreadyReleased;
    private HttpEntityEnclosingRequest httpRequest;
    private InputStream in;
    private static final Log log;
    private boolean underlyingStreamConsumed;

    static {
        HttpMethodReleaseInputStream.log = LogFactory.getLog(HttpMethodReleaseInputStream.class);
    }

    public HttpMethodReleaseInputStream(HttpEntityEnclosingRequest httpEntityEnclosingRequest0) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    protected void finalize() throws Throwable {
    }

    public HttpEntityEnclosingRequest getHttpRequest() {
    }

    @Override  // com.amazonaws.internal.SdkInputStream
    public InputStream getWrappedInputStream() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        int v2;
        try {
            v2 = this.in.read(arr_b, v, v1);
            if(v2 == -1) {
                this.underlyingStreamConsumed = true;
                if(!this.alreadyReleased) {
                    this.releaseConnection();
                    if(HttpMethodReleaseInputStream.log.isDebugEnabled()) {
                        HttpMethodReleaseInputStream.log.debug("Released HttpMethod as its response data stream is fully consumed");
                        return -1;
                    }
                }
            }
        }
        catch(IOException iOException0) {
            this.releaseConnection();
            if(HttpMethodReleaseInputStream.log.isDebugEnabled()) {
                HttpMethodReleaseInputStream.log.debug("Released HttpMethod as its response data stream threw an exception", iOException0);
            }
            throw iOException0;
        }
        return v2;
    }

    protected void releaseConnection() throws IOException {
        if(!this.alreadyReleased) {
            if(!this.underlyingStreamConsumed) {
                HttpEntityEnclosingRequest httpEntityEnclosingRequest0 = this.httpRequest;
                if((httpEntityEnclosingRequest0 instanceof AbortableHttpRequest)) {
                    ((AbortableHttpRequest)httpEntityEnclosingRequest0).abort();
                }
            }
            this.in.close();
            this.alreadyReleased = true;
        }
    }
}

