package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;
import dji.dbox.upgrade.p4.utils.DJIUpGlassUtil;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;

class UpWm220Collector extends UpAbstractCollector {
    private DJIRequestDeviceCfg iVL;
    private DJIUpCfgModel iVM;
    private boolean iVN;
    private DJIUpCfgModel iVO;
    private DJIRequestDeviceCfg iVQ;
    private DJIUpCfgModel iVR;
    private boolean iVS;
    private DJIRequestDeviceCfg iVX;
    private DJIUpCfgModel iVY;
    private boolean iWa;

    UpWm220Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpWm220Collector.1 implements DJIRequestCfgListener {
            final UpWm220Collector iWb;

            dji.dbox.upgrade.collectpacks.UpWm220Collector.1(UpWm220Collector upWm220Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
                UpWm220Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iWb, dJIUpCfgModel0);
                DJIUpStatusHelper.tD(UpWm220Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iWb).iWE);
                DJIUpConstants.LOGD(this.iWb.TAG, "getcfg flycVersion=" + DJIUpStatusHelper.cRj());
                UpWm220Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iWb, true);
                UpWm220Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iWb);
            }
        }


        class dji.dbox.upgrade.collectpacks.UpWm220Collector.2 implements DJIRequestCfgListener {
            final UpWm220Collector iWb;

            dji.dbox.upgrade.collectpacks.UpWm220Collector.2(UpWm220Collector upWm220Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
            }
        }


        class dji.dbox.upgrade.collectpacks.UpWm220Collector.3 implements DJIRequestCfgListener {
            final UpWm220Collector iWb;

            dji.dbox.upgrade.collectpacks.UpWm220Collector.3() {
                UpWm220Collector.this = upWm220Collector0;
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

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0, boolean z) {
        upWm220Collector0.iVN = z;
        return z;
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0, DJIUpCfgModel dJIUpCfgModel0) {
        upWm220Collector0.iVR = dJIUpCfgModel0;
        return dJIUpCfgModel0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0, boolean z) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0) {
        return upWm220Collector0.iVY;
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm220Collector upWm220Collector0, boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    protected void cOM() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    protected boolean cON() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    protected void cOP() {
    }

    private void cPb() {
        synchronized(this) {
            if((this.iVS) && (this.iWa) && (this.iVN)) {
                this.cPe();
                if(this.iVO != null) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVO);
                    this.cOS();
                    this.cOM();
                }
            }
        }
    }

    private void cPe() {
        this.iVO = null;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVY);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVR);
        if(DJIUpGlassUtil.cRa()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVM);
        }
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    protected void resetStatus() {
    }
}

