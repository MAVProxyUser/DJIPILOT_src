package com.facebook.stetho.inspector.jsonrpc;

import android.database.Observable;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.json.ObjectMapper;
import com.facebook.stetho.websocket.SimpleSession;
import java.nio.channels.NotYetConnectedException;
import java.util.HashMap;
import java.util.Map;

public class JsonRpcPeer {
    static class DisconnectObservable extends Observable {
        private DisconnectObservable() {
        }

        DisconnectObservable(com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer.1 jsonRpcPeer$10) {
        }

        public void onDisconnect() {
            int v = this.mObservers.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((DisconnectReceiver)this.mObservers.get(v1)).onDisconnect();
            }
        }
    }

    private final DisconnectObservable mDisconnectObservable;
    private long mNextRequestId;
    private final ObjectMapper mObjectMapper;
    private final SimpleSession mPeer;
    private final Map mPendingRequests;

    public JsonRpcPeer(ObjectMapper objectMapper0, SimpleSession simpleSession0) {
        this.mPendingRequests = new HashMap();
        this.mDisconnectObservable = new DisconnectObservable(null);
        this.mObjectMapper = objectMapper0;
        this.mPeer = (SimpleSession)Util.throwIfNull(simpleSession0);
    }

    public PendingRequest getAndRemovePendingRequest(long v) {
    }

    public SimpleSession getWebSocket() {
        return this.mPeer;
    }

    public void invokeDisconnectReceivers() {
    }

    public void invokeMethod(String s, Object object0, PendingRequestCallback pendingRequestCallback0) throws NotYetConnectedException {
    }

    private long preparePendingRequest(PendingRequestCallback pendingRequestCallback0) {
    }

    public void registerDisconnectReceiver(DisconnectReceiver disconnectReceiver0) {
    }

    public void unregisterDisconnectReceiver(DisconnectReceiver disconnectReceiver0) {
    }

    class com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer.1 {
    }

}

