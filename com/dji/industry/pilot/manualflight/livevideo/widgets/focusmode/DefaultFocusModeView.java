package com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;

public class DefaultFocusModeView extends ConstraintLayout implements IFocusModeWidget {
    private OnFocusModeChangeListener fkG;
    private CheckableImageButton fkH;
    private FocusModeKeyLogic fkI;

    public DefaultFocusModeView(Context context0, FocusModeKeyLogic focusModeKeyLogic0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.DefaultFocusModeView.1 implements OnCheckedChangeListener {
            final DefaultFocusModeView fkJ;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.DefaultFocusModeView.1(DefaultFocusModeView defaultFocusModeView0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
            public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
            }
        }

    }

    static OnFocusModeChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocusModeView defaultFocusModeView0) {
        return defaultFocusModeView0.fkG;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void bir() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void bis() {
        this.fkH.setImageResource(0x7F08080B);  // drawable:selector_focus_ring
        this.fkH.setChecked(false);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public boolean bit() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public View getView() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setChecked(boolean z) {
        this.fkH.setChecked(z);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setClickAble(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setOnFocusModeChangeListener(OnFocusModeChangeListener iFocusModeWidget$OnFocusModeChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setTopMode(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void toggle() {
    }
}

