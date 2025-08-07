package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

public class HeapProfiler implements ChromeDevtoolsDomain {
    static class ProfileHeader {
        public String title;
        public int uid;

    }

    static class ProfileHeaderResponse implements JsonRpcResult {
        public List headers;

        private ProfileHeaderResponse() {
        }

        ProfileHeaderResponse(com.facebook.stetho.inspector.protocol.module.HeapProfiler.1 heapProfiler$10) {
        }
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getProfileHeaders(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        JsonRpcResult jsonRpcResult0 = new ProfileHeaderResponse(null);
        jsonRpcResult0.headers = Collections.emptyList();
        return jsonRpcResult0;
    }

    class com.facebook.stetho.inspector.protocol.module.HeapProfiler.1 {
    }

}

