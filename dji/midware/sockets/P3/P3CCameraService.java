package dji.midware.sockets.P3;

import dji.log.DJILogHelper;
import dji.midware.sockets.pub.SocketUdtClient;

public class P3CCameraService extends SocketUdtClient {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIFileUdtConnectStatus extends Enum {
        public static final enum DJIFileUdtConnectStatus Connected;
        public static final enum DJIFileUdtConnectStatus Disconnected;
        private static final DJIFileUdtConnectStatus[] lhj;

        static {
        }

        private DJIFileUdtConnectStatus(String s, int v) {
        }

        public static DJIFileUdtConnectStatus valueOf(String s) {
            return (DJIFileUdtConnectStatus)Enum.valueOf(DJIFileUdtConnectStatus.class, s);
        }

        public static DJIFileUdtConnectStatus[] values() {
        }
    }

    private static String ip;
    private static String lhg;
    private static String lhh;
    private static P3CCameraService lhi;
    private static String port;

    static {
    }

    public static void Destroy() {
    }

    public static void Illlllllllllllllllllll(String s, int v) {
    }

    public static void Illllllllllllllllllllll(String s, int v) {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void Kkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void LOGD(String s) {
        DJILogHelper.getInstance().LOGD(this.TAG, s, false, false);
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void LOGE(String s) {
    }

    @Override  // dji.midware.sockets.pub.SocketUdtClient
    public void destroy() {
    }

    public static P3CCameraService getInstance() {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
        return true;
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onDisconnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseService(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }
}

