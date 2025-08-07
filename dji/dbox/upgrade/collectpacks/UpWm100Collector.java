package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;

class UpWm100Collector extends UpAbstractWifiCollector {
    private DJIRequestDeviceCfg iVX;
    private DJIUpCfgModel iVY;

    UpWm100Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpWm100Collector.1 implements DJIRequestCfgListener {
            final UpWm100Collector iVZ;

            dji.dbox.upgrade.collectpacks.UpWm100Collector.1() {
                UpWm100Collector.this = upWm100Collector0;
                super();
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
            }
        }

    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm100Collector upWm100Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm100Collector upWm100Collector0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    protected void cOP() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    protected void resetStatus() {
        super.resetStatus();
        this.iVX.resetStatus();
    }
}

