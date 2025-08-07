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

public class RcSlaveStickModePM430View extends DividerConstraintLayout implements View.OnClickListener, KeyView {
    private KeyPresenter drg;
    private DJIKey enn;
    private StickMode eno;
    private final CompositeDisposable mCompositeDisposable;
    View mStickModeLayoutLeft;
    View mStickModeLayoutRight;

    public RcSlaveStickModePM430View(Context context0) {
    }

    public RcSlaveStickModePM430View(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public RcSlaveStickModePM430View(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickMode dataRcSlaveStickMode$StickMode0, Boolean boolean0) throws Exception {
    }

    private void aGu() {
        this.mStickModeLayoutLeft.setSelected(false);
        this.mStickModeLayoutRight.setSelected(false);
        switch(com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcSlaveStickModePM430View.1.enp[this.eno.ordinal()]) {
            case 1: {
                this.mStickModeLayoutLeft.setSelected(true);
                return;
            }
            case 2: {
                this.mStickModeLayoutRight.setSelected(true);
                return;
            }
            default: {
                return;
            }
        }
    }

    private void init() {
    }

    public static void lambda$xVkmNYPmhnXXpqjz-cZgNySPpUc(RcSlaveStickModePM430View rcSlaveStickModePM430View0, StickMode dataRcSlaveStickMode$StickMode0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A0D5C: {  // id:setting_menu_rc_slave_stick_mode_layout_left
                this.setSlaveStickMode(StickMode.LEFT_PITCH_AND_YAW);
                return;
            }
            case 0x7F0A0D5D: {  // id:setting_menu_rc_slave_stick_mode_layout_right
                this.setSlaveStickMode(StickMode.RIGHT_PITCH_AND_YAW);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setSlaveStickMode(StickMode dataRcSlaveStickMode$StickMode0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcSlaveStickModePM430View.1 {
        static final int[] enp;

        static {
        }
    }

}

