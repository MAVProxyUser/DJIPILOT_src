package dji.common.logics.warningstatuslogic;

import dji.common.logics.warningstatuslogic.basicsublogics.AirlinkWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.BatteryWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.CameraWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.ConnectionWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.FlightControllerWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.GimbalWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.RemoteControllerWarningStatusLogic;
import dji.common.logics.warningstatuslogic.basicsublogics.VisionWarningStatusLogic;
import dji.log.DJILog;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.util.BytesUtil;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.PriorityBlockingQueue;

public class WarningStatusLogic {
    static class SingletonHolder {
        private static WarningStatusLogic instance;

        static {
        }

        static WarningStatusLogic access$000() {
        }
    }

    private static final SimpleDateFormat SDF;
    private static final long UPDATE_PERIOD;
    private AirlinkWarningStatusLogic airlinkWarningStatusLogic;
    private static DJISDKCacheKey batteryPercentKey1;
    private static DJISDKCacheKey batteryPercentKey2;
    private BatteryWarningStatusLogic batteryWarningStatusLogic;
    private CameraWarningStatusLogic cameraWarningStatusLogic;
    private ConnectionWarningStatusLogic connectionWarningStatusLogic;
    private WarningStatusDefaultConfig defaultConfig;
    private static DJISDKCacheKey flightControllerSerialNumberKey;
    private FlightControllerWarningStatusLogic flightControllerWarningStatusLogic;
    private GimbalWarningStatusLogic gimbalWarningStatusLogic;
    private static WarningStatusItem highestPriorityItem;
    private static Disposable intervalDisposable;
    private RemoteControllerWarningStatusLogic remoteControllerWarningStatusLogic;
    private VisionWarningStatusLogic visionWarningStatusLogic;
    private static PriorityBlockingQueue warningItemsQueue;

    static {
    }

    private WarningStatusLogic() {
        WarningStatusLogic.warningItemsQueue = new PriorityBlockingQueue();
        this.defaultConfig = new WarningStatusDefaultConfig();
        WarningStatusLogic.highestPriorityItem = null;
        this.initializeSubLogics();
        WarningStatusLogic.flightControllerSerialNumberKey = KeyHelper.getFlightControllerKey("SerialNumber");
        WarningStatusLogic.batteryPercentKey1 = KeyHelper.getBatteryKey(0, "ChargeRemainingInPercent");
        WarningStatusLogic.batteryPercentKey2 = KeyHelper.getBatteryKey(1, "ChargeRemainingInPercent");
    }

    WarningStatusLogic(dji.common.logics.warningstatuslogic.WarningStatusLogic.1 warningStatusLogic$10) {
    }

    public void addItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    public void addItemToQueueWithLog(WarningStatusItem warningStatusItem0, DataBase dataBase0) {
    }

    private void checkNewEventAndPost() {
        WarningStatusItem warningStatusItem0 = (WarningStatusItem)WarningStatusLogic.warningItemsQueue.peek();
        if(warningStatusItem0 != null && WarningStatusLogic.highestPriorityItem != warningStatusItem0) {
            WarningStatusLogic.highestPriorityItem = warningStatusItem0;
            DJIEventBusUtil.getDefault().post(WarningStatusLogic.highestPriorityItem);
        }
    }

    private void cleanupSubLogics() {
        this.connectionWarningStatusLogic.cleanup();
        this.batteryWarningStatusLogic.cleanup();
        this.remoteControllerWarningStatusLogic.cleanup();
        this.airlinkWarningStatusLogic.cleanup();
        this.flightControllerWarningStatusLogic.cleanup();
        this.gimbalWarningStatusLogic.cleanup();
        this.visionWarningStatusLogic.cleanup();
        this.cameraWarningStatusLogic.cleanup();
    }

    public void clearQueue() {
    }

    public void destroy() {
    }

    private static String getBatteryPercent() {
    }

    private static String getCmdIdName(CmdSet cmdSet0, int v) {
    }

    private static String getFlightControllerSN() {
    }

    public static WarningStatusLogic getInstance() {
    }

    private static String getPlatformName() {
    }

    public WarningStatusItem getWarningStatusItemAttiState() {
    }

    public WarningStatusItem getWarningStatusItemAttiStateInLimitSpace() {
    }

    public WarningStatusItem getWarningStatusItemAttiStateInTheAir() {
    }

    public WarningStatusItem getWarningStatusItemAttiStateInTheAirSingleBattery() {
    }

    public WarningStatusItem getWarningStatusItemBackVisionCali() {
    }

    public WarningStatusItem getWarningStatusItemBarometerDead() {
    }

    public WarningStatusItem getWarningStatusItemBatteryBroken() {
    }

    public WarningStatusItem getWarningStatusItemBatteryConnException() {
    }

    public WarningStatusItem getWarningStatusItemBatteryLowTemp() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemBatteryOverCurrent() {
    }

    public WarningStatusItem getWarningStatusItemBatteryOverTemp() {
    }

