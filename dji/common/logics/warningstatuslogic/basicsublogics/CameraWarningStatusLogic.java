package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.EncryptStatus;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class CameraWarningStatusLogic {
    private final WarningStatusLogic warningStatusLogic;

    public CameraWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
    }

    public void cleanup() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
        this.updateCameraStateInfo(dataCameraGetPushStateInfo0);
    }

    public void setup() {
    }

    private void updateCameraStateInfo(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
        if(!dataCameraGetPushStateInfo0.isGetted()) {
            return;
        }
        this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemDisconnect());
        if(dataCameraGetPushStateInfo0.getEncryptStatus() != EncryptStatus.CHECK_SUCCESS) {
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemCameraEncryptError(), dataCameraGetPushStateInfo0);
            return;
        }
        this.warningStatusLogic.removeItemFromQueue(this.warningStatusLogic.getWarningStatusItemCameraEncryptError());
    }
}

