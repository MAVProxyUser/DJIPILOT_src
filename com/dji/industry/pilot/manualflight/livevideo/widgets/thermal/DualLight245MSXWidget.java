package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.utils.CameraWM246UserGuideEx;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;

public class DualLight245MSXWidget extends AppCompatImageView implements View.OnClickListener, KeyView {
    private DisplayMode cKM;
    private KeyPresenter drg;
    private int dwT;
    private String eFQ;
    private Presenter eWD;
    private DJIKey fcz;
    private static final String ftb;
    private DJIKey ftc;
    private PopupWindow ftd;

    public DualLight245MSXWidget(Context context0) {
        super(context0);
        this.dwT = -1;
        this.initView();
    }

    public DualLight245MSXWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DualLight245MSXWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aPN() {
    }

    private void asD() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 == null) {
            return;
        }
        keyPresenter0.onStop();
        this.fcz = CameraKey.createLensKey("DisplayModeForXT2", this.dwT, CommonUtil.getIrLensIndex(this.dwT));
        this.ftc = ProductKey.create("FirmwarePackageVersion");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftc);
        this.drg.onStart();
    }

    public void bgH() {
    }

    private void bjE() {
        this.setVisibility((this.isShow() ? 0 : 8));
        if(this.isShow()) {
            CameraWM246UserGuideEx.Kkkkkkkkk(this.getContext(), this.dwT);
        }
    }

    private void initView() {
    }

    private boolean isShow() {
    }

    public static void lambda$rTSEETmBhO1oOFBkG0OEY3AcyEA(DualLight245MSXWidget dualLight245MSXWidget0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    public void setKeyIndex(int v) {
        this.dwT = v;
        this.asD();
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if((dJIKey0.equals(this.fcz)) || (dJIKey0.equals(this.ftc))) {
            this.bjE();
        }
    }
}

