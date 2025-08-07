package com.dji.industry.pilot.manualflight.camera;

import android.app.Activity;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager;
import com.dji.industry.pilot.playback.data.model.album.Album;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SuperResolutionState;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.ui.internal.Events.CameraHyperanalyticTipControlEvent;
import io.reactivex.disposables.CompositeDisposable;

public class HyperanalyticTipUIDelegate implements KeyView {
    private static final String TAG;
    private DJIKey cBR;
    private boolean dDS;
    private KeyPresenter drg;
    private int dwT;
    private Activity eQx;
    private DJIKey eXJ;
    private DJIKey eXL;
    private SuperResolutionState eXW;
    private static final int[] eYm;
    private DJIKey eYn;
    private DJIKey eYo;
    private DJIKey eYp;
    private boolean eYr;
    private SuperResolutionStatus eYs;
    private SuperResolutionState eYt;
    private FlatCameraMode eYu;
    private SimpleDialog eYv;
    private SimpleDialog eYw;
    private Subscription eYy;
    private SimpleDialog eim;
    protected CompositeDisposable mCompositeDisposable;

    static {
    }

    public HyperanalyticTipUIDelegate(Activity activity0) {
    }

    private static void Illllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Illlllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illlllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Illllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SuperResolutionStatus settingsDefinitions$SuperResolutionStatus0) {
        if(settingsDefinitions$SuperResolutionStatus0 == SuperResolutionStatus.TIP_OUT_OF_ZOOM) {
            ToastBox.dh(AndUtil.iY(HyperanalyticTipUIDelegate.eYm[settingsDefinitions$SuperResolutionStatus0.value()]));
            return;
        }
        if(settingsDefinitions$SuperResolutionStatus0.value() <= HyperanalyticTipUIDelegate.eYm.length - 1 && (this.eYv == null || !this.eYv.isShowing())) {
            int v = HyperanalyticTipUIDelegate.eYm[settingsDefinitions$SuperResolutionStatus0.value()];
            this.eYv = new Builder(this.bcV()).gj(v).gA(0x7F1100E4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.HyperanalyticTipUIDelegate.L7bYgV0hwIi3q33EuoDxHNKthho.INSTANCE).ae(true).QY();  // string:app_confirm "OK"
            if(!this.eYv.isShowing()) {
                this.eYv.show();
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraHyperanalyticTipControlEvent events$CameraHyperanalyticTipControlEvent0) {
    }

    private void asD() {
    }

    private Activity bcV() {
    }

    public void bcW() {
    }

    private static void bq(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            ToastBox.iT(0x7F111055);  // string:hyperanalytic_shooting_tip "High-Res Grid shooting in progress. Avoid operating 
                                      // remote controller"
            PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.HYPERANALYTIC_OPERATION_REMIND);
        }
    }

    private void hD(boolean z) {
    }

    private void hE(boolean z) {
    }

    private void init() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.eim = new Builder(this.bcV()).gj(0x7F111041).gs(0x7F11104B).gA(0x7F111042).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.HyperanalyticTipUIDelegate.2PsSA8EazD9J4vR_wGj3SWHB1ug.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HyperanalyticTipUIDelegate.TeCDajYPdauOozRKmJtlXJAjd88(this)).ae(true).QY();  // string:hyperanalytic_ask_to_exit "High-Res Grid shooting in progress. Stop shooting?"
        this.eYw = new Builder(this.bcV()).fY(0x7F111056).Wwwwwwwwwwwww(0x7F0D0165, false).gs(0x7F111059).gA(0x7F111058).ad(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HyperanalyticTipUIDelegate.0cfwVSLlBJnbkgTaSwUN71bz0N8(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.HyperanalyticTipUIDelegate.P734HfGtmZwTmvWM4Vs5kL2R-J0.INSTANCE).QY();  // string:hyperanalytic_stop "High-Res Grid shooting stopped"
        if(this.eYy != null && !this.eYy.isUnsubscribed()) {
            this.eYy.unsubscribe();
        }
        Scheduler scheduler0 = AndroidSchedulers.mainThread();
        -..Lambda.HyperanalyticTipUIDelegate.GPdunY1AOfkHyBHleQznvCfqIkY -$$Lambda$HyperanalyticTipUIDelegate$GPdunY1AOfkHyBHleQznvCfqIkY0 = new -..Lambda.HyperanalyticTipUIDelegate.GPdunY1AOfkHyBHleQznvCfqIkY(this);
        this.eYy = UXSDKEventBus.getInstance().register(CameraHyperanalyticTipControlEvent.class).observeOn(scheduler0).subscribe(-$$Lambda$HyperanalyticTipUIDelegate$GPdunY1AOfkHyBHleQznvCfqIkY0);
    }

    public static void lambda$0cfwVSLlBJnbkgTaSwUN71bz0N8(HyperanalyticTipUIDelegate hyperanalyticTipUIDelegate0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$2PsSA8EazD9J4vR_wGj3SWHB1ug(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$GPdunY1AOfkHyBHleQznvCfqIkY(HyperanalyticTipUIDelegate hyperanalyticTipUIDelegate0, CameraHyperanalyticTipControlEvent events$CameraHyperanalyticTipControlEvent0) {
    }

    public static void lambda$L7bYgV0hwIi3q33EuoDxHNKthho(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$P734HfGtmZwTmvWM4Vs5kL2R-J0(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$TeCDajYPdauOozRKmJtlXJAjd88(HyperanalyticTipUIDelegate hyperanalyticTipUIDelegate0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        hyperanalyticTipUIDelegate0.Illllllllllllllllll(materialDialog0, dialogAction0);
    }

    public static void lambda$VPXiR9POh8L85X0foGb6DSuRKKU(Boolean boolean0) {
    }

    public static void lambda$iYs0fslz-iVmNT4xM1M-ObB4oAo(HyperanalyticTipUIDelegate hyperanalyticTipUIDelegate0, Album album0) {
        hyperanalyticTipUIDelegate0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(album0);
    }

    public void onDestroy() {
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

