package com.facebook.stetho.server;

import android.content.Context;
import android.net.Credentials;
import android.net.LocalSocket;
import com.facebook.stetho.common.LogUtil;
import java.io.IOException;

public abstract class SecureSocketHandler implements SocketHandler {
    private final Context mContext;

    public SecureSocketHandler(Context context0) {
        this.mContext = context0;
    }

    private static void enforcePermission(Context context0, LocalSocket localSocket0) throws IOException, PeerAuthorizationException {
        Credentials credentials0 = localSocket0.getPeerCredentials();
        int v = credentials0.getUid();
        int v1 = credentials0.getPid();
        if(LogUtil.isLoggable(2)) {
            LogUtil.v("Got request from uid=%d, pid=%d", new Object[]{v, v1});
        }
        if(context0.checkPermission("android.permission.DUMP", v1, v) == 0) {
            return;
        }
        throw new PeerAuthorizationException("Peer pid=" + v1 + ", uid=" + v + " does not have " + "android.permission.DUMP");
    }

    @Override  // com.facebook.stetho.server.SocketHandler
    public final void onAccepted(LocalSocket localSocket0) throws IOException {
    }

    protected abstract void onSecured(LocalSocket arg1) throws IOException;
}

