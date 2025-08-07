package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.logics.warningstatuslogic.WarningStatusItem;
import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.midware.data.model.P3.DataGimbalGetPushAbnormalStatus;
import dji.midware.data.model.P3.DataGimbalGetPushCheckStatus;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.util.DJIEventBusUtil;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public class GimbalWarningStatusLogic {
    public static final class GimbalWarningStatusItem {
        private WarningStatusItem gimbalWarningStatusItem;

        public GimbalWarningStatusItem(WarningStatusItem warningStatusItem0) {
        }

        public WarningStatusItem getGimbalWarningStatusItem() {
        }
    }

    private static final int GIMBAL_END_POINT_OVERLOAD;
    private static final int GIMBAL_END_POINT_STUCK;
    private static final long UPDATE_PERIOD;
    private static PriorityBlockingQueue gimbalWarningItemsQueue;
    private WarningStatusItem highestPriorityGimbalWarningStatusItem;
    private static Disposable intervalDisposable;
    private final WarningStatusLogic warningStatusLogic;

    public GimbalWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
    }

    private void addGimbalItemToQueue(WarningStatusItem warningStatusItem0) {
    }

    private void checkNewEventAndPost() {
        WarningStatusItem warningStatusItem0 = (WarningStatusItem)GimbalWarningStatusLogic.gimbalWarningItemsQueue.peek();
        if(warningStatusItem0 != null && warningStatusItem0 != this.highestPriorityGimbalWarningStatusItem) {
            this.highestPriorityGimbalWarningStatusItem = warningStatusItem0;
            DJIEventBusUtil.getDefault().post(new GimbalWarningStatusItem(this.highestPriorityGimbalWarningStatusItem));
        }
    }

    public void cleanup() {
    }

    public void lambda$setup$0$GimbalWarningStatusLogic(Long long0) throws Exception {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushAbnormalStatus dataGimbalGetPushAbnormalStatus0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushCheckStatus dataGimbalGetPushCheckStatus0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    private void removeGimbalItemFromQueue(WarningStatusItem warningStatusItem0) {
    }

    public void setup() {
        DJIEventBusUtil.register(this);
        this.addGimbalItemToQueue(this.warningStatusLogic.getWarningStatusItemGimbalStatusNormal());
        GimbalWarningStatusLogic.intervalDisposable = Flowable.interval(5L, TimeUnit.SECONDS).onBackpressureLatest().subscribe(new -..Lambda.GimbalWarningStatusLogic.qlgiyPYZZwE31kfwyakS2a8GlTo(this));
    }

    private void updateGimbalAbnormalStatus(DataGimbalGetPushAbnormalStatus dataGimbalGetPushAbnormalStatus0) {
    }

    private void updateGimbalCheckStatus(DataGimbalGetPushCheckStatus dataGimbalGetPushCheckStatus0) {
    }

    private void updateGimbalParam(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }
}

