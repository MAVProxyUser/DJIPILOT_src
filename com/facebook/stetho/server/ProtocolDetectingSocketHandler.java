package com.facebook.stetho.server;

import android.content.Context;
import android.net.LocalSocket;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class ProtocolDetectingSocketHandler extends SecureSocketHandler {
    public static class AlwaysMatchMatcher implements MagicMatcher {
        @Override  // com.facebook.stetho.server.ProtocolDetectingSocketHandler$MagicMatcher
        public boolean matches(InputStream inputStream0) throws IOException {
        }
    }

    public static class ExactMagicMatcher implements MagicMatcher {
        private final byte[] mMagic;

        public ExactMagicMatcher(byte[] arr_b) {
        }

        @Override  // com.facebook.stetho.server.ProtocolDetectingSocketHandler$MagicMatcher
        public boolean matches(InputStream inputStream0) throws IOException {
        }
    }

    static class HandlerInfo {
        public final SocketLikeHandler handler;
        public final MagicMatcher magicMatcher;

        private HandlerInfo(MagicMatcher protocolDetectingSocketHandler$MagicMatcher0, SocketLikeHandler socketLikeHandler0) {
        }

        HandlerInfo(MagicMatcher protocolDetectingSocketHandler$MagicMatcher0, SocketLikeHandler socketLikeHandler0, com.facebook.stetho.server.ProtocolDetectingSocketHandler.1 protocolDetectingSocketHandler$10) {
        }
    }

    public interface MagicMatcher {
        boolean matches(InputStream arg1) throws IOException;
    }

    private static final int SENSING_BUFFER_SIZE;
    private final ArrayList mHandlers;

    public ProtocolDetectingSocketHandler(Context context0) {
        super(context0);
        this.mHandlers = new ArrayList(2);
    }

    public void addHandler(MagicMatcher protocolDetectingSocketHandler$MagicMatcher0, SocketLikeHandler socketLikeHandler0) {
    }

    @Override  // com.facebook.stetho.server.SecureSocketHandler
    protected void onSecured(LocalSocket localSocket0) throws IOException {
    }

    class com.facebook.stetho.server.ProtocolDetectingSocketHandler.1 {
    }

}

