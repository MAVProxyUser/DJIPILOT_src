package dji.common.logics.warningstatuslogic.basicsublogics;

import dji.common.logics.warningstatuslogic.WarningStatusLogic;
import dji.midware.data.manager.P3.DJIPackManager;
import dji.midware.data.manager.P3.DJIVideoEvent;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.RcReceiveDataState;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.util.DJIEventBusUtil;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ConnectionWarningStatusLogic {
    private final WarningStatusLogic warningStatusLogic;

    public ConnectionWarningStatusLogic(WarningStatusLogic warningStatusLogic0) {
    }

    private void cameraConnect() {
    }

    private void cameraDisconnect() {
        if(ServiceManager.getInstance().isConnected()) {
            this.warningStatusLogic.clearQueue();
            this.warningStatusLogic.addItemToQueueWithLog(this.warningStatusLogic.getWarningStatusItemRemoteDisconnect(), null);
        }
    }

    public void cleanup() {
        DJIEventBusUtil.fj(this);
    }

    private void connect() {
    }

    private void disconnect() {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent3MainThread(DJIVideoEvent dJIVideoEvent0) {
        this.updateVideoSignalState(dJIVideoEvent0);
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3MainThread(DataCameraEvent dataCameraEvent0) {
        if(dataCameraEvent0 == DataCameraEvent.ConnectOK) {
            this.cameraConnect();
            return;
        }
        if(dataCameraEvent0 == DataCameraEvent.ConnectLose) {
            this.cameraDisconnect();
        }
    }

    public void onEvent3MainThread(RcReceiveDataState rcReceiveDataState0) {
    }

    private void onRcConnectAbnormal() {
        if((ServiceManager.getInstance().isConnected()) && (ServiceManager.getInstance().isRemoteOK())) {
            this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemRcConnectError());
            this.warningStatusLogic.addItemToQueue(this.warningStatusLogic.getWarningStatusItemRemoteDisconnect());
        }
    }

    private void onRcConnectNormal() {
    }

    private void resetStatus() {
        if(ServiceManager.getInstance().isConnected()) {
            this.connect();
            if(DJIPackManager.getInstance().dpl()) {
                this.onRcConnectNormal();
            }
            else {
                this.onRcConnectAbnormal();
            }
            if(ServiceManager.getInstance().isRemoteOK()) {
                this.cameraConnect();
                return;
            }
            this.cameraDisconnect();
            return;
        }
        this.disconnect();
    }

    public void setup() {
    }

    private void updateVideoSignalState(DJIVideoEvent dJIVideoEvent0) {
    }
}

