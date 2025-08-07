package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class HD4GNetworkWidget extends TextCell implements KeyView {
    private static final int TYPE_MOBILE;
    private static final int dZJ;
    private DJIKey dZK;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    public HD4GNetworkWidget(Context context0) {
    }

    public HD4GNetworkWidget(Context context0, AttributeSet attributeSet0) {
    }

    public HD4GNetworkWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public HD4GNetworkWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0) throws Exception {
    }

    public static void lambda$nkBTz4nO6Xt7JSdnsKFPZdP5-tQ(HD4GNetworkWidget hD4GNetworkWidget0, MobileNetworkState mobileNetworkState0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.drg.onStart();
        this.mCompositeDisposable = new CompositeDisposable();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dZK, MobileNetworkState.class).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HD4GNetworkWidget.nkBTz4nO6Xt7JSdnsKFPZdP5-tQ(this)));
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setLteSignalLevel(MobileNetworkState mobileNetworkState0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0 == null) {
            return;
        }
        if(dJIKey0.equals(this.dZK)) {
            this.setLteSignalLevel(((MobileNetworkState)object0));
        }
    }
}

