package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class HyperanalyticExitBtn extends ImageView implements KeyView {
    private static final String TAG;
    private KeyPresenter dtQ;
    private int dwT;
    private DJIKey eXJ;
    protected CompositeDisposable mCompositeDisposable;

    public HyperanalyticExitBtn(Context context0) {
        super(context0);
        this.dwT = 0;
        this.init();
    }

    public HyperanalyticExitBtn(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dwT = 0;
        this.init();
    }

    public HyperanalyticExitBtn(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void asD() {
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eXJ = CameraKey.create("FlatCameraMode", this.dwT);
    }

    private void init() {
        this.setClickable(true);
        this.mCompositeDisposable = new CompositeDisposable();
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.View
    public boolean performClick() {
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(keyPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eXJ, FlatCameraMode.PHOTO_SINGLE).retry(3L).subscribe());
        }
        return super.performClick();
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

