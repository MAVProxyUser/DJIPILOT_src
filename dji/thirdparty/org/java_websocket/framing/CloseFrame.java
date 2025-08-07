package dji.thirdparty.org.java_websocket.framing;

import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidFrameException;

public interface CloseFrame extends Framedata {
    public static final int ABNORMAL_CLOSE;
    public static final int BUGGYCLOSE;
    public static final int EXTENSION;
    public static final int FLASHPOLICY;
    public static final int GOING_AWAY;
    public static final int NEVER_CONNECTED;
    public static final int NOCODE;
    public static final int NORMAL;
    public static final int NO_UTF8;
    public static final int POLICY_VALIDATION;
    public static final int PROTOCOL_ERROR;
    public static final int REFUSE;
    public static final int TLS_ERROR;
    public static final int TOOBIG;
    public static final int UNEXPECTED_CONDITION;

    int getCloseCode() throws InvalidFrameException;

    String getMessage() throws InvalidDataException;
}

