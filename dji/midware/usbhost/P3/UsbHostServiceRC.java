package dji.midware.usbhost.P3;

import dji.midware.data.config.Dpad.DpadProductType;
import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.midware.data.manager.P3.DJIArPackManager;
import dji.midware.data.manager.P3.DJIFlightLogPackManager;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.DJIServiceInterface;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.media.DJIVideoDataRecver;
import dji.midware.media.DJIVideoUtil.ExtraMemInvokePoint;
import dji.midware.media.DJIVideoUtil;
import dji.midware.natives.FPVController;
import dji.midware.parser.plugins.DJIPluginLBChanneParser.DJILBChannelID;
import dji.midware.util.save.StreamDataObserver.ObservingContext;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamDataObserver;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class UsbHostServiceRC implements DJIServiceInterface {
    class ParseVideoRunnable implements Runnable {
        public static final String TAG;
        private int loS;
        private long loT;
        private long loU;
        private long loV;
        final UsbHostServiceRC lpz;

        private ParseVideoRunnable(UsbHostServiceRC usbHostServiceRC0) {
        }

        @Override
        public void run() {
        }
    }

    class RecvVodRunnable implements Runnable {
        final UsbHostServiceRC lpz;

        private RecvVodRunnable(UsbHostServiceRC usbHostServiceRC0) {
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
    static boolean firstRecv;
    private int getVideoIndex;
    private static UsbHostServiceRC instance;
    private boolean isPauseRecvThread;
    private boolean isPauseService;
    private boolean isPaused;
    private final boolean isSaveVideoToFile;
    private boolean isStartStream;
    private long lastT;
    private boolean mOsdRun;
    private boolean mParseRun;
    private boolean mParseVideoRun;
    private boolean mVodRun;
    private boolean m_cmd_serial;
    private StreamDataObserver needPackObserver;
    private byte[] osdbuffer;
    private DJIPackManager packManager;
    private Thread parseVideoThread;
    private static final String saveVideoPath;
    private int setVideoIndex;
    private ArrayList videoList;
    private DJIVideoPackManager videoPackManager;
    private ArrayList videoSizeList;

    static {
    }

    public static void Destroy() {
    }

    public static void Pause() {
    }

    static void access$000(UsbHostServiceRC usbHostServiceRC0, String s) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    public static UsbHostServiceRC getInstance() {
        UsbHostServiceRC usbHostServiceRC0;
        Class class0 = UsbHostServiceRC.class;
        synchronized(class0) {
            if(UsbHostServiceRC.instance == null) {
                UsbHostServiceRC.instance = new UsbHostServiceRC();
            }
            usbHostServiceRC0 = UsbHostServiceRC.instance;
        }
        return usbHostServiceRC0;
    }

    private long getTickCount() {
    }

    public void handleNewMethod(byte[] arr_b, int v, int v1) {
    }

    private void handleOldMethod(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isOK() {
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

    public void onSerialRecv(byte[] arr_b, int v) {
    }

    public void onVideoRecv(byte[] arr_b, int v) {
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8) {
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9) {
        if(this.isPaused) {
            return;
        }
        boolean z = false;
        if(UsbHostServiceRC.firstRecv) {
            UsbHostServiceRC.firstRecv = false;
            this.onConnect();
        }
        if(v9 != DJILBChannelID.LiveView.value() && v9 != DJILBChannelID.ThirdLiveViewZ30.value() && v9 != DJILBChannelID.FourthLiveViewXT.value()) {
            if(v9 == DJILBChannelID.FileDownload.value()) {
                this.printRate(v);
                this.videoPackManager.parse(arr_b, 0, v);
                return;
            }
            if(v9 == DJILBChannelID.ARPush.value()) {
                DJIArPackManager.getInstance().parse(arr_b, 0, v);
                return;
            }
            if(v9 == DJILBChannelID.FlightLog.value()) {
                DJIFlightLogPackManager.getInstance().parse(arr_b, 0, v);
                return;
            }
        }
        else {
            if(DpadProductType.Pomato == DpadProductManager.getInstance().doW()) {
                DJIVideoDataRecver dJIVideoDataRecver0 = DJIVideoDataRecver.getInstance();
                if(v2 != 0) {
                    z = true;
                }
                dJIVideoDataRecver0.onVideoRecv(arr_b, v, v1, z, v3, v4, v5, v6, v7, v8, false);
                return;
            }
            this.transferVideoData(arr_b, v);
        }
    }

    private void pause() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseService(boolean z) {
        if(this.isPauseService == z) {
            return;
        }
        this.isPauseService = z;
        if(this.isPauseService) {
            DJIPackManager.getInstance().dpj();
            return;
        }
        DJIPackManager.getInstance().dpk();
    }

    private void print(String s) {
    }

    private void printRate(int v) {
    }

    private void printUI(String s) {
    }

    private void putVideoBuffer(byte[] arr_b, int v) {
    }

    public void resume() {
        this.isPaused = false;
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

    public void start() {
    }

    private void startRecvVodThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    protected void startThreads() {
    }

    public void stop() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }

    private void transferVideoData(byte[] arr_b, int v) {
        if(!ServiceManager.getInstance().isNeedRawData() && ServiceManager.getInstance().dpM() == null || !ServiceManager.getInstance().isRemoteOK()) {
            return;
        }
        if(ServiceManager.getInstance().dpU()) {
            if(this.needPackObserver == null) {
                this.needPackObserver = StreamDataObserver.getInstance(ObservingPoint.AoaGetBody);
            }
            this.needPackObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.ByteRate, ((long)v));
            if(ServiceManager.getInstance().isNeedRawData()) {
                DJIVideoDataRecver.getInstance().onVideoRecv(arr_b, v, true);
                return;
            }
            FPVController.native_transferVideoData(DJIVideoUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtraMemInvokePoint.UsbHostRC, arr_b, 0, v), v);
            return;
        }
        if(ServiceManager.getInstance().dpM() != null) {
            DJIVideoDataRecver.getInstance().onVideoRecv(arr_b, v, true);
        }
    }
}

