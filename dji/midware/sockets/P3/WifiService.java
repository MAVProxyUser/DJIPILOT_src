package dji.midware.sockets.P3;

import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.sockets.Mammoth.MammothCmdServices;
import dji.midware.sockets.Mammoth.MammothStreamServices;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

public class WifiService implements DJIServiceInterface {
    static class WifiInitWorker implements Runnable {
        private boolean lhC;

        public WifiInitWorker(boolean z) {
        }

        private void dGv() {
        }

        private void dGw() {
        }

        @Override
        public void run() {
        }
    }

    private static final String TAG;
    private static Executor lhA;
    private static CountDownLatch lhB;
    private static WifiService lhr;
    private static volatile P3CRemoteService lhs;
    private static volatile P3CGroundService lht;
    private static volatile P3CLiveStreamService lhu;
    private static volatile P3CCameraService lhv;
    private static volatile SwUdpService lhw;
    private static MammothStreamServices lhx;
    private static MammothCmdServices lhy;
    private int lhz;

    static {
    }

    public static void Destroy() {
    }

    static MammothCmdServices Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MammothCmdServices mammothCmdServices0) {
        WifiService.lhy = mammothCmdServices0;
        return mammothCmdServices0;
    }

    static MammothStreamServices Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MammothStreamServices mammothStreamServices0) {
        WifiService.lhx = mammothStreamServices0;
        return mammothStreamServices0;
    }

    static P3CCameraService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P3CCameraService p3CCameraService0) {
    }

    static P3CGroundService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P3CGroundService p3CGroundService0) {
    }

    static P3CLiveStreamService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P3CLiveStreamService p3CLiveStreamService0) {
    }

    static P3CRemoteService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P3CRemoteService p3CRemoteService0) {
    }

    static SwUdpService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwUdpService swUdpService0) {
    }

    public static void connect() {
    }

    private static void dGp() {
    }

    public static void dGq() {
    }

    public boolean dGr() {
        return WifiService.lhw != null && (WifiService.lhw.isConnected());
    }

    public static boolean dGs() {
    }

    public static void dGt() {
    }

    static CountDownLatch dGu() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    public static void disconnect() {
    }

    public static WifiService getInstance() {
    }

    private static boolean intercept() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
        if(WifiService.lhs != null && (WifiService.lhs.isConnected())) {
            return true;
        }
        if(WifiService.lht != null && (WifiService.lht.isConnected())) {
            return true;
        }
        return WifiService.lhw != null && (WifiService.lhw.isConnected()) ? true : WifiService.lhy != null && (WifiService.lhy.isConnected());
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
    }

    public boolean isRcConnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    public static boolean isWaitingForDisconnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onDisconnect() {
        __monitor_enter(this);
        __monitor_exit(this);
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
    public void sendmessage(SendPack sendPack0) {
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

