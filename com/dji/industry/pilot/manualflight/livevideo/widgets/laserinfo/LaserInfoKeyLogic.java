package com.dji.industry.pilot.manualflight.livevideo.widgets.laserinfo;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Diagnostics;
import com.dji.industry.pilot.domain.model.DiagnosticsError;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotTool;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.dji.industry.pilot.tracking.pinpoint.PinPointService;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.LaserError;
import dji.common.camera.LaserMeasureInformation;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.Disposable;
import java.text.DecimalFormat;

public class LaserInfoKeyLogic extends BaseLazyWidgetKeyLogic {
    private static final String TAG;
    private DisplayMode cKM;
    private ViewState dDf;
    private boolean dtA;
    private int dwT;
    private int dyX;
    private static DecimalFormat dys;
    private String dyz;
    private DJIKey dzb;
    private Location2D dzd;
    private boolean dze;
    private ScreenShotTool dzt;
    private DJIKey eYA;
    private boolean eYB;
    private DJIKey eYz;
    private DJIKey faO;
    private CameraVideoStreamSource faX;
    private DJIKey fcE;
    private MeteringMode fcG;
    private boolean fkX;
    private static final String flc;
    private boolean fld;
    private LaserMeasureInformation fle;
    private LaserError flf;
    private boolean flg;
    private int flh;
    private Disposable fli;
    private double mLatitude;
    private double mLongitude;

    static {
    }

    public LaserInfoKeyLogic(LaserInfoLazyWidget laserInfoLazyWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        this.dDf = swappableLayout$ViewState0;
        this.biK();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserMeasureInformation laserMeasureInformation0) {
        int v = laserMeasureInformation0.getLaserError() == LaserError.TOO_CLOSE || laserMeasureInformation0.getLaserError() == LaserError.TOO_FAR ? 1 : 0;
        LaserError laserError0 = laserMeasureInformation0.getLaserError();
        if(((this.flg) || this.flf != laserError0) && (this.eYB)) {
            this.flg = false;
            this.flf = laserError0;
            this.bgA();
            Diagnostics diagnostics0 = new Builder(DiagnosticsType.CAMERA).ma(this.flh).gv((laserMeasureInformation0.getLaserError() == LaserError.TOO_CLOSE ? "Object too close to laser rangefinder" : "Object too far for laser rangefinder")).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING).mb(DiagnosticsError.CUSTOMER_USE_ERROR.value()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((v == 0 ? Action.Remove : Action.Insert)).apo();
            RxBus.aWN().post(diagnostics0);
        }
        if(v != 0) {
            this.biH();
            return;
        }
        this.bgA();
        this.fle = laserMeasureInformation0;
        this.mLatitude = this.fle.getTargetLocation().getLatitude();
        this.mLongitude = this.fle.getTargetLocation().getLongitude();
        this.biI();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void asD() {
    }

    private void atD() {
    }

    public void atP() {
        ScreenShotTool screenShotTool0 = this.dzt;
        if(screenShotTool0 != null) {
            screenShotTool0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType.LASER_RANGING);
        }
    }

    private void bW(Boolean boolean0) throws Exception {
        this.biK();
    }

    private void bgA() {
        Diagnostics diagnostics0 = new Builder(DiagnosticsType.CAMERA).ma(this.flh).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.ABNORMAL).gv("Object too far for laser rangefinder").mb(DiagnosticsError.CUSTOMER_USE_ERROR.value()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Remove).apo();
        RxBus.aWN().post(diagnostics0);
    }

    private void bgd() {
    }

    public void biF() {
    }

    private void biG() {
        if(this.faX == CameraVideoStreamSource.INFRARED_THERMAL && this.fcG == MeteringMode.AVERAGE) {
            return;
        }
        if(this.flb != null) {
            ((LaserInfoLazyWidget)this.flb).setVisibility(0);
            new SimpleEvent("tag_on_temperature_widget_state", Boolean.valueOf(true), this.dwT).send();
        }
    }

    private void biH() {
    }

    private void biI() {
    }

    private void biJ() {
        if(this.dzd != null && !this.dzd.Wwwwwwwwwwwwwwwwwww(this.mLatitude, this.mLongitude) && !this.dze) {
            return;
        }
        if(!Double.isNaN(this.mLatitude) && !Double.isNaN(this.mLongitude)) {
            if(this.fle.getLaserError() == LaserError.NO_SIGNAL) {
                ((LaserInfoLazyWidget)this.flb).setGPS("N/A");
                return;
            }
            this.dzd = new Location2D(this.mLatitude, this.mLongitude);
            ((LaserInfoLazyWidget)this.flb).setGPS(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLatitude, this.mLongitude, this.dyX, this.fld));
        }
    }

    private void biK() {
        if((this.eYB) && (PinPointService.getInstance().bDO()) && !this.fkX && this.dDf == ViewState.Maximal) {
            this.biG();
            return;
        }
        this.biF();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void dispose() {
    }

    public void is(boolean z) {
    }

    public static void lambda$56Os3HnFHNKjS0mWcWAGEeZDoII(LaserInfoKeyLogic laserInfoKeyLogic0, Boolean boolean0) {
        laserInfoKeyLogic0.bW(boolean0);
    }

    public void onCameraIndexChanged(Integer integer0) {
    }

    public void onEventGPSFormatPatternChanged(Integer integer0) {
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    public void onRngLaserWidgetState(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void setCameraKeyIndex(int v) {
        if(CommonUtil.isGD610Camera(v)) {
            this.dwT = v;
            this.biD();
            this.biK();
            return;
        }
        this.biE();
        this.biF();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

