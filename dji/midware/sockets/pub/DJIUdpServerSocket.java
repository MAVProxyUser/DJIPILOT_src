package dji.midware.sockets.pub;

import android.net.wifi.WifiManager.MulticastLock;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.packages.P3.SendPack;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;

public abstract class DJIUdpServerSocket implements DJIServiceInterface {
    private static final String TAG;
    protected Timer liA;
    private static final boolean liG;
    protected final String liH;
    protected final int liI;
    protected final byte[] liJ;
    protected DatagramSocket liK;
    protected volatile DatagramPacket liL;
    protected final DatagramPacket liM;
    protected ExecutorService liN;
    protected WifiManager.MulticastLock liO;
    protected static final int lit;
    protected final byte[] lix;
    protected Thread liy;
    protected volatile boolean liz;

    static {
    }

    public DJIUdpServerSocket(String s, int v) {
    }

    static String access$000() {
    }

    protected void checkConneted() {
        if(ServiceManager.getContext() == null) {
            this.dGM();
            return;
        }
        if(DJIUSBWifiSwitchManager.getInstance().diI()) {
            this.dGM();
            return;
        }
        if(this.isConnected()) {
            return;
        }
        this.connect();
    }

    private void closeSocket() {
    }

    protected void connect() {
        this.closeSocket();
        try {
            try {
                this.liK = new DatagramSocket(this.liI);
                this.liK.setBroadcast(true);
                this.liK.setReuseAddress(true);
                this.liK.setSoTimeout(5000);
            }
            catch(Exception unused_ex) {
                this.closeSocket();
                if(!this.isConnected()) {
                    return;
                }
                goto label_17;
            label_11:
                if(this.isConnected()) {
                    this.onConnect();
                    this.dGD();
                    this.dGQ();
                }
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_11;
        }
        if(this.isConnected()) {
        label_17:
            this.onConnect();
            this.dGD();
            this.dGQ();
        }
    }

    protected void dGD() {
        this.dGJ();
        this.liL = new DatagramPacket(new byte[0x19000], 0, 0x19000);
        this.liy = new Thread(this.dGK(), "UdpServer");
        this.liy.setPriority(9);
        this.liy.start();
        this.liz = true;
    }

    protected void dGI() {
    }

    private void dGJ() {
        this.liz = false;
        this.liL = null;
    }

    private Runnable dGK() {

        class dji.midware.sockets.pub.DJIUdpServerSocket.3 implements Runnable {
            final DJIUdpServerSocket liP;

            dji.midware.sockets.pub.DJIUdpServerSocket.3(DJIUdpServerSocket dJIUdpServerSocket0) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void dGM() {
    }

    protected void dGO() {
    }

    protected void dGP() {
    }

    protected void dGQ() {
    }

    private void dGR() {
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

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void sendmessage(SendPack sendPack0) {

        class dji.midware.sockets.pub.DJIUdpServerSocket.1 implements Runnable {
            final DJIUdpServerSocket liP;
            final SendPack lir;

            dji.midware.sockets.pub.DJIUdpServerSocket.1(SendPack sendPack0) {
                DJIUdpServerSocket.this = dJIUdpServerSocket0;
                this.lir = sendPack0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    protected void startTimers() {

        class dji.midware.sockets.pub.DJIUdpServerSocket.2 extends TimerTask {
            final DJIUdpServerSocket liP;

            dji.midware.sockets.pub.DJIUdpServerSocket.2() {
                DJIUdpServerSocket.this = dJIUdpServerSocket0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }
}

