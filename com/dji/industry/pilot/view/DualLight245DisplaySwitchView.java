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
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.disposables.CompositeDisposable;

public class DualLight245DisplaySwitchView extends RelativeLayout implements View.OnClickListener, KeyView {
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
    private String eFQ;
    private DJIKey faQ;
    private DJIKey faR;
    private DJIKey faS;
    private DJIKey faT;
    private ShootPhotoMode fba;
    private ResolutionAndFrameRate fbb;
    private boolean fbg;
    private boolean fbh;
    private DJIKey fcz;
    private CameraMode fiE;
    private static final String ftb;
    private DJIKey ftc;
    private DisplayMode gHf;
    private DisplayMode gHg;
    private CompositeDisposable mCompositeDisposable;
    Button mMsxOtherSwitcher;
    Button mVisibleIrSwitcher;

    public DualLight245DisplaySwitchView(Context context0) {
    }

    public DualLight245DisplaySwitchView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public DualLight245DisplaySwitchView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
        if(events$CameraSettingAdvancedPanelControlEvent0.getIndex() == this.dwT) {
            this.eBR = events$CameraSettingAdvancedPanelControlEvent0.dYu();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        if(events$CameraSettingExposurePanelControlEvent0.getIndex() == this.dwT) {
            this.eBS = events$CameraSettingExposurePanelControlEvent0.dYu();
        }
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode settingsDefinitions$DisplayMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button button0, Boolean boolean0) throws Exception {
    }

    private void asD() {
    }

    private void atd() {
    }

    private void bPn() {
    }

    private void bPo() {
    }

    private boolean bga() {
    }

    public int getKeyIndex() {
    }

    private void init() {
    }

    private void initListeners() {
    }

    public static void lambda$HnEoxbcP6sPWdlMTXHWpuzXSRcg(DualLight245DisplaySwitchView dualLight245DisplaySwitchView0, Button button0, Boolean boolean0) {
    }

    public static void lambda$W1RQw4wVQ_k6vX5QJ4kU1Y9b7jE(DualLight245DisplaySwitchView dualLight245DisplaySwitchView0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$nWwka1xdM056ql4xqDoU_lIxogk(DualLight245DisplaySwitchView dualLight245DisplaySwitchView0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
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

    public void onEventRCButton(RCButtonEvent rCButtonEvent0) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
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

