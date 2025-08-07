package dji.dbox.upgrade.p4.interfaces;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import java.util.concurrent.CopyOnWriteArrayList;

public class DJIUpgradeArrayListeners extends CopyOnWriteArrayList implements DJIUpgradeListener {
    private static final long serialVersionUID;

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onCollectDeviceCfgComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onCollectFail(String s) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onCollectProductTypeComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onCollectProductTypeStart() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onCollectVersionComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onCollectVersionStart() {
        for(Object object0: this) {
            DJIUpgradeListener dJIUpgradeListener0 = (DJIUpgradeListener)object0;
            if(dJIUpgradeListener0 == null) {
                continue;
            }
            dJIUpgradeListener0.onCollectVersionStart();
        }
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUpgradeComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUpgradeFail(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUpgradeProgress(String s, int v) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUploadComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUploadFail(UploadFailReason dJIUpgradeListener$UploadFailReason0, Ccode ccode0) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUploadProgress(int v) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onUploadStart() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onWaitTimeout() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onZipComplete() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onZipFail() {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onZipProgress(int v) {
    }

    @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
    public void onZipStart() {
        for(Object object0: this) {
            DJIUpgradeListener dJIUpgradeListener0 = (DJIUpgradeListener)object0;
            if(dJIUpgradeListener0 == null) {
                continue;
            }
            dJIUpgradeListener0.onZipStart();
        }
    }
}

