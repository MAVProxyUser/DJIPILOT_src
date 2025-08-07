package androidx.core.net;

import android.net.TrafficStats;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;

public final class TrafficStatsCompat {
    @Deprecated
    public static void clearThreadStatsTag() {
        TrafficStats.clearThreadStatsTag();
    }

    @Deprecated
    public static int getThreadStatsTag() {
        return TrafficStats.getThreadStatsTag();
    }

    @Deprecated
    public static void incrementOperationCount(int v) {
        TrafficStats.incrementOperationCount(v);
    }

    public static void incrementOperationCount(int v, int v1) {
    }

    public static void setThreadStatsTag(int v) {
    }

    public static void tagDatagramSocket(DatagramSocket datagramSocket0) throws SocketException {
    }

    public static void tagSocket(Socket socket0) throws SocketException {
    }

    public static void untagDatagramSocket(DatagramSocket datagramSocket0) throws SocketException {
    }

    public static void untagSocket(Socket socket0) throws SocketException {
    }
}

