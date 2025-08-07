package com.facebook.stetho.inspector;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.json.ObjectMapper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class MethodDispatcher {
    static class MethodDispatchHelper {
        private final ChromeDevtoolsDomain mInstance;
        private final Method mMethod;
        private final ObjectMapper mObjectMapper;

        public MethodDispatchHelper(ObjectMapper objectMapper0, ChromeDevtoolsDomain chromeDevtoolsDomain0, Method method0) {
        }

        public JSONObject invoke(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws InvocationTargetException, IllegalAccessException, JSONException, JsonRpcException {
        }
    }

    private final Iterable mDomainHandlers;
    private Map mMethods;
    private final ObjectMapper mObjectMapper;

    public MethodDispatcher(ObjectMapper objectMapper0, Iterable iterable0) {
    }

    private static Map buildDispatchTable(ObjectMapper objectMapper0, Iterable iterable0) {
    }

    public JSONObject dispatch(JsonRpcPeer jsonRpcPeer0, String s, JSONObject jSONObject0) throws JsonRpcException {
    }

    private MethodDispatchHelper findMethodDispatcher(String s) {
    }

    private static boolean isDevtoolsMethod(Method method0) throws IllegalArgumentException {
    }
}

