package dji.midware.usb.P3;

import android.content.Context;
import android.util.Log;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.util.save.StreamDataObserver;
import java.io.InputStream;
import java.io.OutputStream;

public class UsbAccessoryService implements DJIServiceInterface {
    public static class VideoBufferInfo {
        public byte[] buffer;
        public int length;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoStreamSource extends Enum {
        private static final VideoStreamSource[] $VALUES;
        public static final enum VideoStreamSource Camera;
        public static final enum VideoStreamSource Fpv;
        public static final enum VideoStreamSource SecondaryCamera;
        public static final enum VideoStreamSource Unknown;
        private int index;

        static {
        }

        private VideoStreamSource(String s, int v, int v1) {
        }

        public static VideoStreamSource find(int v) {
        }

        public int getIndex() {
        }

        public static VideoStreamSource valueOf(String s) {
        }

        public static VideoStreamSource[] values() {
        }
    }

    private final String TAG;
    private boolean isPauseService;
    private static final int jPL;
    private volatile InputStream lnl;
    private AoaRawDataReceiver loA;
    private VideoRawBufferReceiver loB;
    private VideoRawBufferReceiver loC;
    private OutputStream loD;
    private StreamDataObserver loE;
    private static final boolean loF;
    private AoaRawChannelHandler loG;
    private Object loH;
    private int loI;
    public static boolean loJ;
    private boolean loK;
    private VideoDataTransferor lob;
    private static UsbAccessoryService lox;
    public static boolean loy;
    private static DJIUsbAccessoryReceiver loz;

    static {
    }

    public static void Destroy() {
    }

    public void Uuuuuuuuuuu(byte[] arr_b) {
    }

    static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbAccessoryService usbAccessoryService0, InputStream inputStream0) {
    }

    static OutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbAccessoryService usbAccessoryService0, OutputStream outputStream0) {
    }

    public static void connect() {
    }

    public static void dGq() {
    }

    public static boolean dGs() {
    }

    public DJIPackManager dIC() {
        return this.loG.dHH();
    }

    public void dID() {
    }

    private void dIE() {
        this.print("recvBufferThread.start");
        this.loA.Kkkkkkkkkkkkkkkkkkkkkkkkkk(this.lnl);
    }

    public void dIF() {
    }

    public void dIG() {
        Object object0 = this.loH;
        synchronized(object0) {
            if(this.loB != null) {
                this.loB.dIM();
            }
            if(this.loC != null) {
                this.loC.dIM();
            }
            return;
        }
    }

    public UsbModel dIH() {
    }

    static DJIUsbAccessoryReceiver dII() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    public static void disconnect() {
    }

    public static UsbAccessoryService getInstance() {
        UsbAccessoryService usbAccessoryService0;
        Class class0 = UsbAccessoryService.class;
        synchronized(class0) {
            if(UsbAccessoryService.lox == null) {
                UsbAccessoryService.lox = new UsbAccessoryService();
            }
            usbAccessoryService0 = UsbAccessoryService.lox;
        }
        return usbAccessoryService0;
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
        return UsbAccessoryService.dGs();
    }

    protected boolean isInnerOrDebug() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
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

    private void print(String s) {
    }

    public static void registerAoaReceiver(Context context0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void resumeParseThread() {
        this.loK = false;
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
        this.loG.vd(true);
        Log.d(this.TAG, "accessory startStream");
    }

    public void startThreads() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }
}

