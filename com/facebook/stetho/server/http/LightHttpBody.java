package com.facebook.stetho.server.http;

import java.io.IOException;
import java.io.OutputStream;

public abstract class LightHttpBody {
    public abstract int contentLength();

    public abstract String contentType();

    public static LightHttpBody create(String s, String s1) {
    }

    public static LightHttpBody create(byte[] arr_b, String s) {
        return new LightHttpBody(s, arr_b) {
            final byte[] val$body;
            final String val$contentType;

            @Override  // com.facebook.stetho.server.http.LightHttpBody
            public int contentLength() {
            }

            @Override  // com.facebook.stetho.server.http.LightHttpBody
            public String contentType() {
                return this.val$contentType;
            }

            @Override  // com.facebook.stetho.server.http.LightHttpBody
            public void writeTo(OutputStream outputStream0) throws IOException {
            }
        };
    }

    public abstract void writeTo(OutputStream arg1) throws IOException;
}

