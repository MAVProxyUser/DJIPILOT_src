package com.dji.industry.pilot.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.HybridZoomSpec;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.disposables.CompositeDisposable;

public class DualLight247DisplaySwitchView extends RelativeLayout implements View.OnClickListener, KeyView {
    private static final String TAG;
    private boolean dHQ;
    private DJIKey dSx;
    private KeyPresenter drg;
    private boolean dwK;
    private int dwT;
    private DJIKey dwy;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private DJIKey faQ;
    private DJIKey faR;
    private DJIKey faS;
    private DJIKey faT;
    private ShootPhotoMode fba;
    private ResolutionAndFrameRate fbb;
    private boolean fbg;
    private boolean fbh;
    private DJIKey fcz;
    private static final String[] fdc;
    private ThermalDigitalZoomFactor fdm;
    private CameraMode fiE;
    private HybridZoomSpec fkA;
    private PIPPosition fkz;
    private DJIKey ftg;
    private DJIKey fth;
    private DJIKey fti;
    private DisplayMode gHf;
    private DisplayMode gHg;
    private DJIKey gHi;
    private int gHj;
    private CompositeDisposable mCompositeDisposable;
    Button mSideBySideSwitcher;
    Button mVisibleIrSwitcher;

    static {
    }

    public DualLight247DisplaySwitchView(Context context0) {
        this(context0, null);
    }

    public DualLight247DisplaySwitchView(Context context0, AttributeSet attributeSet0) {
    }

    public DualLight247DisplaySwitchView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static void IIlllll(Boolean boolean0) throws Exception {
        DJILog.d("设置分屏成功", new Object[0]);
    }

    private static void QQO(Boolean boolean0) throws Exception {
    }

    private static void V(Throwable throwable0) throws Exception {
        DJILog.logWriteD(DualLight247DisplaySwitchView.TAG, "设置分屏失败:" + throwable0.getMessage(), DualLight247DisplaySwitchView.TAG);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        if(events$CameraSettingExposurePanelControlEvent0.getIndex() == this.dwT) {
            this.eBS = events$CameraSettingExposurePanelControlEvent0.dYu();
        }
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode settingsDefinitions$DisplayMode0) {
    }

    private static void Xxxxxxxxxxx(Throwable throwable0) throws Exception {
    }

    private void asD() {
    }

    private void atd() {
        this.setVisibility(0);
    }

    private void bPn() {
    }

    private void bPo() {
    }

    private boolean bga() {
        return (this.dwK) && (this.fbg) && this.gHf == DisplayMode.VISUAL_ONLY && (this.fbh) && !this.eBR && !this.eBS && (this.fiE != CameraMode.SHOOT_PHOTO || this.fba != ShootPhotoMode.PANORAMA) && (this.fiE != CameraMode.RECORD_VIDEO || this.fbb.getResolution() == VideoResolution.RESOLUTION_1920x1080);
    }

    public int getKeyIndex() {
    }

    private void init() {
    }

    private void initListeners() {
    }

    public static void lambda$MWo8PkbwnZ3AqAM_ZKDswaRRmyg(Boolean boolean0) {
        DualLight247DisplaySwitchView.QQO(boolean0);
    }

    public static void lambda$Mhp5XQlTagaOj-scROc_rJrB3z8(DualLight247DisplaySwitchView dualLight247DisplaySwitchView0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$NSo6CswBn9nOEbrryV5A92fDiTk(Throwable throwable0) {
    }

    public static void lambda$Nw4HR1Hx3rKhEyyIXb9Yp3AzDXA(DualLight247DisplaySwitchView dualLight247DisplaySwitchView0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        dualLight247DisplaySwitchView0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(events$CameraSettingExposurePanelControlEvent0);
    }

    public static void lambda$aUVqKWXdbMrbrx5kIl10mQoncnY(Boolean boolean0) {
    }

    public static void lambda$glajaaSVW_wZurmM510K_FNDAn0(Throwable throwable0) {
    }

    private DisplayMode mp(String s) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("RC_Button_Event")}, thread = EventThread.MAIN_THREAD)
    public void onEventRCButton(RCButtonEvent rCButtonEvent0) {
        if((rCButtonEvent0.anZ() == 6 ? rCButtonEvent0.aoa() : rCButtonEvent0.aob()) == 201) {
            this.bPo();
        }
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    public void setKeyIndex(int v) {
        this.dwT = v;
        this.asD();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

