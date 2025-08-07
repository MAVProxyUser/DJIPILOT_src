package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.logics.warningstatuslogic.WarningStatusItem;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.internal.logics.CommonUtil;
import dji.midware.data.model.P3.DataFlycGetPushCheckStatus;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus.DJIFlightLimitAreaState;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushNewUnlimitState;
import dji.midware.data.model.P3.DataFlycGetPushRTKLocationData;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon.IMU_INITFAIL_REASON;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.util.DJIEventBusUtil;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.PriorityBlockingQueue;

public class FlightControllerWarningStatusLogic {
    public static final class CompassWarningStatusItem {
        private WarningStatusItem compassWarningStatusItem;

        public CompassWarningStatusItem(WarningStatusItem warningStatusItem0) {
            this.compassWarningStatusItem = warningStatusItem0;
        }

        public WarningStatusItem getCompassWarningStatusItem() {
        }
    }

    public static final class IMUWarningStatusItem {
        private WarningStatusItem imuWarningStatusItem;

        public IMUWarningStatusItem(WarningStatusItem warningStatusItem0) {
        }

        public WarningStatusItem getIMUWarningStatusItem() {
        }
    }

    private static final long COMPASS_UPDATE_PERIOD;
    private static final long IMU_UPDATE_PERIOD;
    private static final int MAX_VALID_HEIGHT;
    private static Disposable compassIntervalDisposable;
    private static PriorityBlockingQueue compassWarningItemsQueue;
    private WarningStatusItem highestPriorityCompassWarningStatusItem;
    private WarningStatusItem highestPriorityIMUWarningStatusItem;
    private static Disposable imuIntervalDisposable;
    private static PriorityBlockingQueue imuWarningItemsQueue;
    private static boolean isLastRtkUsed;
    private static boolean isSingleBatteryMode;
    private static boolean isSpecialUnlock;
    private static long lastCompassDisturbTime;
    private static int limitHeight;
    private final WarningStatusLogic warningStatusLogic;

