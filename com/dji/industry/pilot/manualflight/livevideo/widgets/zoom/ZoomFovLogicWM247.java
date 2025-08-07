package com.dji.industry.pilot.manualflight.livevideo.widgets.zoom;

import android.graphics.RectF;
import com.dji.industry.pilot.common.event.SimpleEvent;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.HybridZoomSpec;
import dji.common.camera.ZoomRelativeFov;
import dji.keysdk.DJIKey;

public class ZoomFovLogicWM247 extends ZoomFovLogic {
    private static final String TAG;
    private DisplayMode cKM;
    private int dwT;
    private DJIKey fcz;
    private HybridZoomSpec fkA;
    private DJIKey fth;
    private boolean fuA;
    private static final RectF fuH;
    private static final RectF fuI;
    private DJIKey fuJ;
    private DJIKey fuK;
    private ZoomRelativeFov fuL;
    private ZoomRelativeFov fuM;
    private int fuN;
    private Object fuO;
    private float fuy;
    private boolean fuz;

    static {
    }

    public ZoomFovLogicWM247(ZoomFovLazyWidget zoomFovLazyWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomFovLogicWM247 zoomFovLogicWM2470, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomRelativeFov zoomRelativeFov0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void asD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void biD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void dispose() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void hide() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void setCameraKeyIndex(int v) {
    }

    private void show() {
        if(this.flb != null && this.cKM == DisplayMode.THERMAL_ONLY) {
            if(this.fuM != null && ((this.fuM.getTargetFovRectF().equals(ZoomFovLogicWM247.fuH)) || (this.fuM.getTargetFovRectF().equals(ZoomFovLogicWM247.fuI)))) {
                return;
            }
            ((ZoomFovLazyWidget)this.flb).setVisibility(0);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogicWM247.1 {
        final ZoomFovLogicWM247 fuP;

        com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogicWM247.1(ZoomFovLogicWM247 zoomFovLogicWM2470) {
        }

        public void onCameraZoomManual(SimpleEvent simpleEvent0) {
        }
    }

}

