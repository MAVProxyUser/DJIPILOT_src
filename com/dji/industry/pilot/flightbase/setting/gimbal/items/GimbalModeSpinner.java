package com.dji.industry.pilot.flightbase.setting.gimbal.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.gimbal.GimbalMode;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class GimbalModeSpinner extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private static final DJIKey dXB;
    private static final DJIKey dXC;
    private GimbalMode dXD;
    private GimbalMode dXE;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public GimbalModeSpinner(Context context0) {
    }

    public GimbalModeSpinner(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public GimbalModeSpinner(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMode gimbalMode0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMode gimbalMode0, Boolean boolean0) throws Exception {
    }

    public static void lambda$K3jKUC8XLcpwAMpervqzOD1Esw0(GimbalMode gimbalMode0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

