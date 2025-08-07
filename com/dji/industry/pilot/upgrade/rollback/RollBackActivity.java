package com.dji.industry.pilot.upgrade.rollback;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.upgrade.rollback.widget.RollBackProgressBar;
import com.dji.industry.pilot.upgrade.rollback.widget.RollBackSpinner;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.dbox.upgrade.p4.utils.DJIUpgradeBaseUtils;
import java.util.ArrayList;
import java.util.List;

public class RollBackActivity extends ThemedActivity implements View.OnClickListener, AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener, View {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class State extends Enum {
        public static final enum State gvX;
        public static final enum State gvY;
        public static final enum State gvZ;
        public static final enum State gwa;
        public static final enum State gwb;
        public static final enum State gwc;
        public static final enum State gwd;
        public static final enum State gwe;
        public static final enum State gwf;
        public static final enum State gwg;
        private static final State[] gwh;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class UpgradeMode extends Enum {
        public static final enum UpgradeMode gwi;
        public static final enum UpgradeMode gwj;
        private static final UpgradeMode[] gwk;

        static {
        }

        private UpgradeMode(String s, int v) {
        }

        public static UpgradeMode valueOf(String s) {
        }

        public static UpgradeMode[] values() {
        }
    }

    private final String TAG;
    private static final String gse;
    private SimpleDialog gsh;
    private SimpleDialog gsi;
    private SimpleDialog gsj;
    private SimpleDialog gsk;
    private long gsq;
    private DJIUpListElement gvA;
    private DJIUpListElement gvB;
    private DJIUpListElement gvC;
    private DJIUpListElement gvD;
    private DJIUpListElement gvE;
    private DJIUpListElement gvF;
    private DJIUpListElement gvG;
    private DJIUpListElement gvH;
    private List gvI;
    private List gvJ;
    private List gvK;
    private List gvL;
    private String[] gvM;
    private SimpleDialog gvN;
    private boolean gvO;
    private UpgradeMode gvP;
    private int gvQ;
    private int gvR;
    private State gvS;
    private boolean gvT;
    private ArrayList gvU;
    private ArrayList gvV;
    Presenter gvu;
    private static final String gvv;
    private static final String gvw;
    private static DJIUpDeviceType gvx;
    private DJIUpListElement gvy;
    private DJIUpListElement gvz;
    TextView mAutoRepeatNote;
    android.view.View mBsHighVersionLy;
    android.view.View mBsVersionLy;
    private Handler mHandler;
    RollBackSpinner mHighSpVersions;
    ProgressBar mHighUpProgressBar;
    LinearLayout mHighVersionWrapper;
    ImageView mImgClose;
    ProgressBar mLowUpProgressBar;
    android.view.View mMcHighVersionLy;
    android.view.View mMcVersionLy;
    RollBackProgressBar mPgbRb;
    TextView mReleaseNoteView;
    ToggleButton mRepeatEnableToggle;
    RollBackSpinner mSpBsHighVersions;
    RollBackSpinner mSpBsVersions;
    RollBackSpinner mSpMcHighVersions;
    RollBackSpinner mSpMcVersions;
    RollBackSpinner mSpVersions;
    TextView mTvAcVersion;
    TextView mTvBsHighSelectVersion;
    TextView mTvBsHighVersionNone;
    TextView mTvBsSelectVersion;
    TextView mTvBsVersion;
    TextView mTvBsVersionNone;
    TextView mTvCurVersion;
    TextView mTvGetVersionNone;
    TextView mTvGlVersion;
    TextView mTvHighGetVersionNone;
    TextView mTvMcHighSelectVersion;
    TextView mTvMcHighVersionNone;
    TextView mTvMcSelectVersion;
    TextView mTvMcVersionNone;
    TextView mTvOpt;
    TextView mTvProduct;
    TextView mTvSelectVersion;
    TextView mTvTip;
    LinearLayout mUpgradeP4Layout;
    LinearLayout mUpgradeRepeatLL;

    private void Illlllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illlllllllllllll(DialogInterface dialogInterface0) {
    }

    private void Illllllllllllllll(DialogInterface dialogInterface0) {
    }

