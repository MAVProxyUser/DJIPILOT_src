package com.dji.industry.pilot.manualflight.camera.mfdemarcate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.SettingsDefinitions.FocusStatus;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo.MFDemarcateState;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;

public class MFDemarcateView extends LinearLayout implements KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private CameraIndex duJ;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private DJIKey eZe;
    private DJIKey eZi;
    private DJIKey eZj;
    private DJIKey eZk;
    private MFDemarcateState eZl;
    private FocusStatus eZm;
    private MFDemarcateHelper eZn;
    private boolean eZo;
    TextView mCancelBtn;
    TextView mContent;
    TextView mSureBtn;
    TextView mTitle;

    public MFDemarcateView(Context context0) {
    }

    public MFDemarcateView(Context context0, AttributeSet attributeSet0) {
    }

    public MFDemarcateView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.eZl = MFDemarcateState.NOT_DEMARCATE;
        this.eZm = FocusStatus.UNKNOWN;
        this.duJ = CameraIndex.CAMERA_1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
        if(events$CameraSettingExposurePanelControlEvent0.getIndex() == this.duJ.value()) {
            this.eBS = events$CameraSettingExposurePanelControlEvent0.dYu();
            this.bdk();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusStatus settingsDefinitions$FocusStatus0) {
    }

    private void asD() {
    }

    public void bcX() {
        this.eZo = false;
        this.bdm();
    }

    private void bdj() {
        this.eBP = UXSDKEventBus.getInstance().register(CameraSettingAdvancedPanelControlEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new -..Lambda.MFDemarcateView.2S0pFo9E82iWxjCRjLhKXL8aC1w(this));
        this.eBQ = UXSDKEventBus.getInstance().register(CameraSettingExposurePanelControlEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new -..Lambda.MFDemarcateView.H9g0PQFAzMqr3hhCMaMC5vJRuxw(this));
    }

    private void bdk() {
    }

    private void bdl() {
    }

    private void bdm() {
    }

    private void bdn() {
    }

    public void bdo() {
    }

    public boolean bdp() {
    }

    private void initialize() {
    }

    public static void lambda$2S0pFo9E82iWxjCRjLhKXL8aC1w(MFDemarcateView mFDemarcateView0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    public static void lambda$H9g0PQFAzMqr3hhCMaMC5vJRuxw(MFDemarcateView mFDemarcateView0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        Subscription subscription0 = this.eBP;
        if(subscription0 != null) {
            subscription0.unsubscribe();
        }
        Subscription subscription1 = this.eBQ;
        if(subscription1 != null) {
            subscription1.unsubscribe();
        }
        this.drg.onStop();
        if(this.eZl == MFDemarcateState.DEMARCATING) {
            this.eZn.bdh();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
    }

    public void showView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

