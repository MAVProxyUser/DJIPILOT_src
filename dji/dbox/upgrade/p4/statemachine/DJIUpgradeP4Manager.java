package dji.dbox.upgrade.p4.statemachine;

import android.content.Context;
import com.dji.frame.util.V_ActivityUtil;
import dji.data.upgrade.basic.DataUpgradeModuleInterface.DataUpgradeCheckAllFinish;
import dji.dbox.upgrade.p4.constants.DJIUpNotifyEvent;
import dji.dbox.upgrade.p4.interfaces.DJIUpDownloadArrayListeners;
import dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeStatusListener;
import dji.dbox.upgrade.p4.interfaces.UpdateUIListener;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.dbox.upgrade.strategy.UpgradeStrategyContext;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import dji.midware.interfaces.DJIDataCallBack;
import dji.publics.DJIObject.DJIObject;

public class DJIUpgradeP4Manager extends DJIObject {
    private static final String TAG;
    private DJIUpDownloadArrayListeners iXO;
    private DJIUpgradeStatusListener iYF;
    private DJIUpDownloadManager iYG;
    private DJIUpgradeStateMachine iYk;

    DJIUpgradeP4Manager(Context context0, UpgradeStrategyContext upgradeStrategyContext0) {
        this.iXO = new DJIUpDownloadArrayListeners();
        this.iYk = new DJIUpgradeStateMachine(context0, upgradeStrategyContext0);
        this.iYk.setDbg(V_ActivityUtil.IIllllllll(context0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
        DJIUpStatusHelper.px(false);
        DJIUpStatusHelper.cRr().Wwwwwwwwwwwwwwwwwwwwwwwww(dJIUpListElement0);
        this.pq(true);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadListener dJIUpDownloadListener0) {
        this.iXO.remove(dJIUpDownloadListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeListener dJIUpgradeListener0) {
    }

    static DJIUpgradeStateMachine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeP4Manager dJIUpgradeP4Manager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDownloadListener dJIUpDownloadListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeListener dJIUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStatusListener dJIUpgradeStatusListener0) {
        this.iYF = dJIUpgradeStatusListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateUIListener updateUIListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeReDoEvent upgradeReDoEvent0) {
    }

    public void bGg() {
    }

    public void cPL() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager.1 implements DJIDataCallBack {
            final DJIUpgradeP4Manager iYH;

            dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager.1(DJIUpgradeP4Manager dJIUpgradeP4Manager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void cQe() {
        DJIUpStatusHelper.px(true);
        for(Object object0: DJIUpStatusHelper.cRq()) {
            DJIUpStatus dJIUpStatus0 = (DJIUpStatus)object0;
            if(!dJIUpStatus0.Gi()) {
                continue;
            }
            dJIUpStatus0.cPq();
        }
        this.pq(false);
    }

    public void cQf() {
    }

    public void cQg() {
    }

    public void init() {
    }

    public boolean isUpgrading() {
        return (this.iYk.isUpgrading()) || (DJIUpStatusHelper.Gb());
    }

    public void kF(boolean z) {
        this.iYk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((z ? DJIUpgradeCompleteReason.Success : DJIUpgradeCompleteReason.Failure));
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onCreate() {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onDestroy() {
    }

    public void onEvent3BackgroundThread(DataUpgradeCheckAllFinish dataUpgradeModuleInterface$DataUpgradeCheckAllFinish0) {
    }

    public void onEvent3BackgroundThread(DJIUpNotifyEvent dJIUpNotifyEvent0) {
    }

    public void onEvent3BackgroundThread(DJIUpP4Event dJIUpgradeService$DJIUpP4Event0) {
    }

    private void pq(boolean z) {
    }

    void tz(String s) {
    }

    class dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager.2 {
        static final int[] iYq;

        static {
        }
    }

}

