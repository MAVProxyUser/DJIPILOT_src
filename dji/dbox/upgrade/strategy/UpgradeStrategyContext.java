package dji.dbox.upgrade.strategy;

import dji.dbox.upgrade.collectpacks.UpCollectorListener;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.constants.DJIUpNotifyEvent;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine;
import dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector.UpDeviceInfoCollectListener;
import dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.util.DJIEventBusUtil;

public class UpgradeStrategyContext implements UpCollectorListener, UpDeviceInfoCollectListener {
    private static final String TAG;
    private DJIUpgradeStateMachine iYk;
    private DJIUpDeviceType jbY;
    private DJIUpDeviceType jbZ;
    private UpDeviceInfoCollector jcw;
    private AbstractStrategy jcx;
    private DJIUpDeviceType jcy;

    public void Wwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    @Override  // dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector$UpDeviceInfoCollectListener
    public void Wwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    @Override  // dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector$UpDeviceInfoCollectListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, DJIUpDeviceType dJIUpDeviceType0, DJIUpDeviceType dJIUpDeviceType1) {
    }

    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
    public void cPc() {
        this.iYk.cQp();
        DJIEventBusUtil.getDefault().post(DJIUpNotifyEvent.CollectComplete);
        DJIUpStatusHelper.Wwwwww(false, "UpgradeStrategyContext onStrategyCollectListOver");
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
    public void cPd() {
        this.iYk.cQr();
    }

    public void cQD() {
    }

    @Override  // dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector$UpDeviceInfoCollectListener
    public void cQK() {
    }

    public void cQq() {
        this.iYk.cQq();
    }

    private boolean cRH() {
    }

    public void cRT() {
    }

    public void cRU() {
        this.jcw.cQE();
    }

    public void cRV() {
    }

    public boolean cRW() {
        return this.jbY == null && this.jbZ == null;
    }

    public void reset() {
    }
}

