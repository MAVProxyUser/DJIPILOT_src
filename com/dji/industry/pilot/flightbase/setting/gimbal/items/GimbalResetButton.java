package com.dji.industry.pilot.flightbase.setting.gimbal.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pandora.uikit.widget.cell.ButtonCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class GimbalResetButton extends ButtonCell implements View.OnClickListener, KeyView {
    private DJIKey dXB;
    private DJIKey dXF;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    public GimbalResetButton(Context context0) {
    }

    public GimbalResetButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public GimbalResetButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

