package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.HybridZoomSpec;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;

public class ThermalDigitalZoomWidget extends LinearLayout implements KeyView {
    private DisplayMode cKM;
    private KeyPresenter drg;
    private DJIKey dvq;
    private CameraMode dwF;
    private CameraType dwG;
    private int dwT;
    private DJIKey dwy;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private DJIKey fcz;
    private static final String[] fdc;
    private DJIKey fdj;
    private ThermalDigitalZoomFactor fdm;
    private HybridZoomSpec fkA;
    private PIPPosition fkz;
    private int ftf;
    private DJIKey ftg;
    private DJIKey fth;
    private DJIKey fti;
    private int ftj;
    TextView mDisplayModeTv;
    ImageView mDownLevelBtn;
    ImageView mUpLevelBtn;
    TextView mZoomText;

    static {
    }

    public ThermalDigitalZoomWidget(Context context0) {
    }

    public ThermalDigitalZoomWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ThermalDigitalZoomWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ThermalDigitalZoomWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.ftf = 5;
        this.dwT = -1;
        this.fdm = ThermalDigitalZoomFactor.X_1;
        this.cKM = DisplayMode.VISUAL_ONLY;
        this.fkz = PIPPosition.SIDE_BY_SIDE;
        this.dwG = CameraType.OTHER;
        this.dwF = CameraMode.UNKNOWN;
        this.ftj = 5;
        this.initView();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    private void bif() {
    }

    private boolean biq() {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwG)) {
            return false;
        }
        return this.cKM == DisplayMode.VISUAL_ONLY ? false : !this.eBR && !this.eBS;
    }

    private void bjF() {
        this.mDownLevelBtn.setImageResource((this.fdm.value() == 0 ? 0x7F080288 : 0x7F080287));  // drawable:focal_zoom_slider_minus_unclick
        this.mUpLevelBtn.setImageResource((this.fdm.value() == this.ftj - 1 ? 0x7F08028A : 0x7F080289));  // drawable:focal_zoom_slider_plus_unclick
    }

    private void initView() {
    }

    public static void lambda$2HsEyQKZ6UhnGoXcAtPR8-CATfg(ThermalDigitalZoomWidget thermalDigitalZoomWidget0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$bZsiy8otCirC4mzQc95smNDYmBM(ThermalDigitalZoomWidget thermalDigitalZoomWidget0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A0681})  // id:level_down
    public void onClickDown() {
        if(this.ftj == 1) {
            return;
        }
        int v = this.fdm.value();
        if(v == 0) {
            return;
        }
        int v1 = (v - 1) % this.ftj;
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftg, ThermalDigitalZoomFactor.values()[v1]).subscribe();
        DJILog.d(("scale=" + ((int)Math.pow(2.0, v1)) + " spec=" + this.fkA + " displaymode=" + this.cKM + " pip=" + this.fkz), new Object[0]);
    }

    public void onClickUp() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setCameraIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.ftg)) {
            this.fdm = (ThermalDigitalZoomFactor)object0;
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            this.cKM = (DisplayMode)object0;
            return;
        }
        if(dJIKey0.equals(this.fdj)) {
            this.fkz = (PIPPosition)object0;
            return;
        }
        if(dJIKey0.equals(this.fti)) {
            this.fkA = (HybridZoomSpec)object0;
            return;
        }
        if(dJIKey0.equals(this.dvq)) {
            this.dwG = (CameraType)object0;
            return;
        }
        if(dJIKey0.equals(this.dwy)) {
            this.dwF = (CameraMode)object0;
            DJILog.d(("mCameraMode: " + this.dwF), new Object[0]);
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalDigitalZoomWidget.1 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