    private void QQO(Boolean boolean0) throws Exception {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private static void Ssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Sssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void Sssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Ssssssss(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void Wwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwww(boolean z, String s) {
        this.mTvAcVersion.setVisibility((z ? 0 : 8));
        this.mTvAcVersion.setText(s);
    }

    private void Wwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void Wwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void Wwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        this.gvu.saveLog("RollBackActivity", "updateAcVersion:" + z + ",rcVersion:" + s);
        this.mHandler.post(new -..Lambda.RollBackActivity.Vf7EeDgweaK0kkS5nctj6KiaXVI(this, z, s));
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, android.view.View view0, int v, long v1) {
        if(this.gvI != null) {
            if((this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.gvV)) && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Integer)this.gvV.get(v)).intValue(), this.gvI))) {
                this.gvz = (DJIUpListElement)this.gvI.get(((Integer)this.gvV.get(v)).intValue());
                this.gvu.saveLog("RollBackActivity", "set high choiceElement " + this.gvz.product_version);
                return;
            }
            Presenter rollBackContract$Presenter0 = this.gvu;
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("high adapter index error, pos size:");
            stringBuilder0.append(this.gvV.size());
            stringBuilder0.append(",mRollbackList:");
            List list0 = this.gvI;
            String s = list0 == null ? "is null" : list0.size();
            stringBuilder0.append(s);
            stringBuilder0.append(",position:");
            stringBuilder0.append(v);
            rollBackContract$Presenter0.saveLog("RollBackActivity", stringBuilder0.toString());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State rollBackActivity$State0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMode rollBackActivity$UpgradeMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void aWY() {
    }

    private void an(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bFA() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bFD() {
        this.mHandler.post(new -..Lambda.RollBackActivity.mQ2SQdkCOAU-doLmen2vyx8F5fc(this));
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bFE() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bFH() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bFK() {
        this.mHandler.post(new -..Lambda.RollBackActivity.HcYioW00ks_v1VmzXsA26rO_Mq8(this));
    }

    private void bFQ() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bFz() {
        String s = DJIUpStatusHelper.cRr().cPn() == DJIUpDeviceType.rc002 ? "Connect the remote controller and confirm the battery level is over 30%." : "Connect the aircraft (or remote controller if you have one) and confirm the aircraft battery level is over 50%.";
        if(this.gsj == null) {
            this.gsj = new Builder(this).fY(0x7F110102).Kkkkkkkkk(s).gs(0x7F111F8B).ae(true).af(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.RollBackActivity.Ocl60ZE6PqKEiMZ8m6kM5Gd6RfI.INSTANCE).QY();  // string:app_tip "Tips"
            this.gsj.setOnDismissListener(new -..Lambda.RollBackActivity.DTOdQdxKqNNnNWOoUkg-Aeg7mik(this));
        }
        if(this.gsj != null && !this.gsj.isShowing() && (this.mHasFocus)) {
            this.gsj.show();
        }
    }

    private static DJIUpDeviceType bHX() {
    }

    private void bHY() {
    }

    private void bHZ() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bHv() {
        LogUtil.e("upgrade start", new Object[0]);
        this.mHandler.post(new -..Lambda.RollBackActivity.WxGAPQCAPjPvEDIKaoo7i24Peng(this));
    }

    private void bIa() {
    }

    private void bIb() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void bIc() {
    }

    private void bId() {
    }

    public void bIe() {
        this.mHandler.post(new -..Lambda.RollBackActivity.kNm8tvomc5e5wfMLtSjI8q076Ug(this));
    }

    private void bIf() {
        if(this.gvu.bIE()) {
            if(this.gvu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvy)) {
                this.mTvOpt.setText(0x7F111F89);  // string:upgrade_activity_upgrade_start "Start Upgrading"
                this.mTvOpt.setTag("online");
                return;
            }
            this.mTvOpt.setText(0x7F111F7F);  // string:upgrade_activity_down_btn "Download Now"
            this.mTvOpt.setTag("offline");
            return;
        }
        this.mTvOpt.setText(0x7F111F89);  // string:upgrade_activity_upgrade_start "Start Upgrading"
        this.mTvOpt.setTag("online");
    }

    private boolean bIg() {
    }

    private String bIh() {
    }

    private void bIi() {
    }

    private void bIj() {
        if(this.gvI != null && this.gvI.size() != 0) {
            RollBackSpinner rollBackSpinner0 = this.mSpVersions;
            if(rollBackSpinner0 != null) {
                rollBackSpinner0.setOnItemClickListener(null);
            }
            int v = 0;
            int v2 = 0;
            for(int v1 = 0; v1 < this.gvI.size(); ++v1) {
                if(((DJIUpListElement)this.gvI.get(v1)).isAllow) {
                    ++v2;
                }
            }
            String[] arr_s = new String[v2];
            this.gvU.clear();
            int v4 = 0;
            for(int v3 = 0; v3 < this.gvI.size(); ++v3) {
                DJIUpListElement dJIUpListElement0 = (DJIUpListElement)this.gvI.get(v3);
                if(dJIUpListElement0.isAllow) {
                    this.gvU.add(Integer.valueOf(this.gvI.indexOf(dJIUpListElement0)));
                    arr_s[v4] = dJIUpListElement0.product_version;
                    ++v4;
                }
            }
            this.gvM = arr_s;
            this.mSpVersions.setData(this.gvM);
            if(this.gvI.size() > 0 && this.gvU.size() > 0) {
                if(this.bIg()) {
                    String s = DJIUpStatusHelper.cRu().cPk();
                    for(int v5 = 0; v5 < arr_s.length; ++v5) {
                        if(DJIUpgradeBaseUtils.Cccc(s, arr_s[v5]) == 0) {
                            v = v5;
                            break;
                        }
                    }
                }
                this.mSpVersions.setSelection(v);
                this.gvy = (DJIUpListElement)this.gvI.get(v);
                this.bIi();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvy);
                this.mSpVersions.setOnItemClickListener(new -..Lambda.RollBackActivity.CgHC8uIIg1XRnzqfMeyfuvMPvs8(this));
            }
        }
    }

    private void bIk() {
    }

    private boolean bIl() {
    }

    private boolean bIm() {
    }

    private DJIUpListElement bIn() {
    }

    private DJIUpListElement bIo() {
    }

    private DJIUpListElement bIp() {
    }

    private void bIq() {
    }

    private void bIr() {
    }

    private void bIs() {
    }

    private void bIt() {
    }

    private void bIu() {
    }

    private void bIv() {
    }

    private void bIw() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void cI(List list0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void cJ(List list0) {
    }

    private void cK(List list0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void cL(List list0) {
    }

    private void cM(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void goBack() {
    }

    private void initView() {
        this.mTvProduct.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1117B7, new Object[]{AndUtil.iY(0x7F111566)}));  // string:rollback_product "Equipment: %1$s"
        this.mTvCurVersion.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1117AF, new Object[]{AndUtil.iY(0x7F111566)}));  // string:rollback_current_version "Firmware Version: %1$s"
        this.mTvOpt.setOnClickListener(this);
        this.mImgClose.setOnClickListener(this);
        this.mSpVersions.setEnabled(true);
        this.mSpVersions.setShowType(2);
        this.mUpgradeRepeatLL.setVisibility(8);
        this.mRepeatEnableToggle.setOnCheckedChangeListener(this);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMode.gwi);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kM(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kN(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kO(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kP(boolean z) {
        this.mHandler.post(new -..Lambda.RollBackActivity.CJrTfH1MYqWvmwTJmpEMiP4ScZw(this, z));
    }

    private void kQ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kQ(String s) {
    }

    private void kR(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kR(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kT(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kU(String s) {
        if(!TextUtils.isEmpty(s)) {
            if(this.gvN == null) {
                Builder simpleDialog$Builder0 = new Builder(this);
                simpleDialog$Builder0.fY(0x7F111FBA).Kkkkkkkkk(s).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.RollBackActivity.naVvrGeWOayuflo0la6SDRSi-fc.INSTANCE);  // string:upgrade_dialog_title "Update"
                this.gvN = simpleDialog$Builder0.QY();
                this.gvN.setOnDismissListener(new -..Lambda.RollBackActivity.S3OnASUixbG2JKliN8Ow2JnoKns(this, s));
            }
            if(this.gvN != null && !this.gvN.isShowing()) {
                this.gvN.show();
            }
        }
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void kV(String s) {
    }

    public static void lambda$3_Ivw2v1hTR6q07LK2zhT_2Tid0(RollBackActivity rollBackActivity0, int v) {
    }

    public static void lambda$5InkaJMVZXTJ1yV94gE-uwt-0YU(RollBackActivity rollBackActivity0, AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    public static void lambda$8czIig5VVFYDYx956hOYXieP96s(RollBackActivity rollBackActivity0, boolean z, String s) {
        rollBackActivity0.Wwwwwwwwwwwwwwwwww(z, s);
    }

    public static void lambda$AvaMiQrHK12a4JYIVmsT0WDEfvk(RollBackActivity rollBackActivity0, int v) {
    }

    public static void lambda$B23zA8PV7hZHMmy5VIwMcGz3B0E(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$CJrTfH1MYqWvmwTJmpEMiP4ScZw(RollBackActivity rollBackActivity0, boolean z) {
    }

    public static void lambda$CgHC8uIIg1XRnzqfMeyfuvMPvs8(RollBackActivity rollBackActivity0, AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    public static void lambda$DTOdQdxKqNNnNWOoUkg-Aeg7mik(RollBackActivity rollBackActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$HcYioW00ks_v1VmzXsA26rO_Mq8(RollBackActivity rollBackActivity0) {
    }

    public static void lambda$IBQK9UyO0y9gTLf9_S6XwrvvG1M(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$JQPixRSHly8-1Jg5rA4QUqH0t94(RollBackActivity rollBackActivity0, int v) {
    }

    public static void lambda$KmSKxRJOIMg4AucXD53EMqZPpUs(RollBackActivity rollBackActivity0, AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    public static void lambda$Ocl60ZE6PqKEiMZ8m6kM5Gd6RfI(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        RollBackActivity.Ssssss(materialDialog0, dialogAction0);
    }

    public static void lambda$QqYTDfAKuBKhFF3a2tUiQLkr6P4(RollBackActivity rollBackActivity0, String s) {
    }

    public static void lambda$S3OnASUixbG2JKliN8Ow2JnoKns(RollBackActivity rollBackActivity0, String s, DialogInterface dialogInterface0) {
    }

    public static void lambda$Tf3Y7ZGxrWqGdm4RJDXC_lOgVqw(RollBackActivity rollBackActivity0, String s) {
        rollBackActivity0.ln(s);
    }

    public static void lambda$Vf7EeDgweaK0kkS5nctj6KiaXVI(RollBackActivity rollBackActivity0, boolean z, String s) {
    }

    public static void lambda$WxGAPQCAPjPvEDIKaoo7i24Peng(RollBackActivity rollBackActivity0) {
    }

    public static void lambda$X-2WcLdEI_rgiTE1t8Oyu2N2QOw(RollBackActivity rollBackActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$XIcvL5d_uWojol0FvGtwWnp8WNo(RollBackActivity rollBackActivity0) {
        rollBackActivity0.bIr();
    }

    public static void lambda$ZZp0MoblqWCbVbhT90phTKafUZM(RollBackActivity rollBackActivity0, String s) {
    }

    public static void lambda$aighwEL2ltORqLUQ7BYcAVlCFQg(RollBackActivity rollBackActivity0, AdapterView adapterView0, android.view.View view0, int v, long v1) {
        rollBackActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(adapterView0, view0, v, v1);
    }

    public static void lambda$dnbzNgEHz72tBx_V3bAKseUDOt0(RollBackActivity rollBackActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$eBLpYAq39v9T5P6JZ2LliZolPsM(RollBackActivity rollBackActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$f4n-3H9NUEIPpLfKqXraO7X8tf8(RollBackActivity rollBackActivity0) {
    }

    public static void lambda$fUjnfYCqeRrHLPjuUrsM4zKLoHQ(RollBackActivity rollBackActivity0) {
        rollBackActivity0.bIt();
    }

    public static void lambda$iFt0PivkSx_rmkGXwiHIlCmkdqw(RollBackActivity rollBackActivity0, AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    public static void lambda$kNm8tvomc5e5wfMLtSjI8q076Ug(RollBackActivity rollBackActivity0) {
    }

    public static void lambda$mQ2SQdkCOAU-doLmen2vyx8F5fc(RollBackActivity rollBackActivity0) {
    }

    public static void lambda$naVvrGeWOayuflo0la6SDRSi-fc(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$nzDVdO1StQSDQYJukx8TvtPodMs(RollBackActivity rollBackActivity0, boolean z, String s) {
    }

    public static void lambda$oJDs5DEBDa1-qZtKn2eWPGTJ1x8(RollBackActivity rollBackActivity0, List list0) {
    }

    public static void lambda$qpiZT-gHvLgd5ab-GFfR5SIKPDI(RollBackActivity rollBackActivity0, boolean z) {
        rollBackActivity0.kR(z);
    }

    public static void lambda$slo7cT4wagUAAjuZG5CEHbX1fxw(RollBackActivity rollBackActivity0, AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    public static void lambda$zI-YL1X1itLu-R68ipr-IkhJ84g(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void li(String s) {
        this.mHandler.post(new -..Lambda.RollBackActivity.Tf3Y7ZGxrWqGdm4RJDXC_lOgVqw(this, s));
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void lj(String s) {
    }

    private void lk(String s) {
    }

    private void ll(String s) {
        this.mLowUpProgressBar.setVisibility(8);
        this.mHighUpProgressBar.setVisibility(8);
        this.mSpVersions.setEnabled(true);
        this.mSpMcVersions.setEnabled(true);
        this.mSpBsVersions.setEnabled(true);
        this.mPgbRb.setProgress(0);
        this.mPgbRb.setVisibility(8);
        if(TextUtils.isEmpty(s)) {
            this.mTvTip.setText(0x7F111FBF);  // string:upgrade_fail "Upgrade Failed"
        }
        else {
            this.mTvTip.setText(" " + s);
        }
        this.mTvOpt.setVisibility(0);
        this.mTvOpt.setText(0x7F111FE9);  // string:upgrade_retry "Retry"
    }

    private void lm(String s) {
    }

    private void ln(String s) {
        if(!TextUtils.isEmpty(s)) {
            if(!this.bIg()) {
                this.bIb();
            }
            this.mTvProduct.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1117B7, new Object[]{s}));  // string:rollback_product "Equipment: %1$s"
            return;
        }
        this.mTvProduct.setText("");
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
        super.onAircraftDisconnected();
        if(!this.gvu.bIy() && !this.gvu.bIE() && !this.gvu.Gb() && !this.bIg()) {
            this.gvu.saveLog("RollBackActivity", "disconnect finish");
            this.finish();
        }
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
        this.goBack();
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, android.view.View view0, int v, long v1) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onWindowFocusChanged(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void vZ(int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$View
    public void wd(int v) {
    }

    private void wo(int v) {
    }

    private void wp(int v) {
        this.gvS = State.gwd;
        if(!this.gvO) {
            this.mPgbRb.setProgress(v);
            this.mTvTip.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FE5, new Object[]{v}));  // string:upgrade_percent "%1$d%% updated. Do not disconnect or turn off the remote 
                                                                                                      // controller."
        }
        int v1 = this.bIl() ? 0 : 8;
        this.mLowUpProgressBar.setVisibility(v1);
        int v2 = this.bIm() ? 0 : 8;
        this.mHighUpProgressBar.setVisibility(v2);
        this.mPgbRb.setVisibility(0);
        this.mTvOpt.setVisibility(8);
        this.bId();
    }

    private void wq(int v) {
    }

    private void wr(int v) {
    }

    class com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1 {
        static final int[] gsv;
        static final int[] gvW;

        static {
            com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv = new int[DJIUpDeviceType.values().length];
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm331.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm330.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm332.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.pm410.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm620.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm220.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm221.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc001.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc003.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc230.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc002.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc240.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc245.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc246.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc010.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc011.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm230.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm240.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm245.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm246.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm100ac.ordinal()] = 21;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.wm247.ordinal()] = 22;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.rc420.ordinal()] = 23;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.pm420.ordinal()] = 24;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gsv[DJIUpDeviceType.bs420.ordinal()] = 25;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gvW = new int[State.values().length];
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gvW[State.gwe.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gvW[State.gwa.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gvW[State.gwb.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.rollback.RollBackActivity.1.gvW[State.gwf.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