    public WarningStatusItem getWarningStatusItemBatteryPowerManagementException() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemBatterySelfRelease() {
    }

    public WarningStatusItem getWarningStatusItemCameraEncryptError() {
    }

    public WarningStatusItem getWarningStatusItemCantTakeoff() {
    }

    public WarningStatusItem getWarningStatusItemCantTakeoffBatteryNotInPosition() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemCantTakeoffImuIniting() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderCantTakeoffImuIniting());
    }

    public WarningStatusItem getWarningStatusItemCantTakeoffNoAttiData() {
    }

    public WarningStatusItem getWarningStatusItemCantTakeoffNovice() {
    }

    public WarningStatusItem getWarningStatusItemChlStatusPoor() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderChlStatusPoor());
    }

    public WarningStatusItem getWarningStatusItemCompassDisturb() {
    }

    public WarningStatusItem getWarningStatusItemCompassError() {
    }

    public WarningStatusItem getWarningStatusItemCompassStatusNormal() {
    }

    public WarningStatusItem getWarningStatusItemDeviceLock() {
    }

    public WarningStatusItem getWarningStatusItemDisconnect() {
    }

    public WarningStatusItem getWarningStatusItemDownVisionCali() {
    }

    public WarningStatusItem getWarningStatusItemEscError() {
    }

    public WarningStatusItem getWarningStatusItemEscErrorSky() {
    }

    public WarningStatusItem getWarningStatusItemFailsafe() {
    }

    public WarningStatusItem getWarningStatusItemFailsafeGoHome() {
    }

    public WarningStatusItem getWarningStatusItemFirmwareNotMatching() {
    }

    public WarningStatusItem getWarningStatusItemFrontVisionCali() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderFrontVisionCali());
    }

    public WarningStatusItem getWarningStatusItemGaleWarning() {
    }

    public WarningStatusItem getWarningStatusItemGimbalEndPointOverload() {
    }

    public WarningStatusItem getWarningStatusItemGimbalEndPointStuck() {
    }

    public WarningStatusItem getWarningStatusItemGimbalMotorOverload() {
    }

    public WarningStatusItem getWarningStatusItemGimbalReachedMechanicalLimit() {
    }

    public WarningStatusItem getWarningStatusItemGimbalRotationError() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderGimbalRotationError());
    }

    public WarningStatusItem getWarningStatusItemGimbalStatusNormal() {
    }

    public WarningStatusItem getWarningStatusItemGimbalStuck() {
    }

    public WarningStatusItem getWarningStatusItemGimbalVibration() {
    }

    public WarningStatusItem getWarningStatusItemGoHome() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemGoHomeAlign() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemGoHomeAscending() {
    }

    public WarningStatusItem getWarningStatusItemGoHomeCruise() {
    }

    public WarningStatusItem getWarningStatusItemGoHomeFailed() {
    }

    public WarningStatusItem getWarningStatusItemGoHomePreascending() {
    }

    public WarningStatusItem getWarningStatusItemHdError() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderHdError());
    }

    public WarningStatusItem getWarningStatusItemImuCali() {
    }

    public WarningStatusItem getWarningStatusItemImuCompassError() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderImuCompassError());
    }

    public WarningStatusItem getWarningStatusItemImuError() {
    }

    public WarningStatusItem getWarningStatusItemImuHeating() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderImuHeating());
    }

    public WarningStatusItem getWarningStatusItemImuInitializing() {
    }

    public WarningStatusItem getWarningStatusItemImuStatusNormal() {
    }

    public WarningStatusItem getWarningStatusItemLowPower() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderLowPower());
    }

    public WarningStatusItem getWarningStatusItemLowPowerGoHome() {
    }

    public WarningStatusItem getWarningStatusItemLowRadioSignal() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderLowRadioSignal());
    }

    public WarningStatusItem getWarningStatusItemLowRcPower() {
    }

    public WarningStatusItem getWarningStatusItemLowRcSignal() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemLowVoltage() {
    }

    public WarningStatusItem getWarningStatusItemMcDataError() {
    }

    public WarningStatusItem getWarningStatusItemNeedUpdate() {
    }

    public WarningStatusItem getWarningStatusItemNfzFlying() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderNfzFlying());
    }

    public WarningStatusItem getWarningStatusItemNoVideoSignal() {
    }

    public WarningStatusItem getWarningStatusItemNonGPSNonVision() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemNonGPSNonVisionInLimitSpace() {
    }

    public WarningStatusItem getWarningStatusItemNonGPSNonVisionInTheAir() {
    }

    public WarningStatusItem getWarningStatusItemNonGPSNonVisionInTheAirSingleBattery() {
    }

    public WarningStatusItem getWarningStatusItemNormal() {
    }

    public WarningStatusItem getWarningStatusItemNormalInLimitSpace() {
    }

    public WarningStatusItem getWarningStatusItemNormalInTheAir() {
    }

    public WarningStatusItem getWarningStatusItemNormalInTheAirSingleBattery() {
    }

    public WarningStatusItem getWarningStatusItemNormalRTK() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemNormalRTKInTheAir() {
    }

    public WarningStatusItem getWarningStatusItemNotEnoughForce() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderNotEnoughForce());
    }

    public WarningStatusItem getWarningStatusItemRCStatusNormal() {
    }

    public WarningStatusItem getWarningStatusItemRadioSignalDisturb() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderRadioSignalDisturb());
    }

    public WarningStatusItem getWarningStatusItemRcConnectError() {
    }

    public WarningStatusItem getWarningStatusItemRcMagneticDisturbLow() {
    }

    public WarningStatusItem getWarningStatusItemRcMagneticDisturbMedium() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderRcMagneticDisturbMedium());
    }

    public WarningStatusItem getWarningStatusItemRcMagneticDisturbStrong() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderRcMagneticDisturbStrong());
    }

    public WarningStatusItem getWarningStatusItemRcSignalDisturb() {
    }

    public WarningStatusItem getWarningStatusItemRemoteDisconnect() {
    }

    public WarningStatusItem getWarningStatusItemSensorError() {
    }

    public WarningStatusItem getWarningStatusItemSeriousLowPower() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemSeriousLowPowerLanding() {
    }

    public WarningStatusItem getWarningStatusItemSeriousLowVoltage() {
    }

    public WarningStatusItem getWarningStatusItemSeriousLowVoltageLanding() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderSeriousLowVoltageLanding());
    }

    public WarningStatusItem getWarningStatusItemSmartLowPower() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderSmartLowPower());
    }

    public WarningStatusItem getWarningStatusItemSmartLowPowerLanding() {
    }

    public WarningStatusItem getWarningStatusItemUsbMode() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderUsbMode());
    }

    public WarningStatusItem getWarningStatusItemVision() {
    }

    public WarningStatusItem getWarningStatusItemVision3dTofError() {
    }

    public WarningStatusItem getWarningStatusItemVisionError() {
    }

    public WarningStatusItem getWarningStatusItemVisionInLimitSpace() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemVisionInTheAir() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemVisionInTheAirSingleBattery() {
        return this.getWarningStatusItemWithOrder(this.defaultConfig.getOrderVisionInTheAirSingleBattery());
    }

    public WarningStatusItem getWarningStatusItemVisionStatusNormal() {
        return this.getWarningStatusItemWithOrder(0);
    }

    public WarningStatusItem getWarningStatusItemVisionTofError() {
    }

    public WarningStatusItem getWarningStatusItemVisionUltrasonicError() {
    }

    private WarningStatusItem getWarningStatusItemWithOrder(int v) {
    }

    public WarningStatusItem getWarningStatusSpecialUnlock() {
    }

    private void initializeSubLogics() {
    }

    public void lambda$setup$0$WarningStatusLogic(Long long0) throws Exception {
        this.checkNewEventAndPost();
    }

    public boolean queueHasItem(WarningStatusItem warningStatusItem0) {
    }

    public void removeItemFromQueue(WarningStatusItem warningStatusItem0) {
    }

    public void saveLog(WarningStatusItem warningStatusItem0, DataBase dataBase0) {
        Date date0 = new Date();
        String s = WarningStatusLogic.SDF.format(date0);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        stringBuilder0.append(", [tip:");
        stringBuilder0.append(warningStatusItem0.getMessage());
        stringBuilder0.append("]");
        if(DataOsdGetPushHome.getInstance().isGetted()) {
            stringBuilder0.append(", logIndex=");
            stringBuilder0.append(DataOsdGetPushHome.getInstance().getFlycLogIndex());
        }
        else {
            DJILog.logWriteD("WarningStatusLogic", "DataOsdGetPushHome not received.", "WarningStatusLogic");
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
                stringBuilder0.append(WarningStatusLogic.getCmdIdName(cmdSet0, dataBase0.getPack().cmdId));
                stringBuilder0.append(")");
                stringBuilder0.append("]");
            }
            stringBuilder0.append(", [Platform:");
            stringBuilder0.append(WarningStatusLogic.getPlatformName());
            stringBuilder0.append(", sn: ");
            stringBuilder0.append(WarningStatusLogic.getFlightControllerSN());
            stringBuilder0.append(", battery: ");
            stringBuilder0.append(WarningStatusLogic.getBatteryPercent());
            stringBuilder0.append("]\n");
            if(dataBase0.getRecData() != null) {
                stringBuilder0.append("[data:");
                stringBuilder0.append(BytesUtil.Kkkkkkkkkkkkkkkkkkkk(dataBase0.getRecData()));
                stringBuilder0.append("]\n");
            }
        }
        DJILog.logWriteD("WarningStatusLogic", stringBuilder0.toString(), "WarningStatusLogic");
    }

    public void setup() {
    }

    private void setupSubLogics() {
    }

    class dji.common.logics.warningstatuslogic.WarningStatusLogic.1 {
    }

}

