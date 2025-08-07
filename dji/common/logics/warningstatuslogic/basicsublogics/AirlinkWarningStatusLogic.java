package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.logics.warningstatuslogic.WarningStatusItem;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.internal.logics.CommonUtil;
import dji.midware.data.model.P3.DataOsdGetPushChannalStatus;
import dji.midware.data.model.P3.DataOsdGetPushSignalQuality;
import dji.midware.data.model.P3.DataRcGetPushCheckStatus;
import dji.midware.data.model.P3.DataWifiGetPushSignal;
import dji.midware.util.DJIEventBusUtil;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.PriorityBlockingQueue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class AirlinkWarningStatusLogic {
    public static final class RadioLinkWarningStatusItem {
        private WarningStatusItem radioLinkWarningStatusItem;

        public RadioLinkWarningStatusItem(WarningStatusItem warningStatusItem0) {
        }

        public WarningStatusItem getRadioLinkWarningStatusItem() {
        }
    }

    private static final long UPDATE_PERIOD;
    private WarningStatusItem highestPriorityRadioLinkWarningStatusItem;
    private static Disposable intervalDisposable;
    private static PriorityBlockingQueue radioLinkWarningItemsQueue;
    private final WarningStatusLogic warningStatusLogic;

    public AirlinkWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
    }

    private void addRadioLinkItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    private void checkNewEventAndPost() {
        WarningStatusItem warningStatusItem0 = (WarningStatusItem)AirlinkWarningStatusLogic.radioLinkWarningItemsQueue.peek();
        if(warningStatusItem0 != null && warningStatusItem0 != this.highestPriorityRadioLinkWarningStatusItem) {
            this.highestPriorityRadioLinkWarningStatusItem = warningStatusItem0;
            DJIEventBusUtil.getDefault().post(new RadioLinkWarningStatusItem(this.highestPriorityRadioLinkWarningStatusItem));
        }
    }

    public void cleanup() {
    }

    public void lambda$setup$0$AirlinkWarningStatusLogic(Long long0) throws Exception {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushChannalStatus dataOsdGetPushChannalStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushCheckStatus dataRcGetPushCheckStatus0) {
        this.updateRcCheckStatus(dataRcGetPushCheckStatus0);
    }

    public void onEvent3BackgroundThread(DataWifiGetPushSignal dataWifiGetPushSignal0) {
    }

    private void removeRadioLinkItemFromQueue(WarningStatusItem warningStatusItem0) {
        AirlinkWarningStatusLogic.radioLinkWarningItemsQueue.remove(warningStatusItem0);
    }

    public void setup() {
    }

    private void updateOsdSignal(DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0) {
    }

    private void updateOsdSignalChlStatus(DataOsdGetPushChannalStatus dataOsdGetPushChannalStatus0) {
    }

    private void updateRcCheckStatus(DataRcGetPushCheckStatus dataRcGetPushCheckStatus0) {
    }

    private void updateSdrRadioSignal(int v) {
        if(!CommonUtil.isSdrProducts(null)) {
            return;
        }
        this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemLowRadioSignal());
        this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemRadioSignalDisturb());
        this.removeRadioLinkItemFromQueue(this.warningStatusLogic.getWarningStatusItemLowRadioSignal());
        this.removeRadioLinkItemFromQueue(this.warningStatusLogic.getWarningStatusItemRadioSignalDisturb());
        switch(v) {
            case 5: 
            case 15: {
                DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0 = DataOsdGetPushSignalQuality.getInstance();
                this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemLowRadioSignal(), dataOsdGetPushSignalQuality0);
                this.addRadioLinkItemToQueue(this.warningStatusLogic.getWarningStatusItemLowRadioSignal());
                return;
            }
            case 6: 
            case 16: {
                DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality1 = DataOsdGetPushSignalQuality.getInstance();
                this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemRadioSignalDisturb(), dataOsdGetPushSignalQuality1);
                this.addRadioLinkItemToQueue(this.warningStatusLogic.getWarningStatusItemRadioSignalDisturb());
                return;
            }
            default: {
                return;
            }
        }
    }

    private void updateSdrRcSignal(int v) {
    }

    private void updateWifiSignal(DataWifiGetPushSignal dataWifiGetPushSignal0) {
    }
}

