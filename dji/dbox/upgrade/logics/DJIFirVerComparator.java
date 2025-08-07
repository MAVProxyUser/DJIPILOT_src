package dji.dbox.upgrade.logics;

import android.content.Context;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.DJIRequestCfgListener;
import dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg;

public class DJIFirVerComparator {
    public interface Callback {
        void GU();

        void kC(boolean arg1);
    }

    private static final String TAG;
    private DJIUpStatus iVG;
    private DJIRequestDeviceCfg iWf;
    private Callback iWg;
    private DJIRequestCfgListener iWh;
    private int retryTimes;

    public DJIFirVerComparator(Context context0, Callback dJIFirVerComparator$Callback0) {
    }

    static DJIRequestDeviceCfg Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFirVerComparator dJIFirVerComparator0) {
        return dJIFirVerComparator0.iWf;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFirVerComparator dJIFirVerComparator0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFirVerComparator dJIFirVerComparator0) {
    }

    static DJIUpStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFirVerComparator dJIFirVerComparator0) {
        return dJIFirVerComparator0.iVG;
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFirVerComparator dJIFirVerComparator0) {
    }

    public void start() {

        class dji.dbox.upgrade.logics.DJIFirVerComparator.2 implements Runnable {
            final DJIFirVerComparator iWi;

            dji.dbox.upgrade.logics.DJIFirVerComparator.2(DJIFirVerComparator dJIFirVerComparator0) {
            }

            @Override
            public void run() {
            }
        }

    }

    class dji.dbox.upgrade.logics.DJIFirVerComparator.1 implements DJIRequestCfgListener {
        final DJIFirVerComparator iWi;

        dji.dbox.upgrade.logics.DJIFirVerComparator.1(DJIFirVerComparator dJIFirVerComparator0) {
        }

        @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
        public void GU() {
        }

        @Override  // dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg$DJIRequestCfgListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
        }
    }

}

