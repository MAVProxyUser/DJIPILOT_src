package dji.midware.sockets.dpad;

import android.util.Log;
import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.dsl.Disruptor;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.sockets.pub.SocketTcpClient;
import dji.midware.usb.P3.RecvBufferEvent;
import dji.midware.util.save.StreamDataObserver;
import java.util.concurrent.ThreadFactory;

public class DPadCmdService extends SocketTcpClient implements EventHandler {
    private static final String TAG;
    private long count;
    private static String ip;
    Disruptor khJ;
    ThreadFactory khL;
    private long lastT;
    private RingBuffer lgT;
    private static final int lhD;
    private static DPadCmdService lhE;
    private StreamDataObserver lhF;
    private long lhG;
    private int lhH;
    private int lhI;
    private DJIPackManager packManager;
    private static int port;

    static {
    }

    public static void Destroy() {
    }

    private void Kkkkkkkkkkk(byte[] arr_b, int v) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGD(String s) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void LOGE(String s) {
        DJILogHelper.getInstance().LOGE("DPadCmdService", s, false, false);
        DJILog.saveConnectDebug(s);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecvBufferEvent recvBufferEvent0, long v, boolean z) {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean canDo() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void dGl() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean dGm() {
        return true;
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public void dGn() {
    }

    private void dGx() {
    }

    @Override  // dji.midware.sockets.pub.SocketTcpClient
    public void destroy() {
        super.destroy();
        DPadCmdService.lhE = null;
    }

    public static DPadCmdService getInstance() {
    }

    // String Decryptor: 2 succeeded, 0 failed
    private long getTickCount() {
    }

    @Override  // dji.midware.sockets.pub.DJISocket
    public boolean isConnected() {
        return super.isConnected();
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void onConnect() {
        DPadWifiService.getInstance().onConnect();
        DJILog.saveConnectDebug("DpadCmdServices onConnect invoke: ┌─────────────────────────────────────────────────────────────────────────────────────────────────\n│ dji.log.DJILog.getCurrentStack(Unknown Source)\n│ dji.midware.sockets.dpad.DPadCmdService.onConnect(Unknown Source)\n└─────────────────────────────────────────────────────────────────────────────────────────────────");
    }

    @Override  // dji.midware.sockets.pub.SocketTcpClient
    public void onDisconnect() {
    }

    @Override  // com.lmax.disruptor.EventHandler
    public void onEvent(Object object0, long v, boolean z) throws Exception {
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

    private void printRate(int v) {
        this.count += (long)v;
        if(1710882808260L - this.lastT > 1000L) {
            float f = ((float)this.count) * 1.0f / 1024.0f;
            if((f > 1024.0f)) {
                Log.d("download", String.format("rate %.2f MB\n", ((float)(f / 1024.0f))));
            }
            else {
                Log.d("download", String.format("rate %.2f KB\n", f));
            }
            this.lastT = 1710882808260L;
            this.count = 0L;
        }
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeRecvThread() {
    }

    private void saveLog(String s) {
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

    class dji.midware.sockets.dpad.DPadCmdService.1 implements ThreadFactory {
        final DPadCmdService lhJ;

        dji.midware.sockets.dpad.DPadCmdService.1() {
            DPadCmdService.this = dPadCmdService0;
            super();
        }

        @Override
        public Thread newThread(Runnable runnable0) {
            Thread thread0 = new Thread(runnable0, "dpadCmd-disruptor");
            thread0.setPriority(9);
            return thread0;
        }
    }

}

