package com.facebook.stetho.inspector.helper;

import com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.PendingRequestCallback;
import java.util.Map;

public class ChromePeerManager {
    class UnregisterOnDisconnect implements DisconnectReceiver {
        private final JsonRpcPeer mPeer;

        public UnregisterOnDisconnect(ChromePeerManager chromePeerManager0, JsonRpcPeer jsonRpcPeer0) {
        }

        @Override  // com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver
        public void onDisconnect() {
            ChromePeerManager.this.removePeer(this.mPeer);
        }
    }

    private static final String TAG;
    private PeerRegistrationListener mListener;
    private final Map mReceivingPeers;
    private JsonRpcPeer[] mReceivingPeersSnapshot;

    public boolean addPeer(JsonRpcPeer jsonRpcPeer0) {
    }

    private JsonRpcPeer[] getReceivingPeersSnapshot() {
        JsonRpcPeer[] arr_jsonRpcPeer;
        synchronized(this) {
            if(this.mReceivingPeersSnapshot == null) {
                this.mReceivingPeersSnapshot = (JsonRpcPeer[])this.mReceivingPeers.keySet().toArray(new JsonRpcPeer[this.mReceivingPeers.size()]);
            }
            arr_jsonRpcPeer = this.mReceivingPeersSnapshot;
        }
        return arr_jsonRpcPeer;
    }

    public boolean hasRegisteredPeers() {
    }

    public void invokeMethodOnPeers(String s, Object object0, PendingRequestCallback pendingRequestCallback0) {
    }

    public void removePeer(JsonRpcPeer jsonRpcPeer0) {
    }

    private void sendMessageToPeers(String s, Object object0, PendingRequestCallback pendingRequestCallback0) {
    }

    public void sendNotificationToPeers(String s, Object object0) {
    }

    public void setListener(PeerRegistrationListener peerRegistrationListener0) {
    }
}

