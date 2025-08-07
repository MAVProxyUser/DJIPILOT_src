package com.facebook.stetho.websocket;

class FrameHelper {
    public static Frame createBinaryFrame(byte[] arr_b) {
    }

    public static Frame createCloseFrame(int v, String s) {
    }

    public static Frame createPingFrame(byte[] arr_b, int v) {
        return FrameHelper.createSimpleFrame(((byte)9), arr_b, v);
    }

    public static Frame createPongFrame(byte[] arr_b, int v) {
    }

    private static Frame createSimpleFrame(byte b, byte[] arr_b) {
    }

    private static Frame createSimpleFrame(byte b, byte[] arr_b, int v) {
    }

    public static Frame createTextFrame(String s) {
    }
}

