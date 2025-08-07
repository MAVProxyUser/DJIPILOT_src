package dji.midware.sockets.P3;

import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkType;
import dji.midware.natives.FPVController;
import dji.midware.sockets.pub.SocketServer;
import dji.midware.util.DJIEventBusUtil;

public class PhantomService extends SocketServer {
    private static String ip;
    private static PhantomService lhq;
    private DJIPackManager packManager;
    private static int port;

    static {
    }

    public static void Destroy() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGD(String s) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGE(String s) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean dGm() {
        return true;
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void dGn() {
    }

    @Override  // dji.midware.sockets.pub.SocketServer
    public void destroy() {
    }

    public static PhantomService getInstance() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
        DJILinkDaemonService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkType.ADB);
        DJIEventBusUtil.getDefault().post(DataEvent.ConnectOK);
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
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
        FPVController.native_pauseRecvThread(false);
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
        FPVController.native_startRecvThread();
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
        FPVController.native_stopRecvThread();
    }
}

