package dji.midware.sockets.Mammoth;

import android.util.Log;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.sockets.pub.SocketTcpClient;
import java.util.Locale;

public class MammothCmdServices extends SocketTcpClient {
    private long count;
    private static String ip;
    private long lastT;
    private static MammothCmdServices lhe;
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

    public static MammothCmdServices getInstance() {
    }

    private long getTickCount() {
        return System.currentTimeMillis();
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

    private void printRate(int v) {
        this.count += (long)v;
        if(this.getTickCount() - this.lastT > 1000L) {
            float f = ((float)this.count) * 1.0f / 1024.0f;
            if((f > 1024.0f)) {
                Log.d("download", String.format(Locale.US, "rate %.2f MB\n", ((float)(f / 1024.0f))));
            }
            else {
                Log.d("download", String.format(Locale.US, "rate %.2f KB\n", f));
            }
            this.lastT = this.getTickCount();
            this.count = 0L;
        }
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

