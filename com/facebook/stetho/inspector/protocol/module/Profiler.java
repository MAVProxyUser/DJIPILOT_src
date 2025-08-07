package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import java.util.List;
import org.json.JSONObject;

public class Profiler implements ChromeDevtoolsDomain {
    static class ProfileHeader {
        String title;
        String typeId;
        int uid;

    }

    static class ProfileHeaderResponse implements JsonRpcResult {
        public List headers;

        private ProfileHeaderResponse() {
        }

        ProfileHeaderResponse(com.facebook.stetho.inspector.protocol.module.Profiler.1 profiler$10) {
        }
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    @ChromeDevtoolsMethod
    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public JsonRpcResult getProfileHeaders(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void setSamplingInterval(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    class com.facebook.stetho.inspector.protocol.module.Profiler.1 {
    }

}

