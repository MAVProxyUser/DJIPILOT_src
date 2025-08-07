package com.facebook.stetho.inspector.jsonrpc.protocol;

import javax.annotation.Nullable;
import org.json.JSONObject;

public class JsonRpcEvent {
    public String method;
    public JSONObject params;

    public JsonRpcEvent() {
    }

    public JsonRpcEvent(String s, @Nullable JSONObject jSONObject0) {
        this.method = s;
        this.params = jSONObject0;
    }
}

