package com.mapzen.android.lost.api;

import android.content.Context;
import java.lang.ref.WeakReference;

public interface LostApiClient {
    public static final class Builder {
        private final Context context;
        private WeakReference irc;

        public Builder(Context context0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
        }

        public LostApiClient cBU() {
        }
    }

    public interface ConnectionCallbacks {
        void onConnected();

        void onConnectionSuspended();
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks arg1);

    void connect();

    void disconnect();

    boolean isConnected();
}

