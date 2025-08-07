package com.facebook.stetho.inspector;

import android.content.Context;
import com.facebook.stetho.server.SocketLike;
import com.facebook.stetho.server.SocketLikeHandler;
import com.facebook.stetho.server.http.LightHttpServer;
import java.io.IOException;

public class DevtoolsSocketHandler implements SocketLikeHandler {
    private final Context mContext;
    private final Iterable mModules;
    private final LightHttpServer mServer;

    public DevtoolsSocketHandler(Context context0, Iterable iterable0) {
    }

    private LightHttpServer createServer() {
    }

    @Override  // com.facebook.stetho.server.SocketLikeHandler
    public void onAccepted(SocketLike socketLike0) throws IOException {
    }
}

