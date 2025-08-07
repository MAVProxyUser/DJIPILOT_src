package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.keysdk.DJIKey;

public class LaserButton extends CheckableImageButton implements View.OnClickListener, KeyView {
    private static final String TAG;
    private DisplayMode cKM;
    private final KeyPresenter drg;
    private DJIKey dvq;
    private int dwT;
    private Presenter eWD;
    private DJIKey eYz;
    private DJIKey fcz;
    private boolean feD;

    public LaserButton(Context context0) {
        this(context0, null);
    }

    public LaserButton(Context context0, AttributeSet attributeSet0) {
    }

    public LaserButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void atd() {
    }

    public void bgB() {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.drg.onStop();
    }

    public void setKeyIndex(int v) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

