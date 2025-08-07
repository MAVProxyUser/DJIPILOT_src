package org.apache.commons.net.ntp;

import java.io.IOException;
import java.net.InetAddress;
import org.apache.commons.net.DatagramSocketClient;

public final class NTPUDPClient extends DatagramSocketClient {
    public static final int DEFAULT_PORT;
    private int _version;

    public TimeInfo getTime(InetAddress inetAddress0) throws IOException {
    }

    public TimeInfo getTime(InetAddress inetAddress0, int v) throws IOException {
    }

    public int getVersion() {
    }

    public void setVersion(int v) {
    }
}

