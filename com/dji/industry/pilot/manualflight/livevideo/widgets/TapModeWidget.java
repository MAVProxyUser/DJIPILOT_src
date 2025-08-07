package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoMediator.TapMode;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class TapModeWidget extends FrameLayout implements View.OnClickListener, KeyView {
    private KeyPresenter drg;
    private CameraMode dwF;
    private int dwT;
    private DJIKey dwy;
    private static int[] fgm;
    private PopupWindow fgn;
    protected TapMode fgo;
    private DJIKey fgp;
    private int fgq;
    protected CompositeDisposable mCompositeDisposable;
    ImageButton mCurrentTapModeIv;
    ImageView mTapModeBtn;

    static {
    }

    public TapModeWidget(Context context0) {
    }

    public TapModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public TapModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) throws Exception {
    }

    private void asD() {
    }

    private void bhp() {
    }

    private void bhq() {
    }

    private void bhr() {
        this.mTapModeBtn.setImageResource(0x7F080484);  // drawable:ic_mode_inactive
    }

    private void ik(boolean z) {
    }

    private void init() {
    }

    public static void lambda$rzZs_oxDkNoqfA1fn2NtyL6CLd4(TapModeWidget tapModeWidget0) {
        tapModeWidget0.bhr();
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

    public void setKeyIndex(int v) {
        this.dwT = v;
        this.asD();
        this.bhq();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dwy)) {
            this.bhq();
            return;
        }
        if((dJIKey0.equals(this.fgp)) && this.fgo == TapMode.TAP_ZOOM) {
            this.mCurrentTapModeIv.setImageResource(TapModeWidget.fgm[this.fgq - 1]);
        }
    }
}

