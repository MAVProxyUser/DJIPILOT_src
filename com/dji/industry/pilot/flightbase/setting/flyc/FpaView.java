package com.dji.industry.pilot.flightbase.setting.flyc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.CustomFunctionMode;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class FpaView extends LinearLayout implements OnCheckedChangedListener, OnTabChangeListener, KeyView {
    private DJIKey dTS;
    private DJIKey dTT;
    private Disposable dTU;
    private Presenter dTn;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;
    TextView mDescView;
    View mDividerTv;
    TabSelectCell mFlycModeTabCell;
    SwitcherCell mSwitcherCell;

    public FpaView(Context context0) {
    }

    public FpaView(Context context0, AttributeSet attributeSet0) {
    }

    public FpaView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illl(Integer integer0) {
    }

    private void Ssss(Boolean boolean0) throws Exception {
    }

    private void Sssss(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleDialog simpleDialog0, CompoundButton compoundButton0, boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    private void aDL() {
    }

    private void aDM() {
        Integer integer0 = CustomFunctionMode.CUSTOM_MODE_T.value();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTT, integer0).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.FpaView.wnTpG5yikGv6HJWhoFlcuyvSFms(this)));
    }

    private void eq(boolean z) {
    }

    public static void lambda$-eNFIqkiG3628ipEGmth1LPQ5rk(FpaView fpaView0, boolean z, Boolean boolean0) {
    }

    public static void lambda$5BKZ6AUmZEcpP48dReFvp-FcOZQ(FpaView fpaView0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$BzrXTI9gi32Wx62CeeisyCe3ku4(FpaView fpaView0, Boolean boolean0) {
    }

    public static void lambda$FUCNGJnPj4Ugn79oo095EPNgiBo(FpaView fpaView0, Integer integer0) {
    }

    public static void lambda$LvkdTf3bh7cDKt7FwUbU3LwBYOw(FpaView fpaView0, int v, Boolean boolean0) {
    }

    public static void lambda$bkmNhsEMFVENbp8aNKnkq-k0_68(FpaView fpaView0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        fpaView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, materialDialog0, dialogAction0);
    }

    public static void lambda$tLvLY5BrX_ULNCFLM7wVdRgGNtY(SimpleDialog simpleDialog0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$wnTpG5yikGv6HJWhoFlcuyvSFms(FpaView fpaView0, Boolean boolean0) {
    }

    private void oc(int v) {
        SimpleDialog simpleDialog0 = new Builder(this.getContext()).fZ(0x7F0704A2).Kkkkkkkkkk("").Wwwwwwwwwwwww(0x7F0D028A, false).Kkkkkk("").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FpaView.bkmNhsEMFVENbp8aNKnkq-k0_68(this, v)).Kkkkkkkk("").gt(AndUtil.jb(0x7F0600B6)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FpaView.5BKZ6AUmZEcpP48dReFvp-FcOZQ(this, v)).ae(false).QY();  // dimen:gimbal_check_dialog_width
        simpleDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction.POSITIVE).setClickable(false);
        View view0 = simpleDialog0.getCustomView();
        if(view0 != null) {
            ((CheckBox)view0.findViewById(0x7F0A0451)).setOnCheckedChangeListener(new -..Lambda.FpaView.tLvLY5BrX_ULNCFLM7wVdRgGNtY(simpleDialog0));  // id:flyc_mode_atti_dialog_checkbox
        }
        simpleDialog0.show();
    }

    private void od(int v) {
        if(v == 1) {
            this.mDescView.setCompoundDrawablesWithIntrinsicBounds((this.dTn.aDt() ? 0x7F08088F : 0x7F080889), 0, 0, 0);  // drawable:setting_ui_flyc_rm500_rc_mode_aps
            this.mDescView.setText(0x7F1118CD);  // string:setting_menu_flyc_mode_wm245_atti "Sport (S) Mode - Aircraft mobility and 
                                                 // flight speed increases. Satellite and Vision Positioning systems enabled.\nPosition 
                                                 // (P) Mode - Satellite and Vision Positioning systems enabled.\nAttitude (A) Mode 
                                                 // - Forward and Backward Obstacle Sensing, Satellite and Downward Vision Positioning 
                                                 // systems disabled. Precise hovering unavailable."
            return;
        }
        this.mDescView.setCompoundDrawablesWithIntrinsicBounds((this.dTn.aDt() ? 0x7F08088E : 0x7F08088D), 0, 0, 0);  // drawable:setting_ui_flyc_rm500_rc_mode
        this.mDescView.setText((this.dTn.aDr() ? 0x7F1118C6 : 0x7F1118CC));  // string:setting_menu_flyc_mode_pm430 "Tripod (T) Mode: Max flight speed is limited 
                                                                             // for smoother shooting while maintaining the positioning settings of P mode.\nPosition 
                                                                             // (P) Mode: Satellite and downward vision positioning systems enabled.\nSport (S) 
                                                                             // Mode: Aircraft mobility and flight speed increases. Satellite and downward vision 
                                                                             // positioning systems enabled."
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        Presenter flycMenuContract$Presenter0 = this.dTn;
        if(flycMenuContract$Presenter0 == null) {
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(flycMenuContract$Presenter0.bj(z).subscribe(new -..Lambda.FpaView.-eNFIqkiG3628ipEGmth1LPQ5rk(this, z)));
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setPresenter(Presenter flycMenuContract$Presenter0) {
    }

    private void setTabCellCurrentTab(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

