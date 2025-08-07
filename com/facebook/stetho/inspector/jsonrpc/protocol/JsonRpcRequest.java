package com.facebook.stetho.inspector.jsonrpc.protocol;

import org.json.JSONObject;

public class JsonRpcRequest {
    public Long id;
    public String method;
    public JSONObject params;

    public JsonRpcRequest() {
    }

    public JsonRpcRequest(Long long0, String s, JSONObject jSONObject0) {
    }
}

