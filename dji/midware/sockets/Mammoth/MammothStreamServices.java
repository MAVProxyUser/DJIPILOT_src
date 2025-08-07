package dji.midware.sockets.Mammoth;

import dji.log.DJILogHelper;
import dji.midware.sockets.pub.SocketTcpClient;
import dji.midware.util.save.StreamDataObserver;
import java.net.Socket;

public class MammothStreamServices extends SocketTcpClient {
    private byte[] extraBufForParsing;
    private static String ip;
    private static MammothStreamServices lhf;
    private StreamDataObserver needPackObserver;
    private StreamDataObserver noNeedPackObserver;
    private static int port;

    static {
    }

    private MammothStreamServices() {
        super("192.168.1.1", MammothStreamServices.port);
    }

    public static void Destroy() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGD(String s) {
        DJILogHelper.getInstance().LOGD(this.TAG, s, false, false);
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGE(String s) {
    }

    @Override  // dji.midware.sockets.pub.SocketTcpClient
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0) throws Exception {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void dGl() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean dGm() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void dGn() {
    }

    @Override  // dji.midware.sockets.pub.SocketTcpClient
    public void destroy() {
    }

    public static MammothStreamServices getInstance() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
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

