package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;

class UpWm330Collector extends UpAbstractCollector {
    private DJIRequestDeviceCfg iVX;
    private DJIUpCfgModel iVY;

    UpWm330Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpWm330Collector.1 implements DJIRequestCfgListener {
            final UpWm330Collector iWc;

            dji.dbox.upgrade.collectpacks.UpWm330Collector.1(UpWm330Collector upWm330Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
                this.iWc.iVY = dJIUpCfgModel0;
                DJIUpStatusHelper.tD(this.iWc.iVY.iWE);
                DJIUpConstants.LOGD(this.iWc.TAG, "getcfg flycVersion=");
                this.iWc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iWc.iVY);
                this.iWc.cOS();
                this.iWc.iVF.cPd();
            }
        }

    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    protected void cOP() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    protected void resetStatus() {
        super.resetStatus();
        this.iVX.resetStatus();
    }
}

