package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.CameraUtils;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class FFCWidget extends AppCompatImageView implements View.OnClickListener, KeyView {
    private DisplayMode cKM;
    private KeyPresenter drg;
    private DJIKey dvq;
    private CameraType dwG;
    private int dwT;
    private DJIKey fcz;
    private CameraType fdf;
    private DJIKey fte;
    private CompositeDisposable mCompositeDisposable;

    public FFCWidget(Context context0) {
        super(context0);
        this.cKM = DisplayMode.THERMAL_ONLY;
        this.OO000000000(context0);
    }

    public FFCWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FFCWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void OO000000000(Context context0) {
    }

    private void QQO(Boolean boolean0) throws Exception {
    }

    private void asD() {
    }

    public void bgH() {
    }

    private void bjE() {
        if(this.dwG != CameraType.DJICameraTypeTau336 && this.dwG != CameraType.DJICameraTypeTau640) {
            if(((CameraUtils.Wwwwwwwwwwwwwwwwwwwwww(this.dwG)) || (CommonUtil.isGD610SlaveCamera(this.dwT))) && (this.cKM != null && this.cKM != DisplayMode.VISUAL_ONLY && this.cKM != DisplayMode.PIP)) {
                this.setVisibility(0);
                return;
            }
            this.setVisibility(8);
            return;
        }
        this.setVisibility(0);
    }

    public static void lambda$N2dUl_hg-w-cSmXNpfeYVZylsRY(FFCWidget fFCWidget0, Boolean boolean0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        DJIKey dJIKey0 = this.fte;
        if(dJIKey0 != null) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, new Object[0]).subscribe(new -..Lambda.FFCWidget.N2dUl_hg-w-cSmXNpfeYVZylsRY(this)));
        }
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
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

