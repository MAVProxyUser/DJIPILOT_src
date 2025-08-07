package dji.dbox.upgrade.p4.statemachine;

import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCommonControlUpgrade;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import dji.midware.data.model.P3.DataNotifyDisconnect;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.publics.DJIObject.DJIObject;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIUpProgressManager extends DJIObject {
    private String TAG;
    private Timer cou;
    private DataCommonControlUpgrade iUm;
    private DJIUpgradeStateMachine iYk;
    private DataCommonGetPushUpgradeStatus iYl;
    private float iYm;
    private DJIUpgradeCompleteReason iYn;
    private int mUpgradeProcess;
    private int timeout;

    public DJIUpProgressManager(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    private void Fw(int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpProgressManager dJIUpProgressManager0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpProgressManager dJIUpProgressManager0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpProgressManager dJIUpProgressManager0) {
    }

    static DJIUpgradeStateMachine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpProgressManager dJIUpProgressManager0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {

        class dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.3 implements DJIDataCallBack {
            final DJIUpProgressManager iYp;

            dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.3(DJIUpProgressManager dJIUpProgressManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIUpConstants.LOGE(DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp), "setControlCmd StopPush ccode+" + ccode0);
                this.iYp.iYn = null;
                DJIUpStatusHelper.py(false);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpProgressManager dJIUpProgressManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpProgressManager dJIUpProgressManager0, int v) {
    }

    private void cPL() {
    }

    private void cPM() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.1 extends TimerTask {
            final float iYo;
            final DJIUpProgressManager iYp;

            dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.1(DJIUpProgressManager dJIUpProgressManager0, float f) {
            }

            @Override
            public void run() {
                DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp);
                if(this.iYp.timeout <= 0) {
                    this.iYp.cancelTimer();
                    if(DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp) != null) {
                        DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp).cQf();
                        return;
                    }
                }
                else {
                    this.iYp.iYm = DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp) + this.iYo;
                    int v = Math.round(DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp));
                    DJIUpConstants.LOGE(DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp), "tmpProcess=" + DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp) + " mpgs=" + v + " mUpgradeProcess" + DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp));
                    if(v >= 100) {
                        v = 99;
                    }
                    DJIUpProgressManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYp, v);
                }
            }
        }

    }

    private static boolean cPN() {
        DJIUpStatus dJIUpStatus0 = DJIUpStatusHelper.cRr();
        if(dJIUpStatus0 != null) {
            DJIUpDeviceType dJIUpDeviceType0 = dJIUpStatus0.cPn();
            return dJIUpDeviceType0 != DJIUpDeviceType.wm240 && dJIUpDeviceType0 != DJIUpDeviceType.wm245 && dJIUpDeviceType0 != DJIUpDeviceType.wm246 && dJIUpDeviceType0 != DJIUpDeviceType.wm247 ? true : ServiceManager.getInstance().isConnected();
        }
        return true;
    }

    private void cPO() {
        this.iYk.Kkkk("固件校验中", 0);
    }

    private void cPP() {
        this.iYk.Kkkk("用户确认中", 0);
    }

    void cancelTimer() {
    }

    private void init() {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onCreate() {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onDestroy() {
        DJIEventBusUtil.getDefault().unregister(this);
    }

    public void onEvent3MainThread(DJIUpP4Event dJIUpgradeService$DJIUpP4Event0) {
    }

    public void onEvent3MainThread(DataCommonGetPushUpgradeStatus dataCommonGetPushUpgradeStatus0) {

        class dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.2 implements DJIDataCallBack {
            final DJIUpProgressManager iYp;

            dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.2(DJIUpProgressManager dJIUpProgressManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent3MainThread(DataNotifyDisconnect dataNotifyDisconnect0) {
        this.timeout = dataNotifyDisconnect0.getTimeout() * 2;
        if(this.timeout > DJIUpgradeService.iYL) {
            DJIUpgradeService.iYL = this.timeout;
        }
        else {
            this.timeout = DJIUpgradeService.iYL;
        }
        DJIUpConstants.LOGE(this.TAG, "notifyDisconnect timeout=" + this.timeout);
        this.cPM();
    }

    class dji.dbox.upgrade.p4.statemachine.DJIUpProgressManager.4 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataCommonGetPushUpgradeStatus$DJIUpgradeStep;
        static final int[] iYq;
        static final int[] iYr;

        static {
        }
    }

}

