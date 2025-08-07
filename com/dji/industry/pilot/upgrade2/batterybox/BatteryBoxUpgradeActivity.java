package com.dji.industry.pilot.upgrade2.batterybox;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.drawable.CircleProgressDrawable;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pandora.uikit.widget.StateView.State;
import com.dji.industry.pandora.uikit.widget.StateView;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.upgrade2.batterybox.adapters.BatteryListAdapter;
import com.dji.industry.pilot.upgrade2.model.UpElement.FirmwareInfo;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.widget.UpgradeActionView;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Locale;

public class BatteryBoxUpgradeActivity extends AppActivity implements View {
    private SimpleDialog gsj;
    private SimpleDialog gsk;
    private SimpleDialog gvN;
    private SimpleDialog gxA;
    private SimpleDialog gxB;
    private BatteryListAdapter gxC;
    private static final State gxD;
    private static final State gxE;
    private UpgradeViewModel gxF;
    private boolean gxG;
    private boolean gxH;
    private Disposable gxI;
    private static final int gxu;
    Presenter gxv;
    private SimpleDialog gxw;
    private SimpleDialog gxx;
    private SimpleDialog gxy;
    private SimpleDialog gxz;
    ImageView mBatteryBoxIcon;
    TextView mBatteryBoxNewVersionTv;
    TextView mBatteryBoxSizeAndDateTv;
    TextView mBatteryBoxUpgradeCircleProgressView;
    TextView mBatteryBoxVersionTv;
    TextView mBatteryNewVersionTv;
    RecyclerView mBatteryRecyclerView;
    UpgradeActionView mRecoverActionView;
    android.view.View mRecoverPanel;
    TextView mReleaseNoteTv;
    StateView mStateView;
    Toolbar mToolbar;
    UpgradeActionView mUpgradeActionView;

    static {
    }

    private void Illlll(DialogInterface dialogInterface0) {
    }

    private void Illllll(DialogInterface dialogInterface0) {
        this.gxA = null;
    }

    private void Illlllll(DialogInterface dialogInterface0) {
    }

    private void Illllllll(DialogInterface dialogInterface0) {
        this.gsk = null;
    }

    private void Illlllllll(DialogInterface dialogInterface0) {
        this.gsj = null;
    }

    private void Illllllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllllll(DialogInterface dialogInterface0) {
    }

