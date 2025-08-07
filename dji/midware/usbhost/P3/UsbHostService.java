package dji.midware.usbhost.P3;

import android.content.Context;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.util.Log;
import dji.log.DJILogHelper;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.parser.plugins.DJIPluginLBChanneParser;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class UsbHostService implements DJIServiceInterface {
    class ParseVideoRunnable implements Runnable {
        public static final String TAG;
        private int loS;
        private long loT;
        private long loU;
        private long loV;
        final UsbHostService lpy;

        private ParseVideoRunnable(UsbHostService usbHostService0) {
        }

        @Override
        public void run() {
        }
    }

    class RecvVodRunnable implements Runnable {
        final UsbHostService lpy;

        private RecvVodRunnable() {
        }

        RecvVodRunnable(dji.midware.usbhost.P3.UsbHostService.1 usbHostService$10) {
        }

        @Override
        public void run() {
        }
    }

    private final boolean IS_PRINT_RATE;
    private final String TAG;
    private byte[] boxbuffer;
    private int count;
    private boolean dataMode;
    private FileOutputStream fileOutputStream;
    private int getVideoIndex;
    private boolean isPauseRecvThread;
    private boolean isPauseService;
    private final boolean isSaveVideoToFile;
    private boolean isStartStream;
    private long lastT;
    private UsbEndpoint lpn;
    private UsbEndpoint lpo;
    private UsbEndpoint lpp;
    private static UsbHostService lpr;
    private DJIUsbReceiver lps;
    private UsbDeviceConnection lpt;
    private Thread lpu;
    private Thread lpv;
    private Thread lpw;
    private DJIPluginLBChanneParser lpx;
    private boolean mOsdRun;
    private boolean mParseRun;
    private boolean mParseVideoRun;
    private boolean mVodRun;
    private byte[] osdbuffer;
    private DJIPackManager packManager;
    private Thread parseVideoThread;
    private static final String saveVideoPath;
    private int setVideoIndex;
    private ArrayList videoList;
    private ArrayList videoSizeList;

    static {
    }

    public static void Destroy() {
    }

    public void Ss(Context context0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
        return usbHostService0.setVideoIndex;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static UsbDeviceConnection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static UsbEndpoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
        return usbHostService0.mVodRun;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0, boolean z) {
    }

    static DJIUsbReceiver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0) {
    }

    static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0, Thread thread0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UsbHostService usbHostService0, boolean z) {
    }

    public void cY(Context context0) {
        context0.getApplicationContext().unregisterReceiver(this.lps);
        DJIUsbReceiver dJIUsbReceiver0 = this.lps;
        if(dJIUsbReceiver0 != null) {
            dJIUsbReceiver0.destroy();
            this.lps = null;
        }
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    public static UsbHostService getInstance() {
    }

    private long getTickCount() {
    }

    public void handleNewMethod(byte[] arr_b, int v, int v1) {
    }

    private void handleOldMethod(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
        return this.lps.dHZ();
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
        return this.isConnected();
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isRemoteOK() {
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
        DJILogHelper.getInstance().LOGE(this.TAG, s, false, false);
    }

    private void printRate(int v) {
    }

    private void printUI(String s) {
    }

    private void putVideoBuffer(byte[] arr_b, int v) {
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

    private void startRecvVodThread() {
        if(this.lpu == null) {
            this.lpu = new Thread(new RecvVodRunnable(this, null), "startRecvVodThread");
            this.lpu.start();
            this.print("recvVodThread.start");
        }
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    protected void startThreads() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
        this.isStartStream = false;
        Log.d("", "usb host stopStream");
        this.mVodRun = false;
        this.lpu = null;
    }
}

