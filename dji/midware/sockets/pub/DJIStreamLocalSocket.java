package dji.midware.sockets.pub;

import android.net.LocalSocket;
import android.net.LocalSocketAddress.Namespace;
import android.net.LocalSocketAddress;
import android.os.Process;
import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.InsufficientCapacityException;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.dsl.Disruptor;
import dji.log.DJILog;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.media.DJIVideoProcessTimeTest.VideoProcessPoint;
import dji.midware.media.DJIVideoProcessTimeTest;
import dji.midware.usb.P3.RecvBufferEvent;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamDataObserver;
import java.io.IOException;
import java.io.InputStream;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ThreadFactory;

public abstract class DJIStreamLocalSocket implements EventHandler, DJIServiceInterface {
    private static final String TAG;
    private RingBuffer lgT;
    private static final int lhD;
    private long lhG;
    private int lhH;
    protected volatile Timer liA;
    private int liB;
    protected VideoStreamSource liC;
    protected StreamDataObserver lib;
    protected static final int lit;
    protected final String liu;
    protected volatile LocalSocket liv;
    protected volatile InputStream liw;
    protected final byte[] lix;
    protected Thread liy;
    protected volatile boolean liz;
    protected final Object mLock;

    public DJIStreamLocalSocket(String s) {
        this.mLock = new Object();
        this.liv = null;
        this.liw = null;
        this.lix = new byte[0x4000];
        this.liy = null;
        this.liz = false;
        this.liA = null;
        this.liu = s;
        this.startTimers();
    }

    private void Kkkkkkkkkkk(byte[] arr_b, int v) {
        long v1;
        try {
            v1 = this.lgT.tryNext();
        }
        catch(InsufficientCapacityException insufficientCapacityException0) {
            v1 = -1L;
            goto label_13;
        }
        catch(Throwable throwable0) {
            v1 = -1L;
            goto label_25;
        }
        try {
            ((RecvBufferEvent)this.lgT.get(v1)).Kkkkkkk(arr_b, v);
            DJIVideoProcessTimeTest.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessPoint.DataRead, arr_b, 0);
            goto label_29;
        }
        catch(InsufficientCapacityException insufficientCapacityException0) {
            try {
            label_13:
                if(System.currentTimeMillis() - this.lhG > 1500L) {
                    this.lhG = System.currentTimeMillis();
                    insufficientCapacityException0.printStackTrace();
                    this.saveLog("stream socket put to buffer return -1!!!");
                    ++this.lhH;
                    if(this.lhH > 2) {
                        this.saveLog("send quit to myself");
                        Process.sendSignal(Process.myPid(), 3);
                        this.lhH = 0;
                    }
                }
                if(v1 == -1L) {
                    return;
                }
                goto label_30;
            }
            catch(Throwable throwable0) {
            }
        }
        catch(Throwable throwable0) {
        }
    label_25:
        if(v1 != -1L) {
            this.lgT.publish(v1);
            this.lhH = 0;
        }
        throw throwable0;
    label_29:
        if(v1 != -1L) {
        label_30:
            this.lgT.publish(v1);
            this.lhH = 0;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
    }

    static RingBuffer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIStreamLocalSocket dJIStreamLocalSocket0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIStreamLocalSocket dJIStreamLocalSocket0, byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecvBufferEvent recvBufferEvent0, long v, boolean z) {
    }

    protected void checkConneted() {
    }

    private void closeSocket() {
        if(this.liv == null) {
            return;
        }
        Object object0 = this.mLock;
        __monitor_enter(object0);
        if(this.liw != null) {
            try {
                this.liw.close();
                goto label_10;
            }
            catch(Exception unused_ex) {
                goto label_10;
            }
            catch(Throwable throwable0) {
            }
            try {
                this.liw = null;
                throw throwable0;
            label_10:
                this.liw = null;
            }
            catch(Throwable throwable1) {
                __monitor_exit(object0);
                throw throwable1;
            }
        }
        try {
            this.liv.shutdownInput();
            this.liv.close();
            goto label_18;
        }
        catch(Exception unused_ex) {
            goto label_18;
        }
        catch(Throwable throwable2) {
        }
        try {
            this.liv = null;
            throw throwable2;
        label_18:
            this.liv = null;
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            __monitor_exit(object0);
            throw throwable1;
        }
        this.onDisconnect();
    }

    protected void connect() {
        this.closeSocket();
        try {
            try {
                DJILog.e("DJIStreamLocalSocket", "start connect socket " + this.liu, new Object[0]);
                this.liv = new LocalSocket();
                LocalSocketAddress localSocketAddress0 = new LocalSocketAddress(this.liu, LocalSocketAddress.Namespace.RESERVED);
                this.liv.connect(localSocketAddress0);
                this.liv.setSoTimeout(5000);
                this.liw = this.liv.getInputStream();
                DJILog.e("DJIStreamLocalSocket", "end connect socket " + this.liu, new Object[0]);
                this.dGD();
                goto label_20;
            }
            catch(Exception unused_ex) {
            }
            this.closeSocket();
        }
        catch(Throwable throwable0) {
            goto label_17;
        }
        if(this.isConnected()) {
            this.onConnect();
            return;
        label_17:
            if(this.isConnected()) {
                this.onConnect();
            }
            throw throwable0;
        label_20:
            if(this.isConnected()) {
                this.onConnect();
            }
        }
    }

    protected void dGD() {
    }

    protected void dGI() {
    }

    private void dGJ() {
    }

    private Runnable dGK() {

        class dji.midware.sockets.pub.DJIStreamLocalSocket.2 implements Runnable {
            Disruptor khJ;
            ThreadFactory khL;
            final DJIStreamLocalSocket liD;

            dji.midware.sockets.pub.DJIStreamLocalSocket.2(DJIStreamLocalSocket dJIStreamLocalSocket0) {
            }

            private void dGx() {
            }

            @Override
            public void run() {
            }

            class dji.midware.sockets.pub.DJIStreamLocalSocket.2.1 implements ThreadFactory {
                final dji.midware.sockets.pub.DJIStreamLocalSocket.2 liE;

                dji.midware.sockets.pub.DJIStreamLocalSocket.2.1(dji.midware.sockets.pub.DJIStreamLocalSocket.2 dJIStreamLocalSocket$20) {
                }

                @Override
                public Thread newThread(Runnable runnable0) {
                }
            }

        }

    }

    private int dGL() throws IOException {
    }

    protected void dGM() {
    }

    protected void dGN() {
        if(this.lib != null) {
            VideoStreamSource usbAccessoryService$VideoStreamSource0 = this.getStreamSource();
            if(this.liC == usbAccessoryService$VideoStreamSource0) {
                return;
            }
        }
        this.lib = StreamDataObserver.getInstance(this.dzF(), this.getStreamSource());
        this.liC = this.getStreamSource();
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    protected ObservingPoint dzF() {
    }

    protected VideoStreamSource getStreamSource() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
        return this.isConnected();
    }

    @Override  // com.lmax.disruptor.EventHandler
    public void onEvent(Object object0, long v, boolean z) throws Exception {
    }

    protected abstract void parse(byte[] arg1, int arg2, int arg3);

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

    protected void saveLog(String s) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    protected void startTimers() {

        class dji.midware.sockets.pub.DJIStreamLocalSocket.1 extends TimerTask {
            final DJIStreamLocalSocket liD;

            dji.midware.sockets.pub.DJIStreamLocalSocket.1(DJIStreamLocalSocket dJIStreamLocalSocket0) {
            }

            @Override
            public void run() {
                this.liD.checkConneted();
            }
        }

    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }
}

