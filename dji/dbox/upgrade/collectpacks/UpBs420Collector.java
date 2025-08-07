package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;
import java.util.ArrayList;

public class UpBs420Collector extends UpAbstractParallelCollector {
    private DJIRequestDeviceCfg iVH;
    private DJIUpCfgModel iVI;
    private boolean iVJ;

    UpBs420Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {

        class dji.dbox.upgrade.collectpacks.UpBs420Collector.1 implements DJIRequestCfgListener {
            final UpBs420Collector iVK;

            dji.dbox.upgrade.collectpacks.UpBs420Collector.1(UpBs420Collector upBs420Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void GU() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBs420Collector upBs420Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBs420Collector upBs420Collector0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBs420Collector upBs420Collector0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBs420Collector upBs420Collector0, boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOJ() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public ArrayList cOK() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected boolean cON() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected void cOP() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public void cOy() {
    }

    private void cPb() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    protected void resetStatus() {
    }
}

