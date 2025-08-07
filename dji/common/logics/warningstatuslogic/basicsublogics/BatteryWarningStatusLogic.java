package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.logics.warningstatuslogic.WarningStatusItem;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.common.util.HistoryInfo;
import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.PriorityBlockingQueue;

public class BatteryWarningStatusLogic {
    public static final class BatteryWarningStatusItem {
        private WarningStatusItem batteryWarningStatusItem;

        public BatteryWarningStatusItem(WarningStatusItem warningStatusItem0) {
        }

        public WarningStatusItem getBatteryWarningStatusItem() {
        }
    }

    private static final long UPDATE_PERIOD;
    private HistoryInfo batteryHistory;
    private static PriorityBlockingQueue batteryWarningItemsQueue;
    private WarningStatusItem highestPriorityBatteryWarningStatusItem;
    private static Disposable intervalDisposable;
    private final WarningStatusLogic warningStatusLogic;

    public BatteryWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
        this.warningStatusLogic = warningStatusLogic0;
        this.batteryHistory = new HistoryInfo();
        this.highestPriorityBatteryWarningStatusItem = null;
        BatteryWarningStatusLogic.batteryWarningItemsQueue = new PriorityBlockingQueue();
    }

    private void addBatteryItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    private void checkNewEventAndPost() {
    }

    public void cleanup() {
    }

    public void lambda$setup$0$BatteryWarningStatusLogic(Long long0) throws Exception {
    }

    public void onEvent3BackgroundThread(DataCenterGetPushBatteryCommon dataCenterGetPushBatteryCommon0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    public void onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
    }

    private void removeBatteryItemFromQueue(WarningStatusItem warningStatusItem0) {
    }

    public void setup() {
    }

    private void updateBatteryCommon(DataCenterGetPushBatteryCommon dataCenterGetPushBatteryCommon0) {
    }

    private void updateBatteryDynamicData(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
    }

    private void updateFlycSmartBattery(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }
}

