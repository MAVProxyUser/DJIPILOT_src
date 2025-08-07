package com.facebook.stetho.inspector.network;

import android.content.Context;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.helper.PeersRegisteredListener;

public class NetworkPeerManager extends ChromePeerManager {
    private AsyncPrettyPrinterRegistry mAsyncPrettyPrinterRegistry;
    private AsyncPrettyPrinterInitializer mPrettyPrinterInitializer;
    private final ResponseBodyFileManager mResponseBodyFileManager;
    private final PeersRegisteredListener mTempFileCleanup;
    private static NetworkPeerManager sInstance;

    public NetworkPeerManager(ResponseBodyFileManager responseBodyFileManager0) {
        this.mTempFileCleanup = new PeersRegisteredListener() {
            {
                NetworkPeerManager.this = networkPeerManager0;
                super();
            }

            @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
            public void onFirstPeerRegistered() {
            }

            @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
            public void onLastPeerUnregistered() {
            }
        };
        this.mResponseBodyFileManager = responseBodyFileManager0;
        this.setListener(this.mTempFileCleanup);
    }

    static AsyncPrettyPrinterRegistry access$000(NetworkPeerManager networkPeerManager0) {
    }

    static AsyncPrettyPrinterRegistry access$002(NetworkPeerManager networkPeerManager0, AsyncPrettyPrinterRegistry asyncPrettyPrinterRegistry0) {
    }

    static AsyncPrettyPrinterInitializer access$100(NetworkPeerManager networkPeerManager0) {
    }

    static ResponseBodyFileManager access$200(NetworkPeerManager networkPeerManager0) {
    }

    public AsyncPrettyPrinterRegistry getAsyncPrettyPrinterRegistry() {
    }

    public static NetworkPeerManager getInstanceOrNull() {
    }

    public static NetworkPeerManager getOrCreateInstance(Context context0) {
    }

    public ResponseBodyFileManager getResponseBodyFileManager() {
    }

    public void setPrettyPrinterInitializer(AsyncPrettyPrinterInitializer asyncPrettyPrinterInitializer0) {
    }
}

