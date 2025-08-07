package com.amazonaws.http;

import com.amazonaws.logging.Log;
import java.util.ArrayList;
import org.apache.http.conn.ClientConnectionManager;

public final class IdleConnectionReaper extends Thread {
    private static final ArrayList CONNECTION_MANAGERS;
    private static final int MINUTE_IN_SECONDS;
    private static final int PERIOD_MILLISECONDS;
    private static IdleConnectionReaper instance;
    static final Log log;
    private volatile boolean shuttingDown;

    static {
    }

    private void markShuttingDown() {
        this.shuttingDown = true;
    }

    public static boolean registerConnectionManager(ClientConnectionManager clientConnectionManager0) {
    }

    public static boolean removeConnectionManager(ClientConnectionManager clientConnectionManager0) {
    }

    @Override
    public void run() {
    }

    public static boolean shutdown() {
    }

    static int size() {
    }
}

