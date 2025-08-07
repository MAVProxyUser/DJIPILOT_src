package com.facebook.stetho.server;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import com.facebook.stetho.common.Util;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class LocalSocketServer {
    static class WorkerThread extends Thread {
        private final LocalSocket mSocket;
        private final SocketHandler mSocketHandler;

        public WorkerThread(LocalSocket localSocket0, SocketHandler socketHandler0) {
        }

        @Override
        public void run() {
        }
    }

    private static final int MAX_BIND_RETRIES;
    private static final int TIME_BETWEEN_BIND_RETRIES_MS;
    private static final String WORKER_THREAD_NAME_PREFIX;
    private final String mAddress;
    private final String mFriendlyName;
    private Thread mListenerThread;
    private LocalServerSocket mServerSocket;
    private final SocketHandler mSocketHandler;
    private boolean mStopped;
    private final AtomicInteger mThreadId;

    public LocalSocketServer(String s, String s1, SocketHandler socketHandler0) {
        this.mThreadId = new AtomicInteger();
        this.mFriendlyName = (String)Util.throwIfNull(s);
        this.mAddress = (String)Util.throwIfNull(s1);
        this.mSocketHandler = socketHandler0;
    }

    private static LocalServerSocket bindToSocket(String s) throws IOException {
    }

    public String getName() {
    }

    private void listenOnAddress(String s) throws IOException {
    }

    public void run() throws IOException {
    }

    public void stop() {
    }
}

