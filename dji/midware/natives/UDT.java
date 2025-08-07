package dji.midware.natives;

import dji.log.DJILog;

public class UDT {
    static {
        try {
            DJILog.d("FPVController", "try to load udt.so", new Object[0]);
            System.loadLibrary("udt");
            System.loadLibrary("udtjni");
        }
        catch(UnsatisfiedLinkError unused_ex) {
            DJILog.e("UDT", "Couldn\'t load lib", new Object[0]);
        }
    }

    public static native void SwUdpClose() {
    }

    public static native int SwUdpConnect(String arg0, int arg1, int arg2, boolean arg3) {
    }

    public static native boolean SwUdpIsConnected() {
    }

    public static native boolean SwUdpIsPortOccupied() {
    }

    public static native int SwUdpJoyStickSend(byte[] arg0, int arg1, int arg2) {
    }

    public static native int SwUdpSend(byte[] arg0, int arg1, int arg2) {
    }

    public static native void SwUdpStop() {
    }

    public static void bindSocketToNetwork(int v) {
    }

    public static synchronized native int cleanup() {
    }

    public static native int close(int arg0) {
    }

    public static native int connect(int arg0, String arg1, String arg2) {
    }

    public static native int connectWithLocal(int arg0, String arg1, String arg2, String arg3, String arg4) {
    }

    public static void loadLibrary() {
    }

    public static native int recv(int arg0, byte[] arg1, int arg2, int arg3, int arg4) {
    }

    public static native int recvmsg(int arg0, byte[] arg1, int arg2, int arg3) {
    }

    public static native int send(int arg0, byte[] arg1, int arg2, int arg3, int arg4) {
    }

    public static native int sendmsg(int arg0, byte[] arg1, int arg2, int arg3) {
    }

    public static native void setSwRecver(Object arg0) {
    }

    public static native int socket() {
    }

    public static native int socketDgram() {
    }

    public static synchronized native int startup() {
    }
}

