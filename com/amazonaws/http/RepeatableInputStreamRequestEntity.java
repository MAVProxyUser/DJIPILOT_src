package com.amazonaws.http;

import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.entity.InputStreamEntity;

class RepeatableInputStreamRequestEntity extends BasicHttpEntity {
    private InputStream content;
    private boolean firstAttempt;
    private InputStreamEntity inputStreamRequestEntity;
    private static final Log log;
    private IOException originalException;

    static {
    }

    RepeatableInputStreamRequestEntity(Request request0) {
    }

    public boolean isChunked() {
        return false;
    }

    public boolean isRepeatable() {
    }

    public void writeTo(OutputStream outputStream0) throws IOException {
    }
}

