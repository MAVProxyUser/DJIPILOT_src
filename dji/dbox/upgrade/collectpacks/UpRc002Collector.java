package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;

class UpRc002Collector extends UpAbstractWifiCollector {
    private DJIUpCfgModel iVO;
    private DJIRequestDeviceCfg iVQ;
    private DJIUpCfgModel iVR;
    private boolean iVS;

    UpRc002Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpRc002Collector.1 implements DJIRequestCfgListener {
            final UpRc002Collector iVU;

            dji.dbox.upgrade.collectpacks.UpRc002Collector.1(UpRc002Collector upRc002Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
                UpRc002Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVU, true);
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc002Collector upRc002Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc002Collector upRc002Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc002Collector upRc002Collector0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpRc002Collector upRc002Collector0, boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    protected boolean cON() {
        return (super.cON()) && (this.iVS);
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    protected void cOP() {
    }

    private void cPb() {
    }

    private void cPe() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector
    protected void resetStatus() {
    }
}

