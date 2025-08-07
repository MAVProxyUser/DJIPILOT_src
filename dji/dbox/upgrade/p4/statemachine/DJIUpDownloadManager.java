package dji.dbox.upgrade.p4.statemachine;

import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.interfaces.DJIUpDownloadArrayListeners;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel.DJIUpModule;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

class DJIUpDownloadManager {
    private String TAG;
    private int cMa;
    private final DJIUpgradeP4Manager iXM;
    private List iXN;
    private DJIUpDownloadArrayListeners iXO;
    private ArrayList iXP;
    private ArrayList iXQ;
    private boolean iXR;
    private int iXS;
    private int iXT;
    private int iXU;
    private volatile AtomicLong iXV;

    public DJIUpDownloadManager(DJIUpgradeP4Manager dJIUpgradeP4Manager0) {
    }

    private void Ox() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static DJIUpDownloadArrayListeners Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static AtomicLong Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0, int v) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0, DJIUpDeviceType dJIUpDeviceType0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadManager dJIUpDownloadManager0, boolean z) {
        dJIUpDownloadManager0.iXR = z;
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadArrayListeners dJIUpDownloadArrayListeners0, boolean z) {
    }

    private void cOv() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpDownloadManager.2 extends AjaxCallBack {
            final DJIUpDownloadManager iXW;
            private long iXX;
            final DJIUpStatus iXY;
            final DJIUpModule iXZ;
            final DJIUpDeviceType iYa;

            dji.dbox.upgrade.p4.statemachine.DJIUpDownloadManager.2(DJIUpDownloadManager dJIUpDownloadManager0, DJIUpStatus dJIUpStatus0, DJIUpModule dJIUpCfgModel$DJIUpModule0, DJIUpDeviceType dJIUpDeviceType0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            public void onSuccess(File file0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cPH() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpDownloadManager.1 implements Runnable {
            final DJIUpDownloadManager iXW;

            dji.dbox.upgrade.p4.statemachine.DJIUpDownloadManager.1() {
                DJIUpDownloadManager.this = dJIUpDownloadManager0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void cPI() {
    }

    private void cPJ() {
    }

    private boolean isOffline() {
    }

    private void resetDownload() {
    }
}

