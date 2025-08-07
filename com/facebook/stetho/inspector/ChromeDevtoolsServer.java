package com.facebook.stetho.inspector;

import com.facebook.stetho.common.LogRedirector;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.PendingRequest;
import com.facebook.stetho.inspector.jsonrpc.protocol.JsonRpcResponse;
import com.facebook.stetho.json.ObjectMapper;
import com.facebook.stetho.websocket.SimpleEndpoint;
import com.facebook.stetho.websocket.SimpleSession;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ChromeDevtoolsServer implements SimpleEndpoint {
    public static final String PATH;
    private static final String TAG;
    private final MethodDispatcher mMethodDispatcher;
    private final ObjectMapper mObjectMapper;
    private final Map mPeers;

    public ChromeDevtoolsServer(Iterable iterable0) {
        this.mPeers = Collections.synchronizedMap(new HashMap());
        this.mObjectMapper = new ObjectMapper();
        this.mMethodDispatcher = new MethodDispatcher(this.mObjectMapper, iterable0);
    }

    private void closeSafely(SimpleSession simpleSession0, int v, String s) {
    }

    private void handleRemoteMessage(JsonRpcPeer jsonRpcPeer0, String s) throws IOException, MessageHandlingException, JSONException {
    }

    private void handleRemoteRequest(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws MessageHandlingException {
    }

    private void handleRemoteResponse(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws MismatchedResponseException {
        JsonRpcResponse jsonRpcResponse0 = (JsonRpcResponse)this.mObjectMapper.convertValue(jSONObject0, JsonRpcResponse.class);
        PendingRequest pendingRequest0 = jsonRpcPeer0.getAndRemovePendingRequest(jsonRpcResponse0.id);
        if(pendingRequest0 != null) {
            if(pendingRequest0.callback != null) {
                pendingRequest0.callback.onResponse(jsonRpcPeer0, jsonRpcResponse0);
            }
            return;
        }
        throw new MismatchedResponseException(jsonRpcResponse0.id);
    }

    private static void logDispatchException(JsonRpcException jsonRpcException0) {
    }

    @Override  // com.facebook.stetho.websocket.SimpleEndpoint
    public void onClose(SimpleSession simpleSession0, int v, String s) {
    }

    @Override  // com.facebook.stetho.websocket.SimpleEndpoint
    public void onError(SimpleSession simpleSession0, Throwable throwable0) {
        LogRedirector.e("ChromeDevtoolsServer", "onError: ex=" + throwable0.toString());
    }

    @Override  // com.facebook.stetho.websocket.SimpleEndpoint
    public void onMessage(SimpleSession simpleSession0, String s) {
        if(LogRedirector.isLoggable("ChromeDevtoolsServer", 2)) {
            LogRedirector.v("ChromeDevtoolsServer", "onMessage: message=" + s);
        }
        try {
            JsonRpcPeer jsonRpcPeer0 = (JsonRpcPeer)this.mPeers.get(simpleSession0);
            Util.throwIfNull(jsonRpcPeer0);
            this.handleRemoteMessage(jsonRpcPeer0, s);
        }
        catch(IOException iOException0) {
            if(LogRedirector.isLoggable("ChromeDevtoolsServer", 2)) {
                LogRedirector.v("ChromeDevtoolsServer", "Unexpected I/O exception processing message: " + iOException0);
            }
            this.closeSafely(simpleSession0, 0x3F3, iOException0.getClass().getSimpleName());
        }
        catch(MessageHandlingException messageHandlingException0) {
            LogRedirector.i("ChromeDevtoolsServer", "Message could not be processed by implementation: " + messageHandlingException0);
            this.closeSafely(simpleSession0, 0x3F3, messageHandlingException0.getClass().getSimpleName());
        }
        catch(JSONException jSONException0) {
            LogRedirector.v("ChromeDevtoolsServer", "Unexpected JSON exception processing message", jSONException0);
            this.closeSafely(simpleSession0, 0x3F3, jSONException0.getClass().getSimpleName());
        }
    }

    @Override  // com.facebook.stetho.websocket.SimpleEndpoint
    public void onMessage(SimpleSession simpleSession0, byte[] arr_b, int v) {
    }

    @Override  // com.facebook.stetho.websocket.SimpleEndpoint
    public void onOpen(SimpleSession simpleSession0) {
        LogRedirector.d("ChromeDevtoolsServer", "onOpen");
        JsonRpcPeer jsonRpcPeer0 = new JsonRpcPeer(this.mObjectMapper, simpleSession0);
        this.mPeers.put(simpleSession0, jsonRpcPeer0);
    }

    class com.facebook.stetho.inspector.ChromeDevtoolsServer.1 {
        static final int[] $SwitchMap$com$facebook$stetho$inspector$jsonrpc$protocol$JsonRpcError$ErrorCode;

        static {
        }
    }

}

