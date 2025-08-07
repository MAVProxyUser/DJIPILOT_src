package com.dji.industry.pilot.upgrade;

import android.content.Context;
import android.content.DialogInterface;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeStateModel;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.flightcontroller.MotorStartFailedState;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpNotifyEvent;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import dji.midware.util.DJIEventBusUtil;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class FirmwareForceUpgradeLogic implements KeyView {
    static final class HOLDER {
        private static FirmwareForceUpgradeLogic grU;

        static {
        }

        static FirmwareForceUpgradeLogic bFr() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UpgradeTypeForLock extends Enum {
        public static final enum UpgradeTypeForLock NO;
        public static final enum UpgradeTypeForLock NOTHING;
        public static final enum UpgradeTypeForLock NOW;
        private static final UpgradeTypeForLock[] grV;

        static {
        }

        private UpgradeTypeForLock(String s, int v) {
        }

        public static UpgradeTypeForLock valueOf(String s) {
        }

        public static UpgradeTypeForLock[] values() {
        }
    }

    private static final String TAG;
    private SimpleDialog dUG;
    UpgradeCheckStateController dex;
    FirmwareUpgradeRepository dfZ;
    private KeyPresenter drg;
    private DJIKey dtW;
    private DJIKey dzJ;
    private boolean dzK;
    private MotorStartFailedState eUC;
    private UpgradeTypeForLock grN;
    private Disposable grO;
    private DJIKey grP;
    private DJIKey grQ;
    private boolean grR;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    private FirmwareForceUpgradeLogic() {
    }

    FirmwareForceUpgradeLogic(com.dji.industry.pilot.upgrade.FirmwareForceUpgradeLogic.1 firmwareForceUpgradeLogic$10) {
    }

    private static void I(Throwable throwable0) throws Exception {
    }

    private void Illl(Long long0) throws Exception {
    }

    private void Illlllllllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illllllllllllllllllllllllll(DialogInterface dialogInterface0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        if((ProductTypeUtils.bOO()) && !this.dzK) {
            DJIUpConstants.LOGD("FirmwareForceUpgradeLogic", "newHandleLockTypeLocked state=" + firmwareUpgradeStateCheckInfo0.eez());
            this.grN = UpgradeTypeForLock.NOTHING;
            boolean z = firmwareUpgradeStateCheckInfo0.eez() == UpgradeFirmwareState.NEED_FORCE_UPDATE;
            if(z) {
                this.grN = UpgradeTypeForLock.NOW;
                if(!this.grR) {
                    this.aWY();
                }
            }
            if(!z && (firmwareUpgradeStateCheckInfo0.eez() == UpgradeFirmwareState.NEED_UPDATE || firmwareUpgradeStateCheckInfo0.eez() == UpgradeFirmwareState.UP_TO_DATE)) {
                this.grN = UpgradeTypeForLock.NO;
            }
            this.bFl();
            DJIUpConstants.LOGD("FirmwareForceUpgradeLogic", " isNeedLock = " + z + " mLockTyp=" + this.grN);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateModel firmwareUpgradeStateModel0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeStateModel0.aia());
    }

    public void aWY() {
        if(!MultiRcManager.getInstance().Gz()) {
            return;
        }
        if(ProductTypeUtils.bOO()) {
            this.bFn();
            return;
        }
        this.bFm();
    }

    private void bFk() {
    }

    private void bFl() {
    }

    private void bFm() {
    }

    private void bFn() {
    }

    private boolean bFo() {
    }

    public UpgradeTypeForLock bFp() {
    }

    public boolean bFq() {
    }

    private static void cD(Boolean boolean0) throws Exception {
    }

    public void destroy() {
    }

    public static FirmwareForceUpgradeLogic getInstance() {
        return HOLDER.bFr();
    }

    private void ky(boolean z) {
    }

    public static void lambda$-nZYNqi1Yheq4UngggtwppWRNDY(FirmwareForceUpgradeLogic firmwareForceUpgradeLogic0, FirmwareUpgradeStateModel firmwareUpgradeStateModel0) {
    }

    public static void lambda$1eaJOMFu3IzLYPf7u07AF9NwbgM(FirmwareForceUpgradeLogic firmwareForceUpgradeLogic0, Long long0) {
        firmwareForceUpgradeLogic0.Illl(long0);
    }

    public static void lambda$BE6yRbKx9feKvXi-8xsLebbdPg8(FirmwareForceUpgradeLogic firmwareForceUpgradeLogic0, DialogInterface dialogInterface0) {
    }

    public static void lambda$TZz4NEeoEuueus_x765XGqT6Z5w(FirmwareForceUpgradeLogic firmwareForceUpgradeLogic0, DialogInterface dialogInterface0) {
    }

    public static void lambda$bfr1AA6qTc_X1RvCxUKo8yHLcrA(Throwable throwable0) {
    }

    public static void lambda$djz87DLE8gNiYFzkl5Lx4jFvTig(Context context0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$mhrBAZ5KLCIoKjxxsl4v4bHrHjo(Boolean boolean0) {
    }

    public void onEvent3BackgroundThread(DJIUpNotifyEvent dJIUpNotifyEvent0) {
    }

    public void start() {
        DJIEventBusUtil.register(this);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.grP = FlightControllerKey.create("MotorStartFailedState");
        this.grQ = FlightControllerKey.create("LockMotors");
        this.dtW = ProductKey.create("Connection");
        this.dzJ = FlightControllerKey.create("AreMotorsOn");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.grP);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtW);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dzJ);
        this.drg.onStart();
        this.mCompositeDisposable = new CompositeDisposable();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dex.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ComponentType[]{ComponentType.AIRCRAFT, ComponentType.REMOTE_CONTROLLER, ComponentType.CAMERA}).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FirmwareForceUpgradeLogic.-nZYNqi1Yheq4UngggtwppWRNDY(this)));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.upgrade.FirmwareForceUpgradeLogic.1 {
        static final int[] grS;
        static final int[] grT;

        static {
        }
    }

}

