package com.facebook.stetho.server.http;

public class LightHttpResponse extends LightHttpMessage {
    public LightHttpBody body;
    public int code;
    public String reasonPhrase;

    public void prepare() {
    }

    @Override  // com.facebook.stetho.server.http.LightHttpMessage
    public void reset() {
    }
}

