package dji.midware.wsbridge;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;

public class BridgeWSConnectionManager {
    static class LazyHolder {
        private static final BridgeWSConnectionManager INSTANCE;

        static {
        }

        static BridgeWSConnectionManager access$300() {
        }
    }

    private static final String DEFAULT_IP;
    private static final String HOST_PREFIX;
    private static final String HOST_SUFFIX;
    private static final int MAX_BUFFER_SIZE;
    private static final int TRANSFER_SIZE_WITHOUT_VIDEO;
    private static final int TRANSFER_SIZE_WITH_VIDEO;
    private ByteArrayOutputStream buffer;
    private InputStream inStream;
    private StringBuilder ipAddress;
    private boolean isReconnecting;
    private OutputStream outStream;
    ScheduledExecutorService reconnectExecutor;
    private DJIWebSocketClient socketClient;

    private BridgeWSConnectionManager() {
    }

    BridgeWSConnectionManager(dji.midware.wsbridge.BridgeWSConnectionManager.1 bridgeWSConnectionManager$10) {
    }

    static void access$000(BridgeWSConnectionManager bridgeWSConnectionManager0, byte[] arr_b, int v, int v1) {
    }

    static DJIWebSocketClient access$200(BridgeWSConnectionManager bridgeWSConnectionManager0) {
    }

    static DJIWebSocketClient access$202(BridgeWSConnectionManager bridgeWSConnectionManager0, DJIWebSocketClient dJIWebSocketClient0) {
    }

    static void access$400(BridgeWSConnectionManager bridgeWSConnectionManager0) {
    }

    static StringBuilder access$500(BridgeWSConnectionManager bridgeWSConnectionManager0) {
    }

    static boolean access$602(BridgeWSConnectionManager bridgeWSConnectionManager0, boolean z) {
    }

    private void getCurrentBridgeIPAddress() {
    }

    public InputStream getInputStream() {
        return this.inStream;
    }

    public static BridgeWSConnectionManager getInstance() {
    }

    public OutputStream getOutputStream() {
        return this.outStream;
    }

    private boolean isConnected() {
    }

    void reconnect() {

        class dji.midware.wsbridge.BridgeWSConnectionManager.3 implements Runnable {
            dji.midware.wsbridge.BridgeWSConnectionManager.3(BridgeWSConnectionManager bridgeWSConnectionManager0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private boolean send(byte[] arr_b, int v) {
    }

    private void sendIfReady() {
    }

    private void writeAfterFilter(byte[] arr_b, int v, int v1) {
    }

    class dji.midware.wsbridge.BridgeWSConnectionManager.1 extends OutputStream {
        dji.midware.wsbridge.BridgeWSConnectionManager.1(BridgeWSConnectionManager bridgeWSConnectionManager0) {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
            if(v1 != -1) {
                BridgeWSConnectionManager.access$000(BridgeWSConnectionManager.this, arr_b, v, v1);
            }
        }
    }


    class dji.midware.wsbridge.BridgeWSConnectionManager.2 extends InputStream {
        dji.midware.wsbridge.BridgeWSConnectionManager.2(BridgeWSConnectionManager bridgeWSConnectionManager0) {
        }

        @Override
        public int read() throws IOException {
            int v;
            synchronized(this) {
                if(BridgeWSConnectionManager.this.isConnected()) {
                    v = BridgeWSConnectionManager.access$200(BridgeWSConnectionManager.this).read().get();
                    return v;
                }
                return 0;
            }
            return v;
        }

        @Override
        public int read(byte[] arr_b) throws IOException {
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
            int v2;
            synchronized(this) {
                if(BridgeWSConnectionManager.this.isConnected()) {
                    ByteBuffer byteBuffer0 = BridgeWSConnectionManager.access$200(BridgeWSConnectionManager.this).read();
                    v2 = Math.min(byteBuffer0.remaining(), arr_b.length);
                    byteBuffer0.get(arr_b, v, v2);
                    return v2;
                }
                return 0;
            }
            return v2;
        }
    }

}

