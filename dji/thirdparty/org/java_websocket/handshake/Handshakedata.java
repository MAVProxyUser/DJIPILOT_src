package dji.thirdparty.org.java_websocket.handshake;

import java.util.Iterator;

public interface Handshakedata {
    byte[] getContent();

    String getFieldValue(String arg1);

    boolean hasFieldValue(String arg1);

    Iterator iterateHttpFields();
}

