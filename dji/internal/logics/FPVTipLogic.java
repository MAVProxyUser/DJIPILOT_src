package dji.internal.logics;

import android.os.Handler;
import dji.common.util.HistoryInfo;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.manager.P3.DJIVideoEvent;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.Data2100GetPushCheckStatus;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataFlycGetPushCheckStatus;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushRTKLocationData;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataGimbalGetPushCheckStatus;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.data.model.P3.DataOsdGetPushSignalQuality;
import dji.midware.data.model.P3.DataRcGetPushBatteryInfo;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.data.model.P3.DataWifiGetPushSignal;
import dji.midware.interfaces.CmdIdInterface;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BytesUtil;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.rx.Subscription;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FPVTipLogic implements DJIParamAccessListener {
    public static final class FPVTipEvent {
        private final Message message;

        public FPVTipEvent(Message message0) {
            this.message = message0;
        }

        public Message getMessage() {
        }
    }

    static final class HOLDER {
        private static FPVTipLogic instance;

        static {
            HOLDER.instance = new FPVTipLogic(null);
        }

        static FPVTipLogic access$100() {
        }
    }

    static final class TipHandler extends Handler {
        private FPVTipLogic logic;

        TipHandler(FPVTipLogic fPVTipLogic0) {
        }

        void destroy() {
        }

        @Override  // android.os.Handler
        public void handleMessage(android.os.Message message0) {
        }
    }

    private static final int ARG_UPDATE_2100_CHECKSTATUS;
    private static final int ARG_UPDATE_ALL;
    private static final int ARG_UPDATE_BATTERY_COMMON;
    private static final int ARG_UPDATE_BATTERY_DYNAMIC_DATA;
    private static final int ARG_UPDATE_CAMERA_STATEINFO;
    private static final int ARG_UPDATE_FLYC_CHECKSTATUS;
    private static final int ARG_UPDATE_GIMBAL_CHECKSTATUS;
    private static final int ARG_UPDATE_GIMBAL_PARAM;
    private static final int ARG_UPDATE_NFZ_STATUS;
    private static final int ARG_UPDATE_NONE;
    private static final int ARG_UPDATE_OSD_CHLSTATUS;
    private static final int ARG_UPDATE_OSD_COMMON;
    private static final int ARG_UPDATE_OSD_HOME;
    private static final int ARG_UPDATE_OSD_SIGNAL;
    private static final int ARG_UPDATE_RC_BATTERYINFO;
    private static final int ARG_UPDATE_RC_CHECKSTATUS;
    private static final int ARG_UPDATE_SMART_BATTERY;
    private static final int ARG_UPDATE_WIFI_ELEC_SIGNAL;
    private static final int ARG_UPDATE_WIFI_SIGNAL;
    private static final long DELAY_UPDATE;
    private static final long DELAY_UPDATE_PARAMS;
    private static final long FLAG_ATTI_STATE;
    private static final long FLAG_ATTI_STATE_IN_THE_AIR;
    private static final long FLAG_BACK_VISION_CALI;
    private static final long FLAG_BAROMETER_DEAD;
    private static final long FLAG_BATTERY_BROKEN;
    private static final long FLAG_BATTERY_CONN_EXCEPTION;
    private static final long FLAG_BATTERY_EXCEPTION;
    private static final long FLAG_BATTERY_LOW_TEMP;
    private static final long FLAG_BATTERY_OVER_CURRENT;
    private static final long FLAG_BATTERY_OVER_TEMP;
    private static final long FLAG_BATTERY_SELF_RELEASE;
    private static final long FLAG_CAMERA_ENCRYPT_ERROR;
    private static final long FLAG_CANT_TAKEOFF;
    private static final long FLAG_CANT_TAKEOFF_NOVICE;
    private static final long FLAG_CHLSTATUS_POOR;
    private static final long FLAG_COMPASS_DISTURB;
    private static final long FLAG_COMPASS_ERROR;
    private static final long FLAG_DEVICE_LOCK;
    private static final long FLAG_DISCONNECT;
    private static final long FLAG_DOWN_VISION_CALI;
    private static final long FLAG_ESC_ERROR;
    private static final long FLAG_ESC_ERROR_SKY;
    private static final long FLAG_FAILSAFE;
    private static final long FLAG_FAILSAFE_GOHOME;
    private static final long FLAG_FRONT_VISION_CALI;
    private static final long FLAG_GALE_WARNING;
    private static final long FLAG_GIMBAL_END_POINT_OVERLOAD;
    private static final long FLAG_GIMBAL_END_POINT_STUCK;
    private static final long FLAG_GIMBAL_STUCK;
    private static final long FLAG_GIMBAL_VIBRATION;
    private static final long FLAG_GOHOME;
    private static final long FLAG_GOHOME_FAILED;
    private static final long FLAG_HD_ERROR;
    private static final long FLAG_IMU_CALI;
    private static final long FLAG_IMU_COMPASS_ERROR;
    private static final long FLAG_IMU_ERROR;
    private static final long FLAG_IMU_HEATING;
    private static final long FLAG_IMU_INITIALIZING;
    private static final long FLAG_IN_NFZ_MAX_HEIGHT;
    private static final long FLAG_LOW_POWER;
    private static final long FLAG_LOW_POWER_GOHOME;
    private static final long FLAG_LOW_RADIO_SIGNAL;
    private static final long FLAG_LOW_RC_POWER;
    private static final long FLAG_LOW_RC_SIGNAL;
    private static final long FLAG_LOW_VOLTAGE;
    private static final long FLAG_MC_DATA_ERROR;
    private static final long FLAG_MOTOR_STOP_LANDING_IN_AIR;
    private static final long FLAG_MOTOR_STOP_LANDING_MODE;
    private static final long FLAG_NEED_UPDATE;
    private static final long FLAG_NON_GPS;
    private static final long FLAG_NON_GPS_IN_THE_AIR;
    private static final long FLAG_NORMAL;
    private static final long FLAG_NORMAL_IN_THE_AIR;
    private static final long FLAG_NOT_ENOUGH_FORCE;
    private static final long FLAG_NO_VIDEO_SIGNAL;
    private static final long FLAG_RADIO_SIGNAL_DISTURB;
    private static final long FLAG_RC_SIGNAL_DISTURB;
    private static final long FLAG_REMOTE_DISCONNECT;
    private static final long FLAG_SENSOR_ERROR;
    private static final long FLAG_SERIOUS_LOW_POWER;
    private static final long FLAG_SERIOUS_LOW_POWER_LANDING;
    private static final long FLAG_SERIOUS_LOW_VOLTAGE;
    private static final long FLAG_SERIOUS_LOW_VOLTAGE_LANDING;
    private static final long FLAG_SMART_LOW_POWER;
    private static final long FLAG_SMART_LOW_POWER_LANDING;
    private static final long FLAG_USB_MODE;
    private static final long FLAG_VISION_ERROR;
    private static final long INIT_STATUS;
    private static final int INVALID;
    private static final int MAX_VALID_HEIGHT;
    private static final int MSG_ID_COMPASS_DISTURB;
    private static final int MSG_ID_COMPASS_ERROR;
    private static final int MSG_ID_LOWPOWER_GOHOME;
    private static final int MSG_ID_POWER_ENOUGH;
    private static final int MSG_ID_UPDATE;
    private static final int MSG_ID_UPDATE_PARAMS;
    private static final int MSG_ID_UPDATE_STATUS;
    private static final int POSITION_FLAG_NORMAL;
    private static final int POSITION_FLAG_NORMAL_IN_THE_AIR;
    private String[] SENSORS_PARAMS;
    private HistoryInfo batteryHistory;
    private static DJISDKCacheKey batteryPercentKey1;
    private static DJISDKCacheKey batteryPercentKey2;
    private static DJISDKCacheKey fcsnKey;
    private volatile long flagStatus;
    private volatile long flagStatusExtra;
    private long lastCompassDisturbTime;
    private boolean mRTKHealthy;
    private int maxHeight;
    private final DataFlycGetParams paramGetter;
    private Message previousMessage;
    private static Message[] resDatas;
    private static Message[] resDatasExtra;
    static SimpleDateFormat sdf;
    private volatile Subscription subscriptionData2100CheckStatus;
    private TipHandler tipHandler;
    private volatile int updateFlag;

    static {
    }

    private FPVTipLogic() {
        this.paramGetter = new DataFlycGetParams();
        this.SENSORS_PARAMS = new String[]{"g_status.topology_verify.user_interface.imu_status_0", "g_status.topology_verify.user_interface.mag_status_0"};
        this.mRTKHealthy = false;
        this.maxHeight = 0;
        this.flagStatus = 19L;
        this.flagStatusExtra = 0L;
        this.updateFlag = 0;
        this.batteryHistory = new HistoryInfo();
        this.lastCompassDisturbTime = 0L;
        this.tipHandler = null;
    }

    FPVTipLogic(dji.internal.logics.FPVTipLogic.1 fPVTipLogic$10) {
    }

    static TipHandler access$200(FPVTipLogic fPVTipLogic0) {
    }

    static void access$300(FPVTipLogic fPVTipLogic0, boolean z) {
        fPVTipLogic0.update(z);
    }

    static void access$400(FPVTipLogic fPVTipLogic0) {
    }

    static void access$500(FPVTipLogic fPVTipLogic0) {
    }

    static void access$600(FPVTipLogic fPVTipLogic0) {
    }

    static void access$700(FPVTipLogic fPVTipLogic0) {
    }

    private void cameraConnect() {
    }

    private void cameraDisconnect() {
    }

    private static boolean checkIsLandingMode(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
    }

    private static long checkPos(long v) {
        return v & -17L & 0xFFFFFFFFFFFFFF7FL;
    }

    public void connect() {
    }

    public void destroy() {
    }

    public void disconnect() {
    }

    private static String getBatteryPercent() {
    }

    private static String getCmdIdName(CmdSet cmdSet0, int v) {
        if(cmdSet0 == null) {
            return null;
        }
        if(cmdSet0.cmdIdClass() == null) {
            return null;
        }
        CmdIdInterface cmdIdInterface0 = cmdSet0.cmdIdClass().IB(v);
        return cmdIdInterface0 == null ? null : cmdIdInterface0.toString();
    }

    private static String getFlightControllerSN() {
    }

    public static FPVTipLogic getInstance() {
        return HOLDER.access$100();
    }

    private String getLimitMaxHeightTitle() {
    }

    private static String getPlatformName() {
    }

    private static int getPos(long v) {
    }

    private static int getPosExtra(long v) {
    }

    private String getString(int v) {
    }

    private void handleCompassError() {
    }

    private void handleDataPush(int v) {
    }

    private void handlePowerEnough() {
    }

    private static boolean hasFlag(long v, long v1) {
    }

    public void init() {
    }

    private void initRes() {
    }

    private static boolean isFlying() {
    }

    public void lambda$init$0$FPVTipLogic(Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJIVideoEvent dJIVideoEvent0) {
        long v = this.flagStatus;
        switch(dji.internal.logics.FPVTipLogic.2.$SwitchMap$dji$midware$data$manager$P3$DJIVideoEvent[dJIVideoEvent0.ordinal()]) {
            case 1: {
                FPVTipLogic.saveLog(16L, null);
                v |= 16L;
                break;
            }
            case 2: {
                v &= -17L;
            }
        }
        if(this.flagStatus != v) {
            this.flagStatus = v;
            this.updateMessage();
        }
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public void onEvent3BackgroundThread(DataCenterGetPushBatteryCommon dataCenterGetPushBatteryCommon0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushCheckStatus dataFlycGetPushCheckStatus0) {
        if(DataOsdGetPushCommon.getInstance().getFlycVersion() >= 4) {
            this.handleDataPush(8);
        }
    }

    public void onEvent3BackgroundThread(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushCheckStatus dataGimbalGetPushCheckStatus0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
        this.handleDataPush(0x2000);
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushBatteryInfo dataRcGetPushBatteryInfo0) {
    }

    public void onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
    }

    public void onEvent3BackgroundThread(DataWifiGetPushSignal dataWifiGetPushSignal0) {
    }

    public void onEvent3MainThread(DataCameraEvent dataCameraEvent0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void resetStatus() {
        if(ServiceManager.getInstance().isConnected()) {
            this.connect();
        }
        else {
            this.disconnect();
        }
        if(ServiceManager.getInstance().isRemoteOK()) {
            this.cameraConnect();
            return;
        }
        this.cameraDisconnect();
    }

    protected static void saveLog(long v, DataBase dataBase0) {
        String s = FPVTipLogic.sdf.format(new Date());
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        if(FPVTipLogic.resDatas != null) {
            int v1 = FPVTipLogic.getPos(v);
            if(v1 == -1) {
                return;
            }
            stringBuilder0.append(", [tip:");
            stringBuilder0.append(FPVTipLogic.resDatas[v1].getTitle());
            stringBuilder0.append("]");
        }
        if(DataOsdGetPushHome.getInstance().isGetted()) {
            stringBuilder0.append(", logIndex=");
            stringBuilder0.append(DataOsdGetPushHome.getInstance().getFlycLogIndex());
        }
        else {
            DJILog.logWriteD("FPVTipLogic", "DataOsdGetPushHome not got.", "FPVTipLogic");
        }
        if(dataBase0 != null) {
            if(dataBase0.getPack() != null) {
                stringBuilder0.append(", [header:");
                stringBuilder0.append("senderType=");
                stringBuilder0.append(Integer.toHexString(dataBase0.getPack().senderType));
                stringBuilder0.append("(");
                stringBuilder0.append(DeviceType.find(dataBase0.getPack().senderType));
                stringBuilder0.append(")");
                stringBuilder0.append(" ");
                stringBuilder0.append("senderId=");
                stringBuilder0.append(Integer.toHexString(dataBase0.getPack().senderId));
                stringBuilder0.append(" ");
                stringBuilder0.append("cmdSet=");
                stringBuilder0.append(Integer.toHexString(dataBase0.getPack().cmdSet));
                CmdSet cmdSet0 = CmdSet.find(dataBase0.getPack().cmdSet);
                stringBuilder0.append("(");
                stringBuilder0.append(cmdSet0);
                stringBuilder0.append(")");
                stringBuilder0.append(" ");
                stringBuilder0.append("cmdType=");
                stringBuilder0.append(dataBase0.getPack().cmdType);
                stringBuilder0.append(" ");
                stringBuilder0.append("cmdId=");
                stringBuilder0.append(Integer.toHexString(dataBase0.getPack().cmdId));
                stringBuilder0.append("(");
                stringBuilder0.append(FPVTipLogic.getCmdIdName(cmdSet0, dataBase0.getPack().cmdId));
                stringBuilder0.append(")");
                stringBuilder0.append("]");
            }
            stringBuilder0.append(", [Platform:");
            stringBuilder0.append(FPVTipLogic.getPlatformName());
            stringBuilder0.append(", sn: ");
            stringBuilder0.append(FPVTipLogic.getFlightControllerSN());
            stringBuilder0.append(", battery: ");
            stringBuilder0.append(FPVTipLogic.getBatteryPercent());
            stringBuilder0.append("]\n");
            if(dataBase0.getRecData() != null) {
                stringBuilder0.append("[data:");
                stringBuilder0.append(BytesUtil.Kkkkkkkkkkkkkkkkkkkk(dataBase0.getRecData()));
                stringBuilder0.append("]\n");
            }
        }
        DJILog.logWriteD("FPVTipLogic", stringBuilder0.toString(), "FPVTipLogic");
    }

    private void update(boolean z) {
    }

    private void update2100CheckStatus() {
    }

    private void updateBatteryCommon() {
    }

    private void updateBatteryDynamicData() {
    }

    private void updateCameraStateInfo() {
    }

    private static long updateESCStatus(DataOsdGetPushCommon dataOsdGetPushCommon0, long v) {
    }

    private void updateFlycCheckStatus() {
    }

    private void updateFlycSmartBattery() {
    }

    private void updateGimbalCheckStatus() {
        DataGimbalGetPushCheckStatus dataGimbalGetPushCheckStatus0 = DataGimbalGetPushCheckStatus.getInstance();
        if(!dataGimbalGetPushCheckStatus0.isGetted()) {
            return;
        }
        if(dataGimbalGetPushCheckStatus0.getVibrateStatus()) {
            this.flagStatus |= 0x80000000000000L;
            FPVTipLogic.saveLog(0x80000000000000L, dataGimbalGetPushCheckStatus0);
        }
        else {
            this.flagStatus &= 0xFF7FFFFFFFFFFFFFL;
        }
        switch(dataGimbalGetPushCheckStatus0.getLimitStatus()) {
            case 1: {
                FPVTipLogic.saveLog(0x20000000000000L, dataGimbalGetPushCheckStatus0);
                this.flagStatus |= 0x20000000000000L;
                this.flagStatus &= 0xFFBFFFFFFFFFFFFFL;
                return;
            }
            case 2: {
                FPVTipLogic.saveLog(0x20000000000000L, dataGimbalGetPushCheckStatus0);
                this.flagStatus &= 0xFFDFFFFFFFFFFFFFL;
                this.flagStatus |= 0x40000000000000L;
                return;
            }
            default: {
                this.flagStatus &= 0xFFDFFFFFFFFFFFFFL;
                this.flagStatus &= 0xFFBFFFFFFFFFFFFFL;
                return;
            }
        }
    }

    private void updateGimbalParam() {
    }

    private void updateMessage() {
    }

    private void updateNfzStatus() {
    }

    private void updateOsdCommon() {
    }

    private void updateOsdHome() {
    }

    private void updateOsdSignal() {
    }

    private void updateOsdSignalChlStatus(boolean z) {
    }

    private void updateParamStatus() {
        long v3;
        long v2;
        if(!CommonUtil.supportRedundancySenor()) {
            return;
        }
        long v = this.flagStatus;
        int v1 = DJIFlycParamInfoManager.valueOf(this.SENSORS_PARAMS[0]).intValue();
        switch(v1) {
            case 0: 
            case 1: {
                v2 = v & 0xFFFFFFFFFBFFFFFFL;
                break;
            }
            default: {
                v2 = v1 == 2 ? v & 0xFFFFFFFFFBFFFFFFL : v | 0x4000000L;
            }
        }
        switch(DJIFlycParamInfoManager.valueOf(this.SENSORS_PARAMS[1]).intValue()) {
            case 0: 
            case 1: {
                v3 = v2 & 0xFFFFFFFFFFFFFEFFL;
                break;
            }
            default: {
                v3 = v2 | 0x100L;
            }
        }
        if(v3 != this.flagStatus) {
            this.flagStatus = v3;
            this.updateMessage();
        }
        if(!this.tipHandler.hasMessages(4100)) {
            this.tipHandler.sendEmptyMessageDelayed(4100, 2000L);
        }
    }

    private void updateParams() {

        class dji.internal.logics.FPVTipLogic.1 implements DJIDataCallBack {
            dji.internal.logics.FPVTipLogic.1(FPVTipLogic fPVTipLogic0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void updateRcBattery() {
    }

    private static long updateSdrRadioSignal(long v, int v1) {
        if(!CommonUtil.isSdrProducts(null)) {
            return v;
        }
        long v2 = v & 0xFFFEFFFFFFFFFFFFL & 0xFFFBFFFFFFFFFFFFL;
        switch(v1) {
            case 5: 
            case 15: {
                FPVTipLogic.saveLog(0x1000000000000L, DataOsdGetPushSignalQuality.getInstance());
                return v2 | 0x1000000000000L;
            }
            case 6: 
            case 16: {
                FPVTipLogic.saveLog(0x4000000000000L, DataOsdGetPushSignalQuality.getInstance());
                return v2 | 0x4000000000000L;
            }
            default: {
                return v2;
            }
        }
    }

    private static long updateSdrRcSignal(long v, int v1) {
    }

    private static long updateVisionSensorStatus(Data2100GetPushCheckStatus data2100GetPushCheckStatus0, long v) {
        long v3;
        long v2;
        long v1;
        if(data2100GetPushCheckStatus0.hasVisionError()) {
            v1 = v | 0x10000L;
            FPVTipLogic.saveLog(0x10000L, data2100GetPushCheckStatus0);
        }
        else {
            v1 = v & 0xFFFFFFFFFFFEFFFFL;
        }
        if(data2100GetPushCheckStatus0.isBackSightDemarkAbnormal()) {
            v2 = v1 | 0x8000L;
            FPVTipLogic.saveLog(0x8000L, data2100GetPushCheckStatus0);
        }
        else {
            v2 = v1 & 0xFFFFFFFFFFFF7FFFL;
        }
        if(data2100GetPushCheckStatus0.isDownSightDemarkAbnormal()) {
            v3 = v2 | 0x4000L;
            FPVTipLogic.saveLog(0x4000L, data2100GetPushCheckStatus0);
        }
        else {
            v3 = v2 & 0xFFFFFFFFFFFFBFFFL;
        }
        if(data2100GetPushCheckStatus0.isForeSightDemarkAbnormal()) {
            FPVTipLogic.saveLog(0x2000L, data2100GetPushCheckStatus0);
            return v3 | 0x2000L;
        }
        return v3 & 0xFFFFFFFFFFFFDFFFL;
    }

    private void updateWifiSignal() {
    }

    class dji.internal.logics.FPVTipLogic.2 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DJIVideoEvent;

        static {
        }
    }

}

