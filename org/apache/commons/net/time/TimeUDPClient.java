package org.apache.commons.net.time;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Date;
import org.apache.commons.net.DatagramSocketClient;

public final class TimeUDPClient extends DatagramSocketClient {
    public static final int DEFAULT_PORT;
    public static final long SECONDS_1900_TO_1970;
    private final byte[] __dummyData;
    private final byte[] __timeData;

    public Date getDate(InetAddress inetAddress0) throws IOException {
    }

    public Date getDate(InetAddress inetAddress0, int v) throws IOException {
    }

    public long getTime(InetAddress inetAddress0) throws IOException {
    }

    public long getTime(InetAddress inetAddress0, int v) throws IOException {
    }
}

