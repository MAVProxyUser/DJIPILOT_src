package org.apache.commons.net.telnet;

public interface TelnetNotificationHandler {
    public static final int RECEIVED_COMMAND;
    public static final int RECEIVED_DO;
    public static final int RECEIVED_DONT;
    public static final int RECEIVED_WILL;
    public static final int RECEIVED_WONT;

    void receivedNegotiation(int arg1, int arg2);
}

