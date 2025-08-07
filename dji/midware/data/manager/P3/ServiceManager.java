package dji.midware.data.manager.P3;

import android.content.Context;
import dji.logic.utils.DJICameraSupportUtil;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.model.P3.DataCameraGetMode.MODE;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.data.queue.P3.Queue;
import dji.midware.media.DJIAudioDecoder;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.natives.FPVController;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.midware.util.save.StreamDataLogHelper;
import dji.midware.util.save.VideoFrameObserver;
import dji.publics.DJIObject.DJICrashHandler.DJICrashEvent;

public class ServiceManager implements DJIServiceInterface {
    private static final int SCAN_DURATION;
    protected String TAG;
    private static Context context;
    private boolean dataMode;
    private static volatile boolean iVi;
    private boolean isFpvNeedRawData;
    private boolean isNeedPacked;
    private boolean isNeedRawData;
    private boolean isSupportOnlyForBluetoothDevice;
    private static ServiceManager khi;
    private DJIServiceInterface khj;
    private DJIVideoDecoder khk;
    private DJIVideoDecoder khl;
    private DJIVideoDecoder khm;
    private DJIAudioDecoder khn;
    private boolean kho;
    private boolean khp;
    private boolean khq;
    private MODE khr;
    private StreamDataLogHelper khs;
    private boolean kht;
    private int khu;
    private int khv;
    private boolean khw;
    private boolean khx;

    static {
    }

    public ServiceManager() {
        this.TAG = this.getClass().getSimpleName();
        this.khj = null;
        this.kho = false;
        this.dataMode = false;
        this.isNeedPacked = true;
        this.isNeedRawData = false;
        this.isFpvNeedRawData = false;
        this.khp = false;
        this.isSupportOnlyForBluetoothDevice = false;
        this.khq = false;
        this.kht = false;
        this.khw = false;
        this.khx = false;
        ServiceManager.iVi = true;
    }

    public static void Destroy() {
        ServiceManager serviceManager0 = ServiceManager.khi;
        if(serviceManager0 != null) {
            serviceManager0.destroy();
        }
    }

    public Queue IL(int v) {
    }

    public void IO(int v) {
    }

    public void IP(int v) {
        if(this.dpM() == null) {
            return;
        }
        if(DJICameraSupportUtil.Wwwwwwwww(DataCameraGetPushStateInfo.getInstance().getCameraType(v))) {
            MODE dataCameraGetMode$MODE0 = DataCameraGetPushStateInfo.getInstance().getMode(v);
            if(dataCameraGetMode$MODE0 == MODE.TAKEPHOTO || dataCameraGetMode$MODE0 == MODE.RECORD) {
                float f = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceManager.getContext(), "key_peaking_focus_threshold", 0.0f);
                if((((double)Math.abs(f - 0.0f)) < 0.001)) {
                    this.dpM().setPeakFocusEnable(false);
                    return;
                }
                this.dpM().setPeakFocusEnable(true);
                this.dpM().setPeakFocusThreshold(f);
                return;
            }
            this.dpM().setPeakFocusEnable(false, true);
            return;
        }
        this.dpM().setPeakFocusEnable(false);
    }

    public void IQ(int v) {
    }

    public void LOGD(String s) {
    }

    public void LOGE(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoder dJIVideoDecoder0) {
    }

    public Queue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdSet cmdSet0) {
        return DJIQueueManager.getInstance().IL(cmdSet0.value());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoder dJIVideoDecoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIServiceInterface dJIServiceInterface0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioDecoder dJIAudioDecoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoder dJIVideoDecoder0) {
        this.khk = dJIVideoDecoder0;
        FPVController.native_setCallObject(dJIVideoDecoder0);
        if(this.khs == null) {
            this.khs = new StreamDataLogHelper();
        }
        if(dJIVideoDecoder0 != null) {
            this.khs.start();
            return;
        }
        this.khs.stop();
        VideoFrameObserver.getInstance().bTS();
    }

    public static void createInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void destroy() {
    }

    public void dpI() {
    }

    private void dpJ() {
        FPVController.native_startParseThread();
    }

    private void dpK() {
    }

    public void dpL() {
    }

    public DJIVideoDecoder dpM() {
    }

    public DJIVideoDecoder dpN() {
    }

    public DJIVideoDecoder dpO() {
    }

    public boolean dpP() {
    }

    public boolean dpQ() {
    }

    public DJIAudioDecoder dpR() {
    }

    public boolean dpS() {
    }

    public boolean dpT() {
        return this.kht;
    }

    public boolean dpU() {
    }

    public boolean dpV() {
    }

    public boolean dpW() {
    }

    public void eX(Object object0) {
    }

    public static Context getContext() {
        return ServiceManager.context;
    }

    public static ServiceManager getInstance() {
        if(ServiceManager.khi == null) {
            ServiceManager.createInstance();
        }
        return ServiceManager.khi;
    }

    public void init() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean isAlive() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public boolean isConnected() {
    }

    public boolean isDecoderOK() {
    }

    public boolean isHasVideoData() {
    }

    public boolean isNeedRawData() {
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

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public void onEvent3BackgroundThread(DJICrashEvent dJICrashHandler$DJICrashEvent0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseParseThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseRecvThread() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void pauseService(boolean z) {
        DJIServiceInterface dJIServiceInterface0 = this.khj;
        if(dJIServiceInterface0 != null) {
            dJIServiceInterface0.pauseService(z);
        }
    }

    public void qP(boolean z) {
    }

    public void qQ(boolean z) {
    }

    public void qR(boolean z) {
        this.isNeedRawData = z;
        FPVController.native_setIsNeedRawData(z);
    }

    public void qS(boolean z) {
    }

    public void qT(boolean z) {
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

    public static void setContext(Context context0) {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void setDataMode(boolean z) {
    }

    public void setSupportOnlyForBluetoothDevice(boolean z) {
    }

    public void start() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void startStream() {
    }

    @Override  // dji.midware.data.manager.P3.DJIServiceInterface
    public void stopStream() {
    }

    class dji.midware.data.manager.P3.ServiceManager.1 {
        static final int[] khy;

        static {
        }
    }

}

