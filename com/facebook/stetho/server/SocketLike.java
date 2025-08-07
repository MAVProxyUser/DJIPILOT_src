package com.facebook.stetho.server;

import android.net.LocalSocket;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class SocketLike {
    private final LeakyBufferedInputStream mLeakyInput;
    private final LocalSocket mSocket;

    public SocketLike(LocalSocket localSocket0, LeakyBufferedInputStream leakyBufferedInputStream0) {
    }

    public SocketLike(SocketLike socketLike0, LeakyBufferedInputStream leakyBufferedInputStream0) {
    }

    public InputStream getInput() throws IOException {
    }

    public OutputStream getOutput() throws IOException {
    }
}

