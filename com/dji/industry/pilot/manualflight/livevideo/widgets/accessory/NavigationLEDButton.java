package com.dji.industry.pilot.manualflight.livevideo.widgets.accessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pandora.uikit.dialog.BubbleDialog;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.utils.RxBusUtil;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class NavigationLEDButton extends AccessoryButton implements View.OnClickListener, KeyView {
    private Disposable csu;
    private DJIKey dRA;
    private DJIKey dRy;
    private DJIKey dUO;
    private boolean duD;
    private DJIKey duy;
    private boolean dvC;
    FlightControllerRepository dvE;
    private boolean fbH;
    private boolean fhA;
    private LEDsSettings fhB;
    private Disposable fhC;
    private boolean fhD;
    private boolean fhE;
    private BubbleDialog fhF;
    private DJIKey fhy;
    private DJIKey fhz;
    private CompositeDisposable mCompositeDisposable;
    private int mTag;

    public NavigationLEDButton(Context context0) {
    }

    public NavigationLEDButton(Context context0, AttributeSet attributeSet0) {
    }

    public NavigationLEDButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Oooooooooo(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void ajs() {
    }

    private void bP(Boolean boolean0) throws Exception {
    }

    private void bQ(Boolean boolean0) throws Exception {
    }

    private void bhG() {
        if(this.fhC != null && !this.fhC.isDisposed()) {
            this.fhC.dispose();
        }
        this.fhC = this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fhz, FillLightMode.class).onErrorReturnItem(FillLightMode.UNKNOWN).subscribe(new -..Lambda.NavigationLEDButton.5aD1wxNM5i2Eb6TRH3UbGuOR8Tc(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.fhC);
    }

    private boolean bhH() {
    }

    private void bhI() {
        if(this.fhF != null && (this.fhF.isShowing())) {
            this.fhF.dismiss();
            this.fhF = null;
        }
        this.fhF = new BubbleDialog(new Builder(Navigator.getCurrentActivity()).fY(0x7F11118A).gj(0x7F111189).gA(0x7F1100E0).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.NavigationLEDButton.lO3lzVtro59XnhQjHP1iueLBBeo(this)).fZ(0x7F07038D).ga(0x7F070391));  // string:manual_leds_hide_mode_dlg_title "Disable Discreet Mode"
        this.fhF.fR(1);
        this.fhF.w(this);
    }

    private void bhJ() {
        this.setSelected(((boolean)(this.fhA ^ 1)));
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        if(this.dUO != null) {
            this.csu = this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUO, Boolean.valueOf(((boolean)(this.fhA ^ 1)))).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.NavigationLEDButton.yeQfEWW2djE4cWpEJO11NyKB-KE(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.csu);
            return;
        }
        LEDsSettings lEDsSettings0 = this.ef(((boolean)(this.fhA ^ 1))).build();
        this.csu = this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRA, lEDsSettings0).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.NavigationLEDButton.rFJpGHZyZ1l8gzdQL3cqixOQ1oc(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.csu);
    }

    private dji.common.flightcontroller.LEDsSettings.Builder ef(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void initView() {
    }

    public static void lambda$5aD1wxNM5i2Eb6TRH3UbGuOR8Tc(NavigationLEDButton navigationLEDButton0, FillLightMode fillLightMode0) {
    }

    public static void lambda$YiKwjFm3UValCMsMH9XLDcSyWeU(NavigationLEDButton navigationLEDButton0, Boolean boolean0) {
    }

    public static void lambda$lO3lzVtro59XnhQjHP1iueLBBeo(NavigationLEDButton navigationLEDButton0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$rFJpGHZyZ1l8gzdQL3cqixOQ1oc(NavigationLEDButton navigationLEDButton0, Boolean boolean0) {
        navigationLEDButton0.bP(boolean0);
    }

    public static void lambda$yeQfEWW2djE4cWpEJO11NyKB-KE(NavigationLEDButton navigationLEDButton0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void onDetachedFromWindow() {
        RxBusUtil.unregister(this);
        DJILog.e("NavigationLEDButton", " onDetachedFromWindow", new Object[0]);
        CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
        if(compositeDisposable0 != null) {
            compositeDisposable0.dispose();
            this.mCompositeDisposable = null;
        }
        if(this.fhF != null && (this.fhF.isShowing())) {
            this.fhF.dismiss();
            this.fhF = null;
        }
        super.onDetachedFromWindow();
    }

    public void onEventNavigationLedRCButton(RCButtonEvent rCButtonEvent0) {
    }

    public void onEventNavigationLedRCButton(Event professionalRC$Event0) {
    }

    public void setTag(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton, com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton, com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton.1 {
        static final int[] ctD;

        static {
            com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton.1.ctD = new int[ButtonAction.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton.1.ctD[ButtonAction.BeaconOn.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

