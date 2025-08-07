package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.thread.StaticHandler.StaticHoler;
import com.dji.industry.pandora.uikit.layout.DraggableLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data.KeepPositionShotData;
import com.dji.industry.pilot.utils.CameraUtils;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.LaserMeasureInformation;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;

public class LaserRangingView extends DraggableLayout implements StaticHoler, KeyView, IScreenShotView {
    private KeyPresenter drg;
    private int dwT;
    private DJIKey eYA;
    private boolean eYB;
    private float eYC;
    private float eYD;
    private PointF eYE;
    private DJIKey eYz;
    protected ImageView mImgBg;

    public LaserRangingView(Context context0) {
    }

    public LaserRangingView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dwT = -1;
        this.eYC = -1.0f;
        this.eYD = -1.0f;
        LayoutInflater.from(context0).inflate(0x7F0D008E, this, true);  // layout:camera_laser_ranging_view
        ButterKnife.bind(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0, SingleEmitter singleEmitter0) throws Exception {
        if(screenShotType0 == ScreenShotType.LASER_RANGING) {
            ArrayList arrayList0 = new ArrayList();
            arrayList0.add(new KeepPositionShotData(this.mImgBg));
            singleEmitter0.onSuccess(arrayList0);
            return;
        }
        singleEmitter0.onSuccess(new ArrayList());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserMeasureInformation laserMeasureInformation0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LaserRangingView.yrINisAMCOVl-9dNLU0AVX5In6w(this, screenShotType0));
    }

    private void asD() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eYz = CameraKey.create("LaserEnabled", this.dwT);
        this.eYA = CameraKey.createLensKey("LaserMeasureInformation", this.dwT, CommonUtil.getCurrentLensIndex(this.dwT));
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eYz);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eYA);
        this.drg.onStart();
    }

    public void bcX() {
        this.setVisibility(8);
    }

    @Override  // com.dji.industry.pandora.thread.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public static void lambda$yrINisAMCOVl-9dNLU0AVX5In6w(LaserRangingView laserRangingView0, ScreenShotType screenShotType0, SingleEmitter singleEmitter0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DraggableLayout
    public void onSizeChanged(int v, int v1, int v2, int v3) {
        int v5;
        int v4;
        super.onSizeChanged(v, v1, v2, v3);
        if(this.eYE == null) {
            v4 = (this.getWidth() - this.mImgBg.getWidth()) / 2;
            v5 = (this.getHeight() - this.mImgBg.getHeight()) / 2;
        }
        else {
            v4 = (int)(((float)this.getWidth()) * this.eYE.x / 100.0f - ((float)(this.mImgBg.getWidth() / 2)));
            v5 = (int)(((float)this.getHeight()) * this.eYE.y / 100.0f - ((float)(this.mImgBg.getHeight() / 2)));
        }
        this.r(v4, v5);
    }

    private void r(int v, int v1) {
    }

    public void setKeyIndex(int v) {
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_set_zoom_multi", Integer.valueOf(v));
        int v1 = 8;
        if(CameraUtils.wR(v)) {
            this.setVisibility(8);
            return;
        }
        if(this.eYB) {
            v1 = 0;
        }
        this.setVisibility(v1);
        if(this.dwT != v) {
            this.dwT = v;
            KeyPresenter keyPresenter0 = this.drg;
            if(keyPresenter0 != null) {
                keyPresenter0.onStop();
            }
            this.asD();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.eYz)) {
            this.eYB = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

