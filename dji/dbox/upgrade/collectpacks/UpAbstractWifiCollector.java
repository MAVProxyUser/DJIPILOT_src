package dji.dbox.upgrade.collectpacks;

import android.os.HandlerThread;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel.DJIFirmwareGroup;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.data.manager.P3.ServiceManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

abstract class UpAbstractWifiCollector extends UpBaseCollector {
    protected String TAG;
    private HandlerThread handlerThread;
    private ArrayList iVg;
    private Timer iVh;
    private boolean iVi;
    private boolean iVk;
    private boolean iVl;
    private int iVm;
    private int iVn;
    private int iVo;
    private boolean iVp;
    private String iVq;
    private ArrayList iVr;
    private List list;

    public UpAbstractWifiCollector(DJIUpDeviceType dJIUpDeviceType0) {
        super(dJIUpDeviceType0);
        this.TAG = this.getClass().getSimpleName();
        this.iVg = new ArrayList();
        this.iVi = true;
        this.iVk = false;
        this.iVl = false;
        this.iVm = 0;
        this.iVn = 0;
        this.iVo = 0;
        this.iVp = false;
        this.iVq = "";
        this.iVr = new ArrayList();
        this.handlerThread = new HandlerThread("UpAbstractCollector");
        this.handlerThread.start();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractWifiCollector upAbstractWifiCollector0) {
        return upAbstractWifiCollector0.iVl;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractWifiCollector upAbstractWifiCollector0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractWifiCollector upAbstractWifiCollector0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void aD(boolean z) {
        this.iVi = false;
        Timer timer0 = this.iVh;
        if(timer0 != null) {
            timer0.cancel();
            this.iVh = null;
        }
        if(z) {
            this.handlerThread.quit();
        }
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOJ() {
        if(!DJIUpStatusHelper.Gy()) {
            if(DJIUpStatusHelper.cRd()) {
                this.iVr.add(DJIFirmwareGroup.AC);
                this.iVq = "";
            }
        }
        else if(ServiceManager.getInstance().isRemoteOK()) {
            this.iVr.add(DJIFirmwareGroup.RC);
            this.iVr.add(DJIFirmwareGroup.AC);
            this.iVr.add(DJIFirmwareGroup.GL);
            this.iVq = "ALL";
        }
        else {
            this.iVr.add(DJIFirmwareGroup.RC);
            this.iVr.add(DJIFirmwareGroup.AC);
            this.iVq = "RC";
        }
        DJIUpConstants.LOGD("", "initFirmwareGroup groupKey=" + this.iVq);
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public ArrayList cOK() {
    }

    protected boolean cON() {
    }

    private void cOO() {

        class dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector.1 extends TimerTask {
            final UpAbstractWifiCollector iVA;

            dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector.1(UpAbstractWifiCollector upAbstractWifiCollector0) {
            }

            @Override
            public void run() {

                class dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector.1.1 implements Comparator {
                    final dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector.1 iVB;

                    dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector.1.1(dji.dbox.upgrade.collectpacks.UpAbstractWifiCollector.1 upAbstractWifiCollector$10) {
                    }

                    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, DJIUpListElement dJIUpListElement1) {
                    }

                    @Override
                    public int compare(Object object0, Object object1) {
                    }
                }

            }
        }

    }

    protected void cOP() {
    }

    private void cOY() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOy() {
        this.resetStatus();
        this.cOJ();
        this.cOO();
    }

    private void cancelTimer() {
    }

    protected void resetStatus() {
        this.iVG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        this.iVp = false;
        this.iVk = false;
        this.iVl = false;
        this.iVo = 0;
        this.iVm = 0;
        this.iVn = 0;
        this.list = null;
        this.iVi = true;
    }
}

