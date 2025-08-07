package dji.midware.sockets.pub;

import dji.log.DJILogHelper;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.natives.UDT;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

public abstract class DJISwUdpSocket implements DJIServiceInterface {
    protected String TAG;
    protected ArrayList configList;
    protected IpPortConfig currentConfig;
    private volatile long sendCount;
    private ExecutorService sendThreadPool;

    public DJISwUdpSocket(ArrayList arrayList0) {
    }

    public abstract void LOGD(String arg1);

    public abstract void LOGE(String arg1);

    static long access$000(DJISwUdpSocket dJISwUdpSocket0) {
    }

    static long access$010(DJISwUdpSocket dJISwUdpSocket0) {
        long v = dJISwUdpSocket0.sendCount;
        dJISwUdpSocket0.sendCount = v - 1L;
        return v;
    }

    protected abstract void closeSocket();

    protected abstract void connect();

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {

        class dji.midware.sockets.pub.DJISwUdpSocket.1 implements Runnable {
            final DJISwUdpSocket liF;
            final SendPack lir;

            dji.midware.sockets.pub.DJISwUdpSocket.1(DJISwUdpSocket dJISwUdpSocket0, SendPack sendPack0) {
            }

            @Override
            public void run() {
                if((this.liF.isConnected()) && DJISwUdpSocket.access$000(this.liF) <= 5L) {
                    if(this.lir.getLength() > 13 && this.lir.buffer[9] == 1 && this.lir.buffer[10] == 2) {
                        UDT.SwUdpJoyStickSend(this.lir.buffer, 0, this.lir.getLength());
                    }
                    else {
                        UDT.SwUdpSend(this.lir.buffer, 0, this.lir.getLength());
                    }
                    DJISwUdpSocket.access$010(this.liF);
                    this.lir.kIt.dym();
                    return;
                }
                DJILogHelper.getInstance().LOGE(this.liF.TAG, "sendCount > 5");
                DJISwUdpSocket.access$010(this.liF);
                this.lir.kIt.dym();
            }
        }

    }

    protected abstract void startTimers();
}

