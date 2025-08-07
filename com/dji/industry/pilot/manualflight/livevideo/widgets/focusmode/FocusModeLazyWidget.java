package com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyViewWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;

public class FocusModeLazyWidget extends BaseLazyViewWidget implements IFocusModeWidget {
    private static final String TAG;
    private int dCi;
    private String fiX;
    private OnFocusModeChangeListener fkG;
    private IFocusModeWidget fkK;

    public FocusModeLazyWidget(Context context0) {
    }

    public FocusModeLazyWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FocusModeLazyWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public void aDd() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public BaseLazyWidgetKeyLogic aDg() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyViewWidget
    public void bij() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void bir() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void bis() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public boolean bit() {
    }

    protected FocusModeKeyLogic biu() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public View getView() {
    }

    public void setCameraKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setChecked(boolean z) {
        if(this.biB()) {
            this.fkK.setChecked(z);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.IFocusModeWidget
    public void setClickAble(boolean z) {
        if(this.biB()) {
            this.fkK.setClickAble(z);
        }
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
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

