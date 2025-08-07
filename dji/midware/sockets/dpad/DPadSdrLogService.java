package dji.midware.sockets.dpad;

import android.os.Handler;
import android.util.ArrayMap;
import dji.log.DJILog;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.util.BackgroundLooper;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Set;

public class DPadSdrLogService implements DJIServiceInterface, Runnable {
    private static final int BUFFER_SIZE;
    private static final String TAG;
    private volatile boolean bzX;
    private static final String ip;
    private static final int lhK;
    private static final int lhL;
    private static final int lhM;
    private static final int lhN;
    private static final int[] lhO;
    private Selector lhP;
    private ArrayMap lhQ;
    private byte[] lhR;
    private ByteBuffer lhS;
    private Thread lhT;
    private Runnable lhU;

    static {
    }

    private void RS(int v) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DPadSdrLogService dPadSdrLogService0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DPadSdrLogService dPadSdrLogService0) {
    }

    static Selector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DPadSdrLogService dPadSdrLogService0) {
    }

    static ArrayMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DPadSdrLogService dPadSdrLogService0) {
        return dPadSdrLogService0.lhQ;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectionKey selectionKey0) {
    }

    static SelectionKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DPadSdrLogService dPadSdrLogService0, Selector selector0, String s, int v) throws IOException {
    }

    private SelectionKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Selector selector0, String s, int v) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectionKey selectionKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectionKey selectionKey0, byte[] arr_b, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DPadSdrLogService dPadSdrLogService0) {
        return dPadSdrLogService0.bzX;
    }

    static int[] access$200() {
    }

    private void dGA() {
    }

    private void dGB() {
    }

    private Handler dGC() {
        return BackgroundLooper.dIV().handler;
    }

    private void dGy() {
    }

    private void dGz() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
        return false;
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

    @Override
    public void run() {
        while(!this.bzX) {
            try {
                if(this.lhP.select() == 0) {
                    Thread.sleep(100L);
                }
                else {
                    Set set0 = this.lhP.selectedKeys();
                    for(Object object0: set0) {
                        SelectionKey selectionKey0 = (SelectionKey)object0;
                        if(!selectionKey0.isValid()) {
                            selectionKey0.channel().close();
                            this.lhQ.remove(selectionKey0);
                            continue;
                        }
                        if(selectionKey0.isReadable()) {
                            SocketChannel socketChannel0 = (SocketChannel)selectionKey0.channel();
                            this.lhS.clear();
                            int v = socketChannel0.read(this.lhS);
                            if(v > 0) {
                                this.lhS.flip();
                                this.lhS.get(this.lhR, 0, v);
                                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(selectionKey0, this.lhR, v);
                                continue;
                            }
                            if(v >= 0) {
                                continue;
                            }
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(selectionKey0);
                            continue;
                        }
                        if(!selectionKey0.isConnectable()) {
                            continue;
                        }
                        SocketChannel socketChannel1 = (SocketChannel)selectionKey0.channel();
                        if(!socketChannel1.isConnectionPending()) {
                            continue;
                        }
                        socketChannel1.finishConnect();
                        DJILog.d("DPadSdrLogService", "port connected = " + ((InetSocketAddress)socketChannel1.getRemoteAddress()).getPort(), new Object[0]);
                    }
                    set0.clear();
                }
            }
            catch(ClosedSelectorException closedSelectorException0) {
                DJILog.d("DPadSdrLogService", "closed selector exception : " + closedSelectorException0.getMessage(), new Object[0]);
                try {
                    Thread.sleep(1000L);
                }
                catch(InterruptedException interruptedException0) {
                    interruptedException0.printStackTrace();
                }
                this.dGA();
                this.dGy();
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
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

    class dji.midware.sockets.dpad.DPadSdrLogService.1 implements Runnable {
        final DPadSdrLogService lhV;

        dji.midware.sockets.dpad.DPadSdrLogService.1() {
            DPadSdrLogService.this = dPadSdrLogService0;
            super();
        }

        @Override
        public void run() {
        }
    }

}

