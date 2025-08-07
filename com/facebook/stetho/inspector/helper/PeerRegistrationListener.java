package com.facebook.stetho.inspector.helper;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;

public interface PeerRegistrationListener {
    void onPeerRegistered(JsonRpcPeer arg1);

    void onPeerUnregistered(JsonRpcPeer arg1);
}

