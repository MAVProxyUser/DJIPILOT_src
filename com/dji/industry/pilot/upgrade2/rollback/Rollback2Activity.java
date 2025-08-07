package com.dji.industry.pilot.upgrade2.rollback;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnCheckedChanged;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.upgrade.rollback.widget.RollBackProgressBar;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import com.dji.industry.pilot.upgrade2.rollback.adapters.RollbackComponentAdapter.Callback;
import com.dji.industry.pilot.upgrade2.rollback.adapters.RollbackComponentAdapter;
import com.dji.industry.pilot.upgrade2.rollback.models.RollbackComponentModel;
import com.dji.industry.pilot.utils.PermissionUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class Rollback2Activity extends AppActivity implements View {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class FailStage extends Enum {
        public static final enum FailStage gCc;
        public static final enum FailStage gCd;
        public static final enum FailStage gCe;
        private static final FailStage[] gCf;

        static {
            FailStage.gCc = new FailStage("DOWNLOAD", 0);
            FailStage.gCd = new FailStage("TRANSFER", 1);
            FailStage.gCe = new FailStage("UPGRADE", 2);
            FailStage.gCf = new FailStage[]{FailStage.gCc, FailStage.gCd, FailStage.gCe};
        }

        private FailStage(String s, int v) {
            super(s, v);
        }

        public static FailStage valueOf(String s) {
        }

        public static FailStage[] values() {
        }
    }

    Presenter gBZ;
    private RollbackComponentAdapter gCa;
    private SimpleDialog gsj;
    private SimpleDialog gsk;
    private SimpleDialog gvN;
    private UpgradeViewModel gxF;
    private SimpleDialog gxw;
    TextView mAutoRepeatNote;
    Button mClearFirmwareBtn;
    RecyclerView mComponentRecyclerView;
    private CompositeDisposable mCompositeDisposable;
    ImageView mImgClose;
    RollBackProgressBar mPgbRb;
    TextView mReleaseNoteView;
    ToggleButton mRepeatEnableToggle;
    TextView mTvAcVersion;
    TextView mTvBsVersion;
    TextView mTvCameraVersion;
    TextView mTvCurVersion;
    TextView mTvGlVersion;
    TextView mTvOpt;
    TextView mTvProduct;
    TextView mTvSkyportV2Version;
    TextView mTvTip;
    TextView mTvXPortVersion;
    LinearLayout mUpgradeP4Layout;
    LinearLayout mUpgradeRepeatLL;

    private void Ill(DialogInterface dialogInterface0) {
    }

    private void Illl(DialogInterface dialogInterface0) {
    }

    private void Illlllllllllllll(DialogInterface dialogInterface0) {
    }

    private static void Lllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Llllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void Lllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
        this.gBZ.kS(true);
    }

    private void Llllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Lllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    public static Intent QQOOOO(Context context0) {
    }

    private static void Ssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwww(String s, boolean z) {
        if(this.mAutoRepeatNote.getVisibility() == 0) {
            if(z) {
                this.mAutoRepeatNote.append(s);
                return;
            }
            this.mAutoRepeatNote.setText(s);
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwww(boolean z, String s) {
        this.mTvXPortVersion.setVisibility((z ? 0 : 8));
        this.mTvXPortVersion.setText(this.getString(0x7F1117AF, new Object[]{s}) + "(X-Port)");  // string:rollback_current_version "Firmware Version: %1$s"
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwwwwwww(boolean z, String s) {
        this.mTvAcVersion.setVisibility((z ? 0 : 8));
        this.mTvAcVersion.setText(this.getString(0x7F1117AF, new Object[]{s}) + "(AC)");  // string:rollback_current_version "Firmware Version: %1$s"
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FailStage rollback2Activity$FailStage0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel upgradeViewModel0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void bFA() {
    }

    public void bFE() {
    }

    public void bFH() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void bFz() {
        if(this.gsj == null) {
            this.gsj = new Builder(this).fY(0x7F110102).gj(0x7F111FDF).gs(0x7F111F8B).ae(true).af(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.Rollback2Activity.4mbOnt3u5iCMUlVRFfTqSs_-B10.INSTANCE).QY();  // string:app_tip "Tips"
            this.gsj.setOnDismissListener(new -..Lambda.Rollback2Activity.S6YP7f79SoMp1qQnIWdEH0MqfEw(this));
        }
        if(this.gsj != null && !this.gsj.isShowing() && (this.mHasFocus)) {
            this.gsj.show();
        }
    }

    public void bHv() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void bJn() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void bMA() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void bMB() {
    }

    private void bMC() {
    }

    private void bMD() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void bMz() {
    }

    private void cW(Boolean boolean0) throws Exception {
    }

    private void cX(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.bMD();
            this.gBZ.bMG();
            return;
        }
        PermissionUtils.eW("没有存储权限，无法下载固件");
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void de(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void kP(String s) {
    }

    public void kR(String s) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, FailStage.gCc);
    }

    public void kT(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void kU(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void lJ(String s) {
        new Builder(this).Kkkkkkkkk(s).ad(false).gs(0x7F1100F4).QZ();  // string:app_ok "OK"
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void lO(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$View
    public void lP(String s) {
        this.mTvTip.setText(s);
    }

    public void lQ(String s) {
    }

    public static void lambda$-YSyt7zSjmGSkOycmscVpjVdCqc(Rollback2Activity rollback2Activity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$4mbOnt3u5iCMUlVRFfTqSs_-B10(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$BrzMdoMuV73k7UYgdob4wPQSnN8(Rollback2Activity rollback2Activity0, Boolean boolean0) {
    }

    public static void lambda$H8PYSNueZVjZOeUeCE0oGrvMTcI(Rollback2Activity rollback2Activity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$Px3DwX_w2CeoJywcwpFpv0XlNFo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$S6YP7f79SoMp1qQnIWdEH0MqfEw(Rollback2Activity rollback2Activity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$_lxpR90IVgg6YhrCFLywFWk90s4(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$a5EWFwbVoPxs_obKa0zQ2d8gz4o(Rollback2Activity rollback2Activity0, String s, DialogInterface dialogInterface0) {
    }

    public static void lambda$oyew162bzfo_ZkVHTKjJY-JKC0I(Rollback2Activity rollback2Activity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$w5-qY8Ov65cXJJgVp0FZxoOrTOU(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$xT_MXBppsoTyOxCqz9OKNAF1zjQ(Rollback2Activity rollback2Activity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @OnCheckedChanged({0x7F0A0EEC})  // id:switch_upgrade_auto_repeat
    public void onCheckAutoRepeat(CompoundButton compoundButton0, boolean z) {
        this.gBZ.ld(z);
    }

    @OnClick({0x7F0A027B})  // id:clear_firmware_btn
    public void onClickClearFirmware(android.view.View view0) {
        this.gBZ.bME();
    }

    public void onClickClose(android.view.View view0) {
    }

    public void onClickStartUpgrade(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.1 implements Callback {
            final Rollback2Activity gCb;

            com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.1(Rollback2Activity rollback2Activity0) {
            }

            @Override  // com.dji.industry.pilot.upgrade2.rollback.adapters.RollbackComponentAdapter$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, UpElement upElement0) {
            }

            @Override  // com.dji.industry.pilot.upgrade2.rollback.adapters.RollbackComponentAdapter$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onResume() {
        super.onResume();
    }

    public void vZ(int v) {
    }

    public void wI(int v) {
    }

    private int wJ(int v) {
        UpgradeViewModel upgradeViewModel0 = this.gxF;
        int v1 = 0;
        if(upgradeViewModel0 == null) {
            return 0;
        }
        if(upgradeViewModel0.bMu() == UpgradeViewState.DOWNLOADING) {
            return (int)(((float)v) / 300.0f * 100.0f);
        }
        if(this.gxF.bMu() != UpgradeViewState.TRANSFERRING) {
            v1 = v;
            v = 100;
        }
        return (int)(((float)(100 + v + v1)) / 300.0f * 100.0f);
    }

    public void wd(int v) {
        this.bMC();
        int v1 = this.wJ(v);
        this.mPgbRb.setProgress(v1);
        this.mTvTip.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FE5, new Object[]{v}));  // string:upgrade_percent "%1$d%% updated. Do not disconnect or turn off the remote 
                                                                                                  // controller."
    }

    class com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2 {
        static final int[] gxJ;

        static {
            com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ = new int[UpgradeViewState.values().length];
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.DOWNLOAD_START.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.DOWNLOAD_SUCCESS.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.DOWNLOAD_FAIL.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.DOWNLOADING.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.TRANSFERRING.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.TRANSFER_FAILED.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.UPGRADE_START.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.UPGRADING.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.UPGRADE_FAIL.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity.2.gxJ[UpgradeViewState.UPGRADE_SUCCESS.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

