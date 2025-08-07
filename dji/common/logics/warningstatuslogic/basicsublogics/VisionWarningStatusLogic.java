package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.logics.warningstatuslogic.WarningStatusItem;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.internal.logics.CommonUtil;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.Data2100GetPushCheckStatus;
import dji.midware.data.model.P3.Data2150GetPushCheckStatus;
import dji.midware.util.DJIEventBusUtil;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.rx.Subscription;
import java.util.concurrent.PriorityBlockingQueue;

public class VisionWarningStatusLogic {
    public static final class VisionWarningStatusItem {
        private WarningStatusItem visionWarningStatusItem;

        public VisionWarningStatusItem(WarningStatusItem warningStatusItem0) {
        }

        public WarningStatusItem getVisionWarningStatusItem() {
        }
    }

    private static final long UPDATE_PERIOD;
    private WarningStatusItem highestPriorityVisionWarningStatusItem;
    private static Disposable intervalDisposable;
    private volatile Subscription subscriptionData2100CheckStatus;
    private volatile Subscription subscriptionData2150CheckStatus;
    private static PriorityBlockingQueue visionWarningItemsQueue;
    private final WarningStatusLogic warningStatusLogic;

    public VisionWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
    }

    private void addVisionItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    private void checkNewEventAndPost() {
        WarningStatusItem warningStatusItem0 = (WarningStatusItem)VisionWarningStatusLogic.visionWarningItemsQueue.peek();
        if(warningStatusItem0 != null && warningStatusItem0 != this.highestPriorityVisionWarningStatusItem) {
            this.highestPriorityVisionWarningStatusItem = warningStatusItem0;
            DJIEventBusUtil.getDefault().post(new VisionWarningStatusItem(this.highestPriorityVisionWarningStatusItem));
        }
    }

    public void cleanup() {
    }

    public static void lambda$iDeH6GWbcZ7sFRoQIV0PwLD-SEo(VisionWarningStatusLogic visionWarningStatusLogic0, Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
        visionWarningStatusLogic0.update2100CheckStatus(data2100GetPushCheckStatus0);
    }

    public static void lambda$ncG1unFtAnfemxD2AfdeENldUGY(VisionWarningStatusLogic visionWarningStatusLogic0, Data2150GetPushCheckStatus data2150GetPushCheckStatus0) {
    }

    public void lambda$setup$0$VisionWarningStatusLogic(Long long0) throws Exception {
    }

    public void onEvent3BackgroundThread(Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
    }

    public void onEvent3BackgroundThread(Data2150GetPushCheckStatus data2150GetPushCheckStatus0) {
    }

    private void removeVisionItemFromQueue(WarningStatusItem warningStatusItem0) {
    }

    public void setup() {
    }

    private void update2100CheckStatus(Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
        if(!data2100GetPushCheckStatus0.isGetted()) {
            return;
        }
        if(data2100GetPushCheckStatus0.hasVisionError()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemVisionError(), data2100GetPushCheckStatus0);
            this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionError());
        }
        else {
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionError());
            this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionError());
        }
        if(data2100GetPushCheckStatus0.isBackSightDemarkAbnormal()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemBackVisionCali(), data2100GetPushCheckStatus0);
            this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemBackVisionCali());
        }
        else {
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemBackVisionCali());
            this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemBackVisionCali());
        }
        if(data2100GetPushCheckStatus0.isDownSightDemarkAbnormal()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemDownVisionCali(), data2100GetPushCheckStatus0);
            this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemDownVisionCali());
        }
        else {
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemDownVisionCali());
            this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemDownVisionCali());
        }
        if(data2100GetPushCheckStatus0.isForeSightDemarkAbnormal()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemFrontVisionCali(), data2100GetPushCheckStatus0);
            this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemFrontVisionCali());
        }
        else {
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemFrontVisionCali());
            this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemFrontVisionCali());
        }
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        if(data2100GetPushCheckStatus0.isUpUltraTOFAbnormal()) {
            if(productType0 != null && (productType0 == ProductType.Orange2 || (CommonUtil.isM200Product(productType0)))) {
                this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
                this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
            }
            else {
                this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
                this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
            }
        }
        if(data2100GetPushCheckStatus0.isDownUltraTOFAbnormal()) {
            if((CommonUtil.isKumquatSeries(productType0)) || (CommonUtil.isWM240Series(productType0))) {
                this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionUltrasonicError());
                this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionUltrasonicError());
            }
            else if(productType0 == ProductType.Mammoth) {
                this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
                this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
            }
            else {
                this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionUltrasonicError());
                this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
                this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionUltrasonicError());
                this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemVisionTofError());
            }
        }
        if(!data2100GetPushCheckStatus0.isObstacleDetectedFromLeft() && (!data2100GetPushCheckStatus0.isObstacleDetectedFromRight() || productType0 != ProductType.Potato && productType0 != ProductType.PomatoSDR)) {
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemVision3dTofError());
            this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemVision3dTofError());
            return;
        }
        this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemVision3dTofError());
        this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemVision3dTofError());
    }

    private void update2150CheckStatus(Data2150GetPushCheckStatus data2150GetPushCheckStatus0) {
        if(!data2150GetPushCheckStatus0.isGetted()) {
            return;
        }
        if(data2150GetPushCheckStatus0.doesBottomTofSensorHasCalibrationError()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemDownVisionCali(), data2150GetPushCheckStatus0);
            this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemDownVisionCali());
        }
        else {
            this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemDownVisionCali());
            this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemDownVisionCali());
        }
        if(data2150GetPushCheckStatus0.doesFrontVisionSensorHasCalibrationError()) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemFrontVisionCali(), data2150GetPushCheckStatus0);
            this.addVisionItemToQueue(this.warningStatusLogic.getWarningStatusItemFrontVisionCali());
            return;
        }
        this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemFrontVisionCali());
        this.removeVisionItemFromQueue(this.warningStatusLogic.getWarningStatusItemFrontVisionCali());
    }
}