    public FlightControllerWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
    }

    private static void addCompassItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    private static void addIMUItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    private static boolean checkIsLandingMode(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
    }

    private void checkNewCompassEventAndPost() {
    }

    private void checkNewIMUEventAndPost() {
        WarningStatusItem warningStatusItem0 = (WarningStatusItem)FlightControllerWarningStatusLogic.imuWarningItemsQueue.peek();
        if(warningStatusItem0 != null && warningStatusItem0 != this.highestPriorityIMUWarningStatusItem) {
            this.highestPriorityIMUWarningStatusItem = warningStatusItem0;
            DJIEventBusUtil.getDefault().post(new IMUWarningStatusItem(this.highestPriorityIMUWarningStatusItem));
        }
    }

    public void cleanup() {
        if(FlightControllerWarningStatusLogic.imuIntervalDisposable != null && !FlightControllerWarningStatusLogic.imuIntervalDisposable.isDisposed()) {
            FlightControllerWarningStatusLogic.imuIntervalDisposable.dispose();
        }
        FlightControllerWarningStatusLogic.imuWarningItemsQueue.clear();
        if(FlightControllerWarningStatusLogic.compassIntervalDisposable != null && !FlightControllerWarningStatusLogic.compassIntervalDisposable.isDisposed()) {
            FlightControllerWarningStatusLogic.compassIntervalDisposable.dispose();
        }
        FlightControllerWarningStatusLogic.compassWarningItemsQueue.clear();
        DJIEventBusUtil.fj(this);
    }

    private static GPSSignalLevel getGPSSignalLevel() {
    }

    public void lambda$setup$0$FlightControllerWarningStatusLogic(Long long0) throws Exception {
    }

    public void lambda$setup$1$FlightControllerWarningStatusLogic(Long long0) throws Exception {
        this.checkNewCompassEventAndPost();
    }

    public void onEvent3BackgroundThread(DataFlycGetPushCheckStatus dataFlycGetPushCheckStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushNewUnlimitState dataFlycGetPushNewUnlimitState0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    private static void removeAllStartupWarningsFromQueue(WarningStatusLogic warningStatusLogic0) {
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemDeviceLock());
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemCantTakeoffNovice());
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemCantTakeoff());
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemCantTakeoffNoAttiData());
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemCantTakeoffImuIniting());
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemCantTakeoffBatteryNotInPosition());
    }

    private static void removeCompassItemFromQueue(WarningStatusItem warningStatusItem0) {
    }

    private static void removeIMUItemFromQueue(WarningStatusItem warningStatusItem0) {
    }

    public void setup() {
    }

    private static void updateAttiModeWarning(DataOsdGetPushCommon dataOsdGetPushCommon0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, boolean z, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateCompassDisturbanceWarning(DataOsdGetPushCommon dataOsdGetPushCommon0, boolean z, int v, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateESCStatus(DataOsdGetPushCommon dataOsdGetPushCommon0, boolean z, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateFailsafeWarnings(DataOsdGetPushCommon dataOsdGetPushCommon0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, WarningStatusLogic warningStatusLogic0) {
    }

    private void updateFlycCheckStatus(DataFlycGetPushCheckStatus dataFlycGetPushCheckStatus0) {
    }

    private static void updateGPSBasedWarning(boolean z, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateLimitHeightWarnings(WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateLowVoltageAndLowPowerWarning(DataOsdGetPushCommon dataOsdGetPushCommon0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateModeBasedWarnings(DataOsdGetPushCommon dataOsdGetPushCommon0, boolean z, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, int v, WarningStatusLogic warningStatusLogic0) {
    }

    private void updateNfzStatus(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
        DataOsdGetPushCommon dataOsdGetPushCommon0 = DataOsdGetPushCommon.getInstance();
        if((dataFlycGetPushForbidStatus0.isGetted()) && (dataOsdGetPushCommon0.isGetted())) {
            FlightControllerWarningStatusLogic.limitHeight = dataFlycGetPushForbidStatus0.getLimitMaxHeight();
            if(dataFlycGetPushForbidStatus0.getFlightLimitAreaState() == DJIFlightLimitAreaState.InnerLimit && dataOsdGetPushCommon0.groundOrSky() == 2) {
                this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemNfzFlying());
                return;
            }
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemNfzFlying());
        }
    }

    private static void updateNoGPSNoVisionWarnings(DataOsdGetPushCommon dataOsdGetPushCommon0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, boolean z, WarningStatusLogic warningStatusLogic0) {
    }

    private void updateOsdCommon(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    private void updateOsdHome(DataOsdGetPushHome dataOsdGetPushHome0) {
        if(!dataOsdGetPushHome0.isGetted()) {
            return;
        }
        if(dataOsdGetPushHome0.isBigGaleWarning()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemGaleWarning(), dataOsdGetPushHome0);
            return;
        }
        this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemGaleWarning());
    }

    private static void updateRTHModeWarning(DataOsdGetPushCommon dataOsdGetPushCommon0, FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, int v, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateRTKMessage(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }

    private static void updateSensorErrors(DataOsdGetPushCommon dataOsdGetPushCommon0, WarningStatusLogic warningStatusLogic0) {
        IMU_INITFAIL_REASON dataOsdGetPushCommon$IMU_INITFAIL_REASON0 = dataOsdGetPushCommon0.getIMUinitFailReason();
        if(dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.GyroDead && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.AcceDead && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.CompassDead && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.BarometerDead && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.BarometerNegative && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.BarometerNoiseTooLarge) {
            warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemSensorError());
            FlightControllerWarningStatusLogic.removeIMUItemFromQueue(warningStatusLogic0.getWarningStatusItemSensorError());
        }
        else {
            warningStatusLogic0.addItemToQueueWithLog(warningStatusLogic0.getWarningStatusItemSensorError(), dataOsdGetPushCommon0);
            FlightControllerWarningStatusLogic.addIMUItemToQueue(warningStatusLogic0.getWarningStatusItemSensorError());
        }
        if(dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.CompassModTooLarge && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.CompassNoiseTooLarge) {
            warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemImuCompassError());
            FlightControllerWarningStatusLogic.removeIMUItemFromQueue(warningStatusLogic0.getWarningStatusItemImuCompassError());
        }
        else {
            warningStatusLogic0.addItemToQueueWithLog(warningStatusLogic0.getWarningStatusItemImuCompassError(), dataOsdGetPushCommon0);
            FlightControllerWarningStatusLogic.addIMUItemToQueue(warningStatusLogic0.getWarningStatusItemImuCompassError());
        }
        if(!CommonUtil.supportRedundancySenor()) {
            if(dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.GyroBiasTooLarge && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.AcceBiasTooLarge) {
                warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemImuError());
                FlightControllerWarningStatusLogic.removeIMUItemFromQueue(warningStatusLogic0.getWarningStatusItemImuError());
            }
            else {
                warningStatusLogic0.addItemToQueueWithLog(warningStatusLogic0.getWarningStatusItemImuError(), dataOsdGetPushCommon0);
                FlightControllerWarningStatusLogic.addIMUItemToQueue(warningStatusLogic0.getWarningStatusItemImuError());
            }
        }
        if(dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.WaitingMcStationary && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.AcceMoveTooLarge && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.McHeaderMoved && dataOsdGetPushCommon$IMU_INITFAIL_REASON0 != IMU_INITFAIL_REASON.McVirbrated) {
            warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemImuInitializing());
            FlightControllerWarningStatusLogic.removeIMUItemFromQueue(warningStatusLogic0.getWarningStatusItemImuInitializing());
        }
        else {
            warningStatusLogic0.addItemToQueueWithLog(warningStatusLogic0.getWarningStatusItemImuInitializing(), dataOsdGetPushCommon0);
            FlightControllerWarningStatusLogic.addIMUItemToQueue(warningStatusLogic0.getWarningStatusItemImuInitializing());
        }
        if(!CommonUtil.supportRedundancySenor()) {
            if(dataOsdGetPushCommon0.getCompassError()) {
                warningStatusLogic0.addItemToQueueWithLog(warningStatusLogic0.getWarningStatusItemCompassError(), dataOsdGetPushCommon0);
                FlightControllerWarningStatusLogic.addCompassItemToQueue(warningStatusLogic0.getWarningStatusItemCompassError());
            }
            else {
                warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemCompassError());
                FlightControllerWarningStatusLogic.removeCompassItemFromQueue(warningStatusLogic0.getWarningStatusItemCompassError());
            }
        }
        if(!dataOsdGetPushCommon0.isImuPreheatd()) {
            warningStatusLogic0.addItemToQueueWithLog(warningStatusLogic0.getWarningStatusItemImuHeating(), dataOsdGetPushCommon0);
            FlightControllerWarningStatusLogic.addIMUItemToQueue(warningStatusLogic0.getWarningStatusItemImuHeating());
            return;
        }
        warningStatusLogic0.removeItemFromQueue(warningStatusLogic0.getWarningStatusItemImuHeating());
        FlightControllerWarningStatusLogic.removeIMUItemFromQueue(warningStatusLogic0.getWarningStatusItemImuHeating());
    }

    private static void updateStartupWarning(DataOsdGetPushCommon dataOsdGetPushCommon0, WarningStatusLogic warningStatusLogic0) {
    }

    private static void updateVisionBasedWarning(DataOsdGetPushCommon dataOsdGetPushCommon0, boolean z, WarningStatusLogic warningStatusLogic0) {
    }
}

