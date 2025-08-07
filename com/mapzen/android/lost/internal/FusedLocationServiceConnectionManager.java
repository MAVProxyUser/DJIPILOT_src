package com.mapzen.android.lost.internal;

import android.content.Context;
import android.os.IBinder;
import com.mapzen.android.lost.api.LostApiClient.ConnectionCallbacks;
import java.util.Set;

public class FusedLocationServiceConnectionManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ConnectState extends Enum {
        public static final enum ConnectState irB;
        public static final enum ConnectState irC;
        public static final enum ConnectState irD;
        private static final ConnectState[] irE;

        static {
            ConnectState.irB = new ConnectState("IDLE", 0);
            ConnectState.irC = new ConnectState("CONNECTING", 1);
            ConnectState.irD = new ConnectState("CONNECTED", 2);
            ConnectState.irE = new ConnectState[]{ConnectState.irB, ConnectState.irC, ConnectState.irD};
        }

        private ConnectState(String s, int v) {
        }

        public static ConnectState valueOf(String s) {
        }

        public static ConnectState[] values() {
        }
    }

    public interface EventCallbacks {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder arg1);

        void ca(Context arg1);

        void onDisconnect();
    }

    Set irA;
    private EventCallbacks iry;
    private ConnectState irz;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EventCallbacks fusedLocationServiceConnectionManager$EventCallbacks0) {
    }

    public void cCl() {
    }

    public Set cCm() {
    }

    public void disconnect() {
        if(this.irz != ConnectState.irB) {
            this.irz = ConnectState.irB;
            EventCallbacks fusedLocationServiceConnectionManager$EventCallbacks0 = this.iry;
            if(fusedLocationServiceConnectionManager$EventCallbacks0 != null) {
                fusedLocationServiceConnectionManager$EventCallbacks0.onDisconnect();
            }
        }
    }

    public boolean isConnected() {
        return this.irz == ConnectState.irD;
    }

    public boolean isConnecting() {
    }
}

