package dji.midware.aoabridge;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class AppEventClient {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Event extends Enum {
        public static final enum Event Connected;
        public static final enum Event DisConnected;
        private static final Event[] jUx;

        static {
        }

        private Event(String s, int v) {
        }

        public static Event valueOf(String s) {
        }

        public static Event[] values() {
            return (Event[])Event.jUx.clone();
        }
    }

    private InputStream in;
    private String ip;
    private boolean isConnected;
    private Socket jUt;
    private OutputStream out;
    private int port;

    public AppEventClient(String s, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0) {
        appEventClient0.closeSocket();
    }

    static Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0) {
        return appEventClient0.port;
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0, InputStream inputStream0) {
    }

    static OutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0, OutputStream outputStream0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0) {
        return appEventClient0.ip;
    }

    static Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppEventClient appEventClient0, Socket socket0) {
        appEventClient0.jUt = socket0;
        return socket0;
    }

    public boolean aZM() {
    }

    public void bPu() {
    }

    private void closeSocket() {
    }

    private void djn() {
    }

    public void init() {

        class dji.midware.aoabridge.AppEventClient.1 extends Thread {
            final AppEventClient jUw;

            dji.midware.aoabridge.AppEventClient.1(AppEventClient appEventClient0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }
}

