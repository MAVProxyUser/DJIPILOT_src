package com.dji.industry.pilot.manualflight.livevideo.widgets.palette;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyXMLWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;

public class PaletteColorBarLazyWidget extends BaseLazyXMLWidget implements ICameraLayer, IScreenShotView {
    private ImageView flE;
    private TextView flF;
    private TextView flG;
    private TextView flH;
    private TextView flI;
    private TextView flJ;

    public PaletteColorBarLazyWidget(Context context0) {
        this(context0, null);
    }

    public PaletteColorBarLazyWidget(Context context0, AttributeSet attributeSet0) {
    }

    public PaletteColorBarLazyWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) {
        this.flF.setText(s);
        this.flG.setText(s1);
        this.flH.setText(s2);
        this.flI.setText(s3);
        this.flJ.setText(s4);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PaletteColorBarLazyWidget.74Bf4iJsyPmJq5RARp46RIv8Spw(this, screenShotType0));
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public void aDd() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public BaseLazyWidgetKeyLogic aDg() {
    }

    protected PaletteKeyLogic biY() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyXMLWidget
    public int getLazyXMLWidgetResID() {
        return 0x7F0D0190;  // layout:layout_palette_color_bar
    }

    public static void lambda$74Bf4iJsyPmJq5RARp46RIv8Spw(PaletteColorBarLazyWidget paletteColorBarLazyWidget0, ScreenShotType screenShotType0, SingleEmitter singleEmitter0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer.cameralayer.ICameraLayer
    public void setCameraIndex(CameraIndex cameraIndex0) {
    }

    public void setPaletteColorBarRes(int v) {
    }

    public void setTemperatureVisible(boolean z) {
    }
}

