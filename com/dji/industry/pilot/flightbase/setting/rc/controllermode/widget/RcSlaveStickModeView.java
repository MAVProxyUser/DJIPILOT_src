package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataRcSlaveStickMode.StickMode;
import io.reactivex.disposables.CompositeDisposable;

public class RcSlaveStickModeView extends DividerConstraintLayout implements View.OnClickListener, KeyView {
    private KeyPresenter drg;
    private DJIKey enn;
    private StickMode eno;
    private final CompositeDisposable mCompositeDisposable;
    View mStickModeLayout1;
    View mStickModeLayout2;
    View mStickModeLayout3;
    View mStickModeLayout4;

    public RcSlaveStickModeView(Context context0) {
    }

    public RcSlaveStickModeView(Context context0, AttributeSet attributeSet0) {
    }

    public RcSlaveStickModeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickMode dataRcSlaveStickMode$StickMode0, Boolean boolean0) throws Exception {
    }

    private void aGu() {
    }

    private void init() {
    }

    public static void lambda$e7yFWn_NzvtGbAiGSybjpHevYUM(RcSlaveStickModeView rcSlaveStickModeView0, StickMode dataRcSlaveStickMode$StickMode0, Boolean boolean0) {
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

    private void setSlaveStickMode(StickMode dataRcSlaveStickMode$StickMode0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.enn)) {
            this.eno = (StickMode)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcSlaveStickModeView.1 {
        static final int[] enp;

        static {
        }
    }

}

