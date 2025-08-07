package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;
import dji.midware.data.config.P3.DeviceType;

class UpRc001Collector extends UpAbstractParallelCollector {
    private DJIRequestDeviceCfg iVQ;
    private DJIUpCfgModel iVR;
    private boolean iVS;

    UpRc001Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpRc001Collector.1 implements DJIRequestCfgListener {
            final UpRc001Collector iVT;

            dji.dbox.upgrade.collectpacks.UpRc001Collector.1(UpRc001Collector upRc001Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
                UpRc001Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVT, true);
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc001Collector upRc001Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc001Collector upRc001Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc001Collector upRc001Collector0, DJIUpCfgModel dJIUpCfgModel0) {
        upRc001Collector0.iVR = dJIUpCfgModel0;
        return dJIUpCfgModel0;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc001Collector upRc001Collector0, boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOJ() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected void cOP() {
    }

    private void cPb() {
    }

    protected int getDeviceId() {
    }

    protected DeviceType getDeviceType() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected void resetStatus() {
        super.resetStatus();
        this.iVQ.resetStatus();
        this.iVS = false;
    }
}

