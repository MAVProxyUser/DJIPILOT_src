package com.dji.industry.pilot.manualflight.livevideo.widgets.palette;

import android.content.res.TypedArray;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataCameraGetPushTauParam.MeasuringStatus;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.TemperatureUnitChangedEvent;

public class PaletteKeyLogic extends BaseLazyWidgetKeyLogic {
    private static final String TAG;
    private int dwT;
    private DJIKey dzu;
    private MeasuringStatus eYX;
    private DJIKey flK;
    private DJIKey flL;
    private DJIKey flM;
    private DJIKey flN;
    private DJIKey flO;
    private DJIKey flP;
    private DJIKey flQ;
    private ThermalPalette flR;
    private ThermalPalette[] flS;
    private TypedArray flT;
    private int flU;
    private int flV;
    private int flW;
    private int flX;
    protected int flY;
    private boolean flZ;
    private Subscription fma;

    public PaletteKeyLogic(PaletteColorBarLazyWidget paletteColorBarLazyWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnitChangedEvent events$TemperatureUnitChangedEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void asD() {
    }

    private void biZ() {
        if(this.flR != ThermalPalette.UNKNOWN && (this.flS != null && this.flS.length > 0)) {
            for(int v = 0; true; ++v) {
                ThermalPalette[] arr_settingsDefinitions$ThermalPalette = this.flS;
                if(v >= arr_settingsDefinitions$ThermalPalette.length) {
                    break;
                }
                if(arr_settingsDefinitions$ThermalPalette[v] == this.flR && v < this.flT.length()) {
                    ((PaletteColorBarLazyWidget)this.flb).setVisibility(0);
                    if((this.flR == ThermalPalette.WHITE_HOT || this.flR == ThermalPalette.BLACK_HOT) && (this.flZ)) {
                        ((PaletteColorBarLazyWidget)this.flb).setPaletteColorBarRes(0x7F08097D);  // drawable:thermal_camera_color_bar_ironred
                        return;
                    }
                    ((PaletteColorBarLazyWidget)this.flb).setPaletteColorBarRes(this.flT.getResourceId(v, 0));
                    return;
                }
            }
            ((PaletteColorBarLazyWidget)this.flb).setVisibility(8);
            return;
        }
        ((PaletteColorBarLazyWidget)this.flb).setVisibility(8);
    }

    private void bja() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void dispose() {
    }

    protected String getUnitStr() {
        int v = this.flY;
        if(v == 0) {
            return "°F";
        }
        return v == 2 ? "K" : "℃";
    }

    public void hide() {
    }

    private void init() {
    }

    private int rd(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void setCameraKeyIndex(int v) {
    }

    private void show() {
        ((PaletteColorBarLazyWidget)this.flb).setVisibility(0);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

