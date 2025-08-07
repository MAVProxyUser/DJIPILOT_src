package com.facebook.stetho.inspector.jsonrpc;

import com.facebook.stetho.inspector.jsonrpc.protocol.JsonRpcResponse;

public interface PendingRequestCallback {
    void onResponse(JsonRpcPeer arg1, JsonRpcResponse arg2);
}

