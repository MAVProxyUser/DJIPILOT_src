package dji.sdk.sdkmanager;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.SparseIntArray;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataCommonSetDate;
import dji.midware.interfaces.DJIDataCallBack;

public class DJIGlobalService {
    static class Instance {
        public static final DJIGlobalService INSTANCE;

        static {
        }
    }

    class SetTimerCallback implements DJIDataCallBack {
        private final int MAX_ERR_CNT;
        private final int SUCCESS_STATE;
        private DeviceType mDeviceType;
        private Handler mFailureHandler;
        private SparseIntArray mSetTimeRecorder;
        private int mSetterId;

        public SetTimerCallback(DJIGlobalService dJIGlobalService0, DeviceType deviceType0, int v, SparseIntArray sparseIntArray0, Handler handler0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
            SparseIntArray sparseIntArray0 = this.mSetTimeRecorder;
            if(sparseIntArray0 != null) {
                sparseIntArray0.put(this.mSetterId, -1);
            }
            DJILog.logWriteD("DJIGlobalService", "synchronize date success " + this.mDeviceType, "FirmwareUpgrade");
        }
    }

    private static final long DELAY_CONNECT_OK;
    private static final int MSG_ID_CONNECT_OK;
    private static final String TAG;
    private Handler handler;
    private SparseIntArray mSetTimeCntRecorder;

    static {
    }

    static void access$000(DJIGlobalService dJIGlobalService0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$100() {
    }

    private void connectCameraOK() {
    }

    public void destroy() {
    }

    public static DJIGlobalService getInstance() {
    }

    public void init() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    private void syncCommonSetTime(int v, DeviceType deviceType0, int v1) {
        if(this.mSetTimeCntRecorder.get(v) >= 0) {
            DJILog.logWriteD(DJIGlobalService.TAG, "syncCommonSetTime device=" + deviceType0 + " receiverId=" + v1, "FirmwareUpgrade");
            new DataCommonSetDate().Wwwwwwwwwwwwwwwwwwwwww(deviceType0).Lw(v1).start(new SetTimerCallback(this, deviceType0, v, this.mSetTimeCntRecorder, this.handler));
        }
    }

    class dji.sdk.sdkmanager.DJIGlobalService.1 implements Handler.Callback {
        dji.sdk.sdkmanager.DJIGlobalService.1(DJIGlobalService dJIGlobalService0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }


    class dji.sdk.sdkmanager.DJIGlobalService.2 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;

        static {
        }
    }

}

