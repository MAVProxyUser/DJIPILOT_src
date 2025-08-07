package dji.midware.sockets.P3;

import dji.midware.sockets.pub.SocketUdtClient;
import dji.midware.util.save.StreamDataObserver;

public class P3CLiveStreamService extends SocketUdtClient {
    private static String ip;
    private static String lhg;
    private static String lhh;
    private static String lhm;
    private static String lhn;
    private static P3CLiveStreamService lho;
    private StreamDataObserver parseObserver;
    private static String port;

    static {
    }

    public static void Destroy() {
        P3CLiveStreamService p3CLiveStreamService0 = P3CLiveStreamService.lho;
        if(p3CLiveStreamService0 != null) {
            p3CLiveStreamService0.destroy();
        }
    }

    public static void Illlllllllllllllllllll(String s, int v) {
    }

    public static void Illllllllllllllllllllll(String s, int v) {
        P3CLiveStreamService.lhg = s;
        P3CLiveStreamService.lhh = "" + v;
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void Kkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void LOGD(String s) {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public void LOGE(String s) {
    }

    public static void dGo() {
    }

    @Override  // dji.midware.sockets.pub.SocketUdtClient
    public void destroy() {
    }

    public static P3CLiveStreamService getInstance() {
    }

    @Override  // dji.midware.sockets.pub.DJIUdtSocket
    public boolean isConnected() {
        return super.isConnected();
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

