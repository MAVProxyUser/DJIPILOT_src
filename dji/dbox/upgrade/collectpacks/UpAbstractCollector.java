package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.gson.reflect.TypeToken;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

abstract class UpAbstractCollector extends UpBaseCollector {
    protected String TAG;
    private final Context context;
    private Handler handler;
    private HandlerThread handlerThread;
    private ArrayList iVg;
    private Timer iVh;
    private boolean iVi;
    private boolean iVj;
    private boolean iVk;
    private boolean iVl;
    private int iVm;
    private int iVn;
    private int iVo;
    private boolean iVp;
    protected String iVq;
    protected ArrayList iVr;
    private List list;

    public UpAbstractCollector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {

        class dji.dbox.upgrade.collectpacks.UpAbstractCollector.6 extends AjaxCallBack {
            final UpAbstractCollector iVs;
            final DJIUpListElement iVw;

            dji.dbox.upgrade.collectpacks.UpAbstractCollector.6(UpAbstractCollector upAbstractCollector0, DJIUpListElement dJIUpListElement0) {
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

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
        upAbstractCollector0.cancelTimer();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
        return upAbstractCollector0.list;
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0, int v) {
        upAbstractCollector0.iVm = v;
        return v;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0, List list0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpAbstractCollector upAbstractCollector0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel dJIUpCfgModel0) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOJ() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public ArrayList cOK() {
    }

    private void cOL() {
    }

    protected void cOM() {
    }

    protected boolean cON() {
    }

    private void cOO() {

        class dji.dbox.upgrade.collectpacks.UpAbstractCollector.2 extends TimerTask {
            final UpAbstractCollector iVs;

            dji.dbox.upgrade.collectpacks.UpAbstractCollector.2(UpAbstractCollector upAbstractCollector0) {
            }

            @Override
            public void run() {

                class dji.dbox.upgrade.collectpacks.UpAbstractCollector.2.1 implements Comparator {
                    final dji.dbox.upgrade.collectpacks.UpAbstractCollector.2 iVt;

                    dji.dbox.upgrade.collectpacks.UpAbstractCollector.2.1() {
                        dji.dbox.upgrade.collectpacks.UpAbstractCollector.2.this = upAbstractCollector$20;
                        super();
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

    private int cOQ() {
    }

    private boolean cOR() {
        return false;
    }

    protected void cOS() {

        class dji.dbox.upgrade.collectpacks.UpAbstractCollector.3 implements DJIDataCallBack {
            final UpAbstractCollector iVs;
            final DataCommonGetVersion iVu;

            dji.dbox.upgrade.collectpacks.UpAbstractCollector.3(UpAbstractCollector upAbstractCollector0, DataCommonGetVersion dataCommonGetVersion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJIUpConstants.LOGD(this.iVs.TAG, "getVers verIndex=" + UpAbstractCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVs) + " " + this.iVu.getDeviceType() + " " + this.iVu.getModelId() + " suc");
                UpAbstractCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVs);
                this.iVs.next();
            }
        }

    }

    private void cOT() {
    }

    private void cOU() {

        class dji.dbox.upgrade.collectpacks.UpAbstractCollector.4 extends AjaxCallBack {
            final UpAbstractCollector iVs;

            dji.dbox.upgrade.collectpacks.UpAbstractCollector.4(UpAbstractCollector upAbstractCollector0) {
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
                final UpAbstractCollector iVs;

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

                    class dji.dbox.upgrade.collectpacks.UpAbstractCollector.5.1 extends TypeToken {
                        final dji.dbox.upgrade.collectpacks.UpAbstractCollector.5 iVv;

                        dji.dbox.upgrade.collectpacks.UpAbstractCollector.5.1(dji.dbox.upgrade.collectpacks.UpAbstractCollector.5 upAbstractCollector$50) {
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

    protected void cOW() {
        int v = this.list.size();
        for(int v1 = 0; v1 < v; ++v1) {
            DJIUpListElement dJIUpListElement0 = (DJIUpListElement)this.list.get(v1);
            if(dJIUpListElement0.isDeprecated()) {
                this.list.remove(dJIUpListElement0);
                --v;
                --v1;
            }
        }
    }

    private void cOX() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpBaseCollector
    public void cOy() {
    }

    private void cancelTimer() {
    }

    private void next() {
    }

    protected void resetStatus() {

        class dji.dbox.upgrade.collectpacks.UpAbstractCollector.1 implements Handler.Callback {
            final UpAbstractCollector iVs;

            dji.dbox.upgrade.collectpacks.UpAbstractCollector.1(UpAbstractCollector upAbstractCollector0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                if(message0.what == 0) {
                    UpAbstractCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVs);
                    if(UpAbstractCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVs) < UpAbstractCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iVs).size() && (ServiceManager.getInstance().isConnected())) {
                        this.iVs.cOS();
                    }
                }
                return false;
            }
        }

    }
}

