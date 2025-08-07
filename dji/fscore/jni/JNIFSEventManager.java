package dji.fscore.jni;

import android.content.Context;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataADSBGetPushUnlockInfo;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushNewUnlimitState;
import dji.midware.data.model.P3.DataFlycGetPushUnlimitState;
import dji.midware.data.model.P3.DataFlycPushForbidDataInfos;
import dji.midware.data.model.P3.DataOsdGetPushCommon.MotorStartFailedCause;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;
import dji.midware.util.ContextUtil;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import dji.publics.event.ExploreEvent;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class JNIFSEventManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JNIDeviceEvent extends Enum implements IJNICommonEnum {
        private static final JNIDeviceEvent[] $VALUES;
        public static final enum JNIDeviceEvent DeviceConnectedStateChange;
        public static final enum JNIDeviceEvent DeviceGEOSupportChange;
        public static final enum JNIDeviceEvent DeviceLicenseUnlockStateChange;
        public static final enum JNIDeviceEvent DeviceLocationChange;
        public static final enum JNIDeviceEvent DeviceMCProtocolVersionChange;
        public static final enum JNIDeviceEvent DeviceModeStateChange;
        public static final enum JNIDeviceEvent DeviceMotorOnStateChange;
        public static final enum JNIDeviceEvent DeviceRCModeStateChange;
        public static final enum JNIDeviceEvent DeviceSerialNumberChange;
        public static final enum JNIDeviceEvent DeviceSupportDynamicDBStateChange;
        public static final enum JNIDeviceEvent DeviceTFRDataTypeChange;
        public static final enum JNIDeviceEvent DeviceTakeOffFailedInFlyLimitZone;
        public static final enum JNIDeviceEvent DeviceUnlockAreaIdsStateChange;
        public static final enum JNIDeviceEvent DeviceUseDJIFlightDBStateChange;
        int mValue;

        static {
        }

        private JNIDeviceEvent(String s, int v, int v1) {
            super(s, v);
            this.mValue = -1;
            this.mValue = v1;
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static JNIDeviceEvent valueOf(String s) {
        }

        public static JNIDeviceEvent[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JNISystemEvent extends Enum implements IJNICommonEnum {
        private static final JNISystemEvent[] $VALUES;
        public static final enum JNISystemEvent AccountChanged;
        public static final enum JNISystemEvent CountryCodeChanged;
        public static final enum JNISystemEvent NetworkingChanged;
        public static final enum JNISystemEvent PhoneLocationChanged;
        public static final enum JNISystemEvent ProductChanged;
        int mValue;

        static {
            JNISystemEvent.NetworkingChanged = new JNISystemEvent("NetworkingChanged", 0, 0);
            JNISystemEvent.PhoneLocationChanged = new JNISystemEvent("PhoneLocationChanged", 1, 1);
            JNISystemEvent.AccountChanged = new JNISystemEvent("AccountChanged", 2, 2);
            JNISystemEvent.CountryCodeChanged = new JNISystemEvent("CountryCodeChanged", 3, 3);
            JNISystemEvent.ProductChanged = new JNISystemEvent("ProductChanged", 4, 4);
            JNISystemEvent.$VALUES = new JNISystemEvent[]{JNISystemEvent.NetworkingChanged, JNISystemEvent.PhoneLocationChanged, JNISystemEvent.AccountChanged, JNISystemEvent.CountryCodeChanged, JNISystemEvent.ProductChanged};
        }

        private JNISystemEvent(String s, int v, int v1) {
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static JNISystemEvent valueOf(String s) {
        }

        public static JNISystemEvent[] values() {
        }
    }

    static class LazyHolder {
        private static final JNIFSEventManager INSTANCE;

        static {
            LazyHolder.INSTANCE = new JNIFSEventManager(ContextUtil.getContext(), null);
        }

        static JNIFSEventManager access$100() {
        }
    }

    public interface OnDeviceRegisterListener {
        void onRegisterFinished(int arg1);
    }

    public interface OnDeviceUnregisterListener {
        void onUnregisterFinished(boolean arg1);
    }

    private static final DJILatLng DEFAULT_INVALID_COORD;
    private int TFRDataType;
    private MotorStartFailedCause curMotorStartFailedCause;
    private boolean isHas1860Db;
    private boolean isMotorUp;
    private boolean isSupportV3TFRUpdate;
    private Context mContext;
    private int mCurDeviceId;
    private String mCurFlycSn;
    private DJILatLng mCurUavLoc;

    static {
        JNIFSEventManager.DEFAULT_INVALID_COORD = new DJILatLng(0.0, 0.0);
    }

    private JNIFSEventManager(Context context0) {

        class dji.fscore.jni.JNIFSEventManager.1 implements Runnable {
            dji.fscore.jni.JNIFSEventManager.1() {
                JNIFSEventManager.this = jNIFSEventManager0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    JNIFSEventManager(Context context0, dji.fscore.jni.JNIFSEventManager.1 jNIFSEventManager$10) {
    }

    static boolean access$200(JNIFSEventManager jNIFSEventManager0) {
    }

    public DJILatLng getCurUavLoc() {
    }

    public int getCurrentDeviceId() {
        return this.mCurDeviceId;
    }

    public static JNIFSEventManager getInstance() {
    }

    private boolean isCurDeviceIdValid() {
    }

    private static native void native_pushFlyForbidStatus(int arg0, byte[] arg1, int arg2) {
    }

    private static native void native_pushWhiteListState(int arg0, byte[] arg1, int arg2) {
    }

    private static native int native_registerDevice() {
    }

    private static native void native_setUploadGPSAndUserIDEnabled(int arg0, boolean arg1) {
    }

    private static native void native_unregisterDevice(int arg0) {
    }

    private static native void native_updateDeviceState(JNIDeviceEvent arg0, int arg1) {
    }

    public static native void native_updateSystemState(JNISystemEvent arg0) {
    }

    private void onConnectLoseResetData() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
        JNIFSEventManager.native_updateSystemState(JNISystemEvent.CountryCodeChanged);
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataADSBGetPushUnlockInfo dataADSBGetPushUnlockInfo0) {
        if(!this.isCurDeviceIdValid()) {
            return;
        }
        if(dataADSBGetPushUnlockInfo0.isUnlockAreasChanged()) {
            JNIFSEventManager.native_updateDeviceState(JNIDeviceEvent.DeviceUnlockAreaIdsStateChange, this.mCurDeviceId);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
        boolean z = dataFlycGetPushForbidStatus0.has1860Db();
        if(z != this.isHas1860Db && (this.isCurDeviceIdValid())) {
            this.isHas1860Db = z;
            JNIFSEventManager.native_updateDeviceState(JNIDeviceEvent.DeviceUseDJIFlightDBStateChange, this.mCurDeviceId);
        }
        int v = dataFlycGetPushForbidStatus0.getTfrDataType();
        if(this.TFRDataType != v && (this.isCurDeviceIdValid())) {
            JNIFSEventManager.native_updateDeviceState(JNIDeviceEvent.DeviceTFRDataTypeChange, this.mCurDeviceId);
        }
        JNIFSEventManager.native_pushFlyForbidStatus(this.mCurDeviceId, dataFlycGetPushForbidStatus0.getRecData(), dataFlycGetPushForbidStatus0.getRecDataLen());
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushNewUnlimitState dataFlycGetPushNewUnlimitState0) {
        if(dataFlycGetPushNewUnlimitState0.getRecData() != null && dataFlycGetPushNewUnlimitState0.getRecDataLen() != 0) {
            byte[] arr_b = dataFlycGetPushNewUnlimitState0.getRecData();
            byte[] arr_b1 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            JNIFSEventManager.native_pushWhiteListState(this.mCurDeviceId, arr_b1, arr_b1.length);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushUnlimitState dataFlycGetPushUnlimitState0) {
        if(dataFlycGetPushUnlimitState0.getRecData() != null && dataFlycGetPushUnlimitState0.getRecDataLen() != 0) {
            byte[] arr_b = dataFlycGetPushUnlimitState0.getRecData();
            byte[] arr_b1 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            JNIFSEventManager.native_pushWhiteListState(this.mCurDeviceId, arr_b1, arr_b1.length);
        }
    }

    public void onEvent3BackgroundThread(DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {
    }

    public void onEventBackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEventBackgroundThread(ProductType productType0) {
    }

    public void onEventBackgroundThread(ExploreEvent exploreEvent0) {
    }

    public void onRcModeChanged(MODE dataRcSetMaster$MODE0) {
        if(this.mCurDeviceId == -1) {
            return;
        }
        JNIFSEventManager.native_updateDeviceState(JNIDeviceEvent.DeviceRCModeStateChange, this.mCurDeviceId);
    }

    public void setUploadGPSAndUserIDEnabled(boolean z) {
    }
}