    private void Illllllllllll(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private static void Ooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Oooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Oooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ooooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void Oooooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ooooooooooo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Ss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Sss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Vm() {
    }

    private boolean Wwwwwwwwwwwwwwwww(MenuItem menuItem0) {
        if(menuItem0.getItemId() == 0x102002C) {
            this.onBackPressed();
        }
        return true;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(int v, android.view.View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
        view0.post(new -..Lambda.BatteryBoxUpgradeActivity.80GpaSREb0lbjoBTiSuUIOo6FS8(this, v, view0));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State stateView$State0, android.view.View view0, State stateView$State1, android.view.View view1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareInfo upElement$FirmwareInfo0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel upgradeViewModel0) {
        this.gxF = upgradeViewModel0;
        this.mUpgradeActionView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeViewModel0);
        this.mRecoverActionView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeViewModel0);
        switch(com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeActivity.1.gxJ[upgradeViewModel0.bMu().ordinal()]) {
            case 1: {
                this.mUpgradeActionView.setUpgradeButtonEnable(true);
                this.mUpgradeActionView.setUpgradeButtonText(0x7F111F66);  // string:upgrade2_start_upgrade_all "Update All"
                return;
            }
            case 3: {
                this.mStateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeActivity.gxD);
                return;
            }
            case 4: {
                this.mStateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeActivity.gxE);
                this.mBatteryBoxIcon.setVisibility(0);
                this.mBatteryBoxIcon.setImageResource(0x7F0809B4);  // drawable:upgrade_battery_box_success
                return;
            }
            case 5: 
            case 6: {
                this.mBatteryBoxIcon.setVisibility(0);
                this.mBatteryBoxIcon.setImageResource(0x7F0809B5);  // drawable:upgrade_battery_box_upgrade
                this.mUpgradeActionView.setUpgradeButtonEnable(true);
                this.mUpgradeActionView.setUpgradeButtonText(0x7F111F66);  // string:upgrade2_start_upgrade_all "Update All"
                this.mStateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StateView.coL);
                return;
            }
            case 7: 
            case 8: {
                String s = ConvertUtil.Illllllllllllllllllllllll(upgradeViewModel0.bAc());
                String s1 = this.getString(0x7F111F67, new Object[]{s}) + "/s";  // string:upgrade2_state_downloading "Downloading firmware...%1$s"
                SpannableString spannableString0 = new SpannableString(s1);
                if(upgradeViewModel0.bAc() < 0x5000L) {
                    spannableString0.setSpan(new ForegroundColorSpan(0xFFFF0000), s1.indexOf(s), s1.indexOf(s) + s.length(), 33);
                    return;
                }
                return;
            }
            case 9: {
                if(this.gxz != null && (this.gxz.isShowing())) {
                    this.gxz.dismiss();
                    return;
                }
                return;
            }
            case 12: 
            case 13: {
                this.mStateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StateView.coL);
                this.mBatteryBoxIcon.setVisibility(8);
                this.mBatteryBoxUpgradeCircleProgressView.setVisibility(0);
                this.mBatteryBoxUpgradeCircleProgressView.setText("" + upgradeViewModel0.getProgress());
                if((this.mBatteryBoxUpgradeCircleProgressView.getBackground() instanceof CircleProgressDrawable)) {
                    ((CircleProgressDrawable)this.mBatteryBoxUpgradeCircleProgressView.getBackground()).setProgress(upgradeViewModel0.getProgress());
                    return;
                }
                return;
            }
            case 14: 
            case 15: 
            case 16: {
                this.mBatteryBoxIcon.setVisibility(0);
                this.mBatteryBoxUpgradeCircleProgressView.setVisibility(8);
                if(!this.gxG) {
                    this.mRecoverActionView.setUpgradeButtonText(0x7F111F88);  // string:upgrade_activity_upgrade_restart "Update Again"
                    this.mUpgradeActionView.setUpgradeButtonText(0x7F111F88);  // string:upgrade_activity_upgrade_restart "Update Again"
                }
                String s2 = TextUtils.isEmpty(upgradeViewModel0.getErrorMessage()) ? "Update failed. Check and try again" : upgradeViewModel0.getErrorMessage();
                if(this.gxy == null) {
                    this.gxy = new Builder(this).Kkkkkkkkk(s2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum.CENTER).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.BatteryBoxUpgradeActivity.UvbT2T6VolU451xuy_nyvx3TXBA.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BatteryBoxUpgradeActivity.SgztChh7eI1heHB3-_RDvbOHW4o(this)).QY();  // string:app_ok "OK"
                    this.gxy.show();
                    return;
                }
                return;
            }
            case 17: {
                this.gxG = true;
                this.mRecoverActionView.setVisibility(8);
                this.mStateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradeActivity.gxE);
                this.mBatteryBoxIcon.setVisibility(0);
                this.mBatteryBoxIcon.setImageResource(0x7F0809B4);  // drawable:upgrade_battery_box_success
                this.mBatteryBoxUpgradeCircleProgressView.setVisibility(8);
                if(this.gxA == null) {
                    this.gxA = new Builder(this).gj(0x7F111FEF).gs(0x7F1100F4).ad(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BatteryBoxUpgradeActivity.yfkS5U0dzSNJmfQuGn5N4PmWbzk(this)).QY();  // string:upgrade_success "Updated successfully."
                    this.gxA.show();
                    return;
                }
                return;
            }
            case 18: {
                this.mBatteryBoxIcon.setVisibility(0);
                this.mBatteryBoxUpgradeCircleProgressView.setVisibility(8);
                if(this.gxB == null) {
                    this.gxB = new Builder(this).gj(0x7F110110).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BatteryBoxUpgradeActivity.WBOSHjNX9v3qVz5uHa6tMmVJpuU(this)).ad(false).QY();  // string:battery_box_connection_lost_and_pls_reconnect "Battery station disconnected. 
                                                                                                                                                                                                            // Check and reconnect"
                }
                if(!this.gxB.isShowing()) {
                    this.gxB.show();
                    return;
                }
                return;
            }
            case 19: {
                SimpleDialog simpleDialog0 = this.gxB;
                if(simpleDialog0 != null) {
                    simpleDialog0.dismiss();
                    return;
                }
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void bFA() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void bFz() {
    }

    private void bJj() {
    }

    private void bJk() {
    }

    private void bJl() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void bJm() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void bJn() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void cQ(List list0) {
        BatteryListAdapter batteryListAdapter0 = this.gxC;
        if(batteryListAdapter0 == null) {
            this.gxC = new BatteryListAdapter(list0);
            this.mBatteryRecyclerView.setAdapter(this.gxC);
            this.gxC.setOnItemChildClickListener(new -..Lambda.BatteryBoxUpgradeActivity.0LKkGW2Uy8FfW8f6NwfUW_DJn0w(this));
            return;
        }
        batteryListAdapter0.setNewData(list0);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$0LKkGW2Uy8FfW8f6NwfUW_DJn0w(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    public static void lambda$38jZIFhEJPSbo8bSslbGA2DoTBI(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$61lFMtu4q0fpqGTjpxh9VybO8AU(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$7fXuCzCv-BwUhr1FNc1yoZXXiOw(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$80GpaSREb0lbjoBTiSuUIOo6FS8(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, int v, android.view.View view0) {
        batteryBoxUpgradeActivity0.Wwwwwwwwwwwwwwwwwwwwwww(v, view0);
    }

    public static void lambda$9CG8EwM_TcaZ7khSzcNre5unuLU(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, FirmwareInfo upElement$FirmwareInfo0) {
    }

    public static void lambda$B8CRmFsjV5CPIjHx35Vlkn5z3Y4(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
        batteryBoxUpgradeActivity0.Illllllll(dialogInterface0);
    }

    public static boolean lambda$BPB3bN16mdwD4UUbjeITvXY2PfU(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, MenuItem menuItem0) {
    }

    public static void lambda$GztHkS_kh_H0LjvqHzAdMM_SVmw(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$LY8LmHm_SWwd3UfddDG0uWWTFu0(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$SgztChh7eI1heHB3-_RDvbOHW4o(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$UGp1MXCtZHlaTwe_EMEjClAUAFg(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$UvbT2T6VolU451xuy_nyvx3TXBA(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$VwpAAjOpRVgmCy2pgJLPgapUUak(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$WBOSHjNX9v3qVz5uHa6tMmVJpuU(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
        batteryBoxUpgradeActivity0.Illlllll(dialogInterface0);
    }

    public static void lambda$_CBt4Y7lZbOUX_-WsgehnEQHa08(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$jAghkXFmgPhpMee7imkEkXohGt4(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$jFEuTuUoZbLfgCJjUEG3E5Ik7i0(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$lKE2Z_RoDnfv6eIEOoiO25Bw704(State stateView$State0, android.view.View view0, State stateView$State1, android.view.View view1) {
    }

    public static void lambda$mh4BxpNLizark1-M1FlYJnYmMls(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        BatteryBoxUpgradeActivity.Ooooooooo(materialDialog0, dialogAction0);
    }

    public static void lambda$uuMlthJ3L1lalGhhzo3sWFV7Ej4(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$yfkS5U0dzSNJmfQuGn5N4PmWbzk(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, DialogInterface dialogInterface0) {
        batteryBoxUpgradeActivity0.Illllll(dialogInterface0);
    }

    public static void lambda$zlC3atNmIZvUKusRXZxaAQzsJuo(BatteryBoxUpgradeActivity batteryBoxUpgradeActivity0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void ls(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void lt(String s) {
        this.mBatteryNewVersionTv.setText(String.format(Locale.US, "%s(%s)", "Updated Battery Firmware Version", s));
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void lu(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void lv(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$View
    public void lw(String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
        if(this.gxv.isUpgrading()) {
            new Builder(this).gj(0x7F111F6E).gs(0x7F1100EA).ad(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.BatteryBoxUpgradeActivity.61lFMtu4q0fpqGTjpxh9VybO8AU.INSTANCE).QY().show();  // string:upgrade2_wait_to_upgrade_finish "Updating firmware…"
            return;
        }
        super.onBackPressed();
    }

    public void onClickCancelDownload(android.view.View view0) {
        if(this.gxz == null) {
            this.gxz = new Builder(this).gj(0x7F111F4C).gs(0x7F111F48).gA(0x7F111F47).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BatteryBoxUpgradeActivity.jAghkXFmgPhpMee7imkEkXohGt4(this)).QY();  // string:upgrade2_cancel_download_tips "Cancel download?"
        }
        if(!this.gxz.isShowing()) {
            this.gxz.show();
        }
    }

    public void onClickStartUpgrade(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    class com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeActivity.1 {
        static final int[] gxJ;

        static {
        }
    }

}

