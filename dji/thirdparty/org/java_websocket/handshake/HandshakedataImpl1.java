package dji.thirdparty.org.java_websocket.handshake;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

public class HandshakedataImpl1 implements HandshakeBuilder {
    private byte[] content;
    private TreeMap map;

    @Override  // dji.thirdparty.org.java_websocket.handshake.Handshakedata
    public byte[] getContent() {
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.Handshakedata
    public String getFieldValue(String s) {
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.Handshakedata
    public boolean hasFieldValue(String s) {
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.Handshakedata
    public Iterator iterateHttpFields() {
        return Collections.unmodifiableSet(this.map.keySet()).iterator();
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.HandshakeBuilder
    public void put(String s, String s1) {
    }

    @Override  // dji.thirdparty.org.java_websocket.handshake.HandshakeBuilder
    public void setContent(byte[] arr_b) {
    }
}

