package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;
import dji.midware.data.config.P3.DeviceType;

abstract class UpRcParallelCollector extends UpAbstractParallelCollector {
    private DJIRequestDeviceCfg iVQ;
    private DJIUpCfgModel iVR;
    private boolean iVV;

    UpRcParallelCollector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpRcParallelCollector.1 implements DJIRequestCfgListener {
            final UpRcParallelCollector iVW;

            dji.dbox.upgrade.collectpacks.UpRcParallelCollector.1(UpRcParallelCollector upRcParallelCollector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRcParallelCollector upRcParallelCollector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRcParallelCollector upRcParallelCollector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRcParallelCollector upRcParallelCollector0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRcParallelCollector upRcParallelCollector0, boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public void aD(boolean z) {
        this.iVQ.cancel();
        this.resetStatus();
        super.aD(z);
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOJ() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected void cOP() {
    }

    private void cPb() {
    }

    protected abstract int getDeviceId();

    protected abstract DeviceType getDeviceType();

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected void resetStatus() {
        super.resetStatus();
        this.iVQ.resetStatus();
        this.iVV = false;
    }
}

