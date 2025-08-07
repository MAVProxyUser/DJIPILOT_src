package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.CameraUtils;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;

public class IsothermButton extends AppCompatImageButton implements KeyView {
    private DisplayMode cKM;
    private KeyPresenter drg;
    private DJIKey dvq;
    private CameraType dwG;
    private int dwT;
    private DJIKey fcz;

    public IsothermButton(Context context0) {
    }

    public IsothermButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public IsothermButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aEz() {
    }

    private static void am(View view0) {
    }

    private void asD() {
    }

    public void bgH() {
    }

    public static void lambda$s99kTqqSUml9acxc-K0WzvbJ38I(View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        RxBus.aWN().register(this);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    public void onEventIsothermPanelState(Boolean boolean0) {
    }

    public void setKeyIndex(int v) {
        this.dwT = v;
        if(this.drg != null && ((CameraUtils.wQ(v)) || (CommonUtil.isXT2Camera(v)))) {
            this.drg.onStop();
            this.setVisibility(8);
            return;
        }
        this.asD();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dvq)) {
            this.dwG = (CameraType)object0;
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            this.cKM = (DisplayMode)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

