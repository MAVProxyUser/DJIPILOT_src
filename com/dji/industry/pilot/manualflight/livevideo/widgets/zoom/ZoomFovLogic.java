package com.dji.industry.pilot.manualflight.livevideo.widgets.zoom;

import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.ZoomRelativeFov;
import dji.keysdk.DJIKey;

public class ZoomFovLogic extends BaseLazyWidgetKeyLogic {
    private static final String TAG;
    private int dwT;
    private FlatCameraMode fcQ;
    private DJIKey ffQ;
    private boolean fuA;
    private DJIKey fuB;
    private DJIKey fuC;
    private ZoomRelativeFov fuD;
    private ZoomRelativeFov fuE;
    private ZoomRelativeFov fuF;
    private ZoomRelativeFov fuG;
    private float fuy;
    private boolean fuz;

    public ZoomFovLogic(ZoomFovLazyWidget zoomFovLazyWidget0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomRelativeFov zoomRelativeFov0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void asD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void biD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void dispose() {
    }

    public void hide() {
    }

    @Subscribe(tags = {@Tag("tag_camera_zoom_manual")}, thread = EventThread.MAIN_THREAD)
    public void onCameraZoomManual(SimpleEvent simpleEvent0) {
        this.fuz = ((Boolean)simpleEvent0.getValue()).booleanValue();
    }

    public void onSetZoomMultiEvent(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void setCameraKeyIndex(int v) {
    }

    private void show() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.zoom.ZoomFovLogic.1 {
        static final int[] $SwitchMap$dji$common$camera$CameraVideoStreamSource;

        static {
        }
    }

}

