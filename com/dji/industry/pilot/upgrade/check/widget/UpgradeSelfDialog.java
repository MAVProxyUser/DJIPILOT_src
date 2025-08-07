package com.dji.industry.pilot.upgrade.check.widget;

import android.content.Context;
import android.content.DialogInterface;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.homepage.HomeActivity;
import com.dji.industry.pilot.manualflight.SlidingConfirmDialog.OnSlidingConfirmChangeListener;
import com.dji.industry.pilot.manualflight.SlidingConfirmDialog;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.Navigator;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.RequestDevice;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeService;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.RemoteControllerKey;

public class UpgradeSelfDialog extends SlidingConfirmDialog {
    private static final String TAG;
    private static boolean gtn;
    private static long gto;
    private static final int gtp;

    public UpgradeSelfDialog(Context context0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {

        class com.dji.industry.pilot.upgrade.check.widget.UpgradeSelfDialog.1 implements OnSlidingConfirmChangeListener {
            final RequestDevice gtq;
            final UpgradeSelfDialog gtr;

            com.dji.industry.pilot.upgrade.check.widget.UpgradeSelfDialog.1(UpgradeSelfDialog upgradeSelfDialog0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.SlidingConfirmDialog$OnSlidingConfirmChangeListener
            public void dq(boolean z) {
            }

            @Override  // com.dji.industry.pilot.manualflight.SlidingConfirmDialog$OnSlidingConfirmChangeListener
            public void onCancelClicked() {
            }
        }

    }

    public static boolean Wwwwwww(boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
        UpgradeLog.LOGD("UpgradeSelfDialog", "确认一致性升级 " + dJICompatibilityUpgradeManager$RequestDevice0);
        if(GlobalParamsManager.getInstance().bNF()) {
            this.mSlidingSeekBar.setProgress(0);
            ToastBox.iT(0x7F111C7B);  // string:slave_mode_not_support_upgrade "Updates unavailable in Secondary remote controller. 
                                      // Switch to Primary remote controller and try again"
            return;
        }
        UpgradeSelfManager.getInstance().kG(true);
        DJIUpgradeService.getInstance().cQh().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJICompatibilityUpgradeManager$RequestDevice0);
        this.dismiss();
        if(!(Navigator.getCurrentActivity() instanceof HomeActivity)) {
            Navigator.ar(this.getContext());
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeSelfDialog upgradeSelfDialog0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0, DialogInterface dialogInterface0) {
    }

    private static boolean bGL() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
        super.dismiss();
        UpgradeSelfDialog.gto = System.currentTimeMillis();
    }

    private static String kH(boolean z) {
        if(KeyManager.getInstance() == null) {
            return null;
        }
        if(z) {
            RemoteControllerKey remoteControllerKey0 = RemoteControllerKey.create("SerialNumber");
            return (String)KeyManager.getInstance().getValue(remoteControllerKey0);
        }
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("SerialNumber");
        return (String)KeyManager.getInstance().getValue(flightControllerKey0);
    }

    public static void kI(boolean z) {
    }

    public static void lambda$U5p81QkeoQaNaS_97ifoTS06Zpc(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0, DialogInterface dialogInterface0) {
        UpgradeSelfDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJICompatibilityUpgradeManager$RequestDevice0, dialogInterface0);
    }

    @Override  // com.dji.industry.pilot.manualflight.SlidingConfirmDialog
    public void show() {
    }
}

