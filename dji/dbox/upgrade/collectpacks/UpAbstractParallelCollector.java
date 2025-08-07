package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

abstract class UpAbstractParallelCollector extends UpBaseCollector {
    protected String TAG;
    private final Context context;
    private Timer iVh;
    private boolean iVi;
    private boolean iVk;
    private boolean iVl;
    private int iVm;
    private boolean iVp;
    protected ArrayList iVr;
    private List list;

    UpAbstractParallelCollector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
        try {
            this.iVE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new AjaxCallBack(dJIUpListElement0) {
                final DJIUpListElement iVw;
                final UpAbstractParallelCollector iVx;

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
            }, dJIUpListElement0.product_version);
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            DJIUpConstants.LOGD(this.TAG, "getCfg from server --onFailure " + unsupportedEncodingException0.getMessage());
            this.cOX();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0) {
        upAbstractParallelCollector0.cOW();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0, int v) {
        upAbstractParallelCollector0.iVm = v;
        return v;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0, DJIUpStatus dJIUpStatus0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus dJIUpStatus0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractParallelCollector upAbstractParallelCollector0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public ArrayList cOK() {
        return this.iVr;
    }

    protected boolean cON() {
    }

    private void cOO() {
        DJIUpConstants.LOGD(this.TAG, "***************************************" + DJIUpStatusHelper.cRc() + "******************************************");
        this.cOP();
        this.cOT();
        DJIUpConstants.LOGD(this.TAG, "***************************************" + DJIUpStatusHelper.cRc() + "******************************************");
        if(this.iVh == null) {
            this.iVh = new Timer("UpAbstractParallelCollector");
            this.iVh.schedule(new TimerTask() {
                final UpAbstractParallelCollector iVx;

                {
                    UpAbstractParallelCollector.this = upAbstractParallelCollector0;
                    super();
                }

                @Override
                public void run() {

                    class dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.1.1 implements Comparator {
                        final dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.1 iVy;

                        dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.1.1(dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.1 upAbstractParallelCollector$10) {
                        }

                        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0, DJIUpListElement dJIUpListElement1) {
                        }

                        @Override
                        public int compare(Object object0, Object object1) {
                            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIUpListElement)object0), ((DJIUpListElement)object1));
                        }
                    }

                }
            }, 0L, 1000L);
        }
    }

    protected void cOP() {
    }

    private void cOT() {
    }

    private void cOU() {

        class dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.2 extends AjaxCallBack {
            final UpAbstractParallelCollector iVx;

            dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.2(UpAbstractParallelCollector upAbstractParallelCollector0) {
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

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void cOV() {
        if(!this.iVi) {
            return;
        }
        try {
            this.iVE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new AjaxCallBack() {
                final UpAbstractParallelCollector iVx;

                @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                public void onFailure(Throwable throwable0, int v, String s) {
                    UpAbstractParallelCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVx, true);
                    DJIUpConstants.LOGD(this.iVx.TAG, "getServerCFG -- onFailure " + s);
                }

                @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                public void onLoading(long v, long v1) {
                }

                @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                public void onStart(boolean z) {
                }

                @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                public void onSuccess(Object object0) {
                }

                public void onSuccess(String s) {

                    class dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.3.1 extends TypeToken {
                        final dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.3 iVz;

                        dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.3.1(dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector.3 upAbstractParallelCollector$30) {
                        }
                    }

                }
            });
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            DJIUpConstants.LOGD(this.TAG, "getServerCFG --" + unsupportedEncodingException0.getMessage());
            this.iVk = true;
        }
    }

    private void cOW() {
    }

    private void cOX() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOy() {
        synchronized(this) {
            this.resetStatus();
            this.cOO();
        }
    }

    private void cancelTimer() {
    }

    protected void resetStatus() {
    }
}

