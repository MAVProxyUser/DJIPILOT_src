package com.facebook.stetho.dumpapp;

import com.facebook.stetho.server.SocketLike;
import com.facebook.stetho.server.SocketLikeHandler;
import java.io.DataInputStream;
import java.io.IOException;

public class DumpappSocketLikeHandler implements SocketLikeHandler {
    public static final byte[] PROTOCOL_MAGIC;
    public static final int PROTOCOL_VERSION;
    private final Dumper mDumper;

    static {
    }

    public DumpappSocketLikeHandler(Dumper dumper0) {
    }

    static void dump(Dumper dumper0, Framer framer0, String[] arr_s) throws IOException {
    }

    private void establishConversation(DataInputStream dataInputStream0) throws IOException {
    }

    private static IOException logAndThrowProtocolException(String s) throws IOException {
    }

    @Override  // com.facebook.stetho.server.SocketLikeHandler
    public void onAccepted(SocketLike socketLike0) throws IOException {
    }

    private String[] readArgs(Framer framer0) throws IOException {
    }
}

