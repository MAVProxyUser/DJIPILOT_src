package com.dji.industry.pilot.homepage.menu.dataprotection.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import android.widget.ToggleButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SecurityCodeSwitchCell extends LinearLayout implements KeyView {
    private CompoundButton.OnCheckedChangeListener dqQ;
    private KeyPresenter drg;
    private AccessLockerState eFc;
    private DJIKey eJo;
    private CompositeDisposable mCompositeDisposable;
    ToggleButton mToggleButton;

    public SecurityCodeSwitchCell(Context context0) {
    }

    public SecurityCodeSwitchCell(Context context0, AttributeSet attributeSet0) {
    }

    public SecurityCodeSwitchCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public SecurityCodeSwitchCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    protected void asD() {
    }

    protected void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.onDetachedFromWindow();
    }

    public void setChecked(boolean z) {
    }

    public void setOnCheckedChangedListener(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

