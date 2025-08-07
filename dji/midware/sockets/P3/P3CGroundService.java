package dji.midware.sockets.P3;

import dji.log.DJILogHelper;
import dji.midware.data.manager.P3.DJINotSyncPackManager;
import dji.midware.sockets.pub.SocketTcpClient;

public class P3CGroundService extends SocketTcpClient {
    private static String ip;
    private static String lhg;
    private static P3CGroundService lhk;
    private DJINotSyncPackManager lhl;
    private static int localPort;
    private static int port;

    static {
    }

    public static void Destroy() {
    }

    public static void Illlllllllllllllllllll(String s, int v) {
    }

    public static void Illllllllllllllllllllll(String s, int v) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGD(String s) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGE(String s) {
        DJILogHelper.getInstance().LOGE(this.TAG, s, false, false);
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean dGm() {
        return true;
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void dGn() {
    }

    @Override  // dji.midware.sockets.pub.SocketTcpClient
    public void destroy() {
    }

    public static P3CGroundService getInstance() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
        WifiService.getInstance().onConnect();
    }

    @Override  // dji.midware.sockets.pub.SocketTcpClient
    public void onDisconnect() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void parse(byte[] arr_b, int v, int v1) {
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

