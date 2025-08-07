package com.dji.industry.pilot.homepage.menu.dataprotection.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class DeviceInfoView extends FrameLayout implements KeyView {
    private DJIKey dAY;
    private Model dFC;
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey eJn;
    private String mAccount;
    View mAccountWrapper;
    private CompositeDisposable mCompositeDisposable;
    View mDeviceNameWrapper;
    TextView mProductNameTv;
    private String mSn;
    TextView mSnTv;
    View mSnWrapper;
    TextView mUserTv;

    public DeviceInfoView(Context context0) {
    }

    public DeviceInfoView(Context context0, AttributeSet attributeSet0) {
    }

    public DeviceInfoView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.initView();
    }

    public DeviceInfoView(Context context0, AttributeSet attributeSet0, int v, int v1) {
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
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        super.onDetachedFromWindow();
    }

    public void setAccountInfoVisible(boolean z) {
    }

    public void setDeviceNameInfoVisible(boolean z) {
    }

    public void setSnInfoVisible(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.duy)) {
            this.mProductNameTv.setText(this.dFC.getDisplayName());
            return;
        }
        if(dJIKey0.equals(this.dAY)) {
            this.mSnTv.setText(this.mSn);
            return;
        }
        if(dJIKey0.equals(this.eJn)) {
            this.mUserTv.setText(this.mAccount);
        }
    }
}

