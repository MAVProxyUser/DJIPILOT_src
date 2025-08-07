package com.dji.industry.pilot.manualflight.livevideo.widgets.laserinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyXMLWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.internal.logics.CommonUtil;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;

public class LaserInfoLazyWidget extends BaseLazyXMLWidget implements ICameraLayer, IScreenShotView {
    private View flj;
    private TextView flk;
    private TextView fll;
    private View flm;
    private int fln;
    private TextView mDistanceTv;

    public LaserInfoLazyWidget(Context context0) {
        this(context0, null);
    }

    public LaserInfoLazyWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LaserInfoLazyWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public void aDd() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public BaseLazyWidgetKeyLogic aDg() {
    }

    private void ak(View view0) {
    }

    private void al(View view0) {
    }

    protected LaserInfoKeyLogic biL() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyXMLWidget
    public int getLazyXMLWidgetResID() {
    }

    public void is(boolean z) {
    }

    public static void lambda$7JQKAC8IeAXU3uSmoLSxzLfvYRY(LaserInfoLazyWidget laserInfoLazyWidget0, View view0) {
    }

    public static void lambda$v-2YgnwCTtvNRTXUkvhzWs0HItA(LaserInfoLazyWidget laserInfoLazyWidget0, ScreenShotType screenShotType0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$zmYubAfAPikAH_m0dVM8E74P1ok(LaserInfoLazyWidget laserInfoLazyWidget0, View view0) {
    }

    public void setAltitude(String s) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer
    public void setCameraIndex(CameraIndex cameraIndex0) {
        if(CommonUtil.isGD610Camera(cameraIndex0.value())) {
            if(this.biB()) {
                ((LaserInfoKeyLogic)this.fkZ).setCameraKeyIndex(cameraIndex0.value());
                return;
            }
            this.biz();
            ((LaserInfoKeyLogic)this.fkZ).setCameraKeyIndex(cameraIndex0.value());
            return;
        }
        if(this.biB()) {
            this.biA();
        }
    }

    public void setDistance(String s) {
        if(!this.mDistanceTv.getText().equals(s)) {
            this.mDistanceTv.setText(s);
        }
    }

    public void setGPS(String s) {
    }
}

