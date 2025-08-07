package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoRelativeLayout;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SmartBackHomeWidget extends AutoRelativeLayout implements OnCheckedChangedListener, KeyView {
    private DJIKey dPj;
    private boolean dPk;
    private KeyPresenter dtQ;
    private DJIKey duy;
    protected CompositeDisposable mCompositeDisposable;
    SwitcherCell mSettingMenuBatterySmartBack;

    public SmartBackHomeWidget(Context context0) {
    }

    public SmartBackHomeWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public SmartBackHomeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public SmartBackHomeWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IN() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.setSmartReturnToHomeEnabledUI(this.dPk);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void initListener() {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$5l4vNR6Nw2bb8v9s6b-sDxxDa1E(SmartBackHomeWidget smartBackHomeWidget0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        smartBackHomeWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$aATJIXbc1tUuEARs01zhJYhOATo(SmartBackHomeWidget smartBackHomeWidget0, boolean z, Boolean boolean0) {
    }

    public static void lambda$zzmKXRLb2DeYHabGSntY13dYNQw(SmartBackHomeWidget smartBackHomeWidget0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        smartBackHomeWidget0.Wwwwwwwwwwwwwwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.dtQ.onStop();
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = null;
        }
        super.onDetachedFromWindow();
    }

    private void setSmartReturnToHomeEnabled(boolean z) {
    }

    private void setSmartReturnToHomeEnabledImpl(boolean z) {
    }

    private void setSmartReturnToHomeEnabledUI(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

