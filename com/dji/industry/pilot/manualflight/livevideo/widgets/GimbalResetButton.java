package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import com.dji.industry.pandora.uikit.widget.PopupImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Pair;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.utils.RxBusUtil;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.gimbal.Axis;
import dji.common.gimbal.ResetDirection;
import dji.common.product.Model;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.keysdk.RemoteControllerKey;
import io.reactivex.disposables.CompositeDisposable;

public class GimbalResetButton extends PopupImageButton implements KeyView {
    private static final String TAG;
    private CompositeDisposable cCd;
    private Model dFC;
    private final DJIKey dTY;
    protected KeyPresenter drg;
    private boolean eEB;
    private Presenter eWD;
    private DJIKey eXU;
    private boolean faA;
    private boolean fcP;
    private boolean fep;
    private boolean feq;
    private boolean fer;
    private boolean fes;
    private final DJIKey fet;
    private ImageButton feu;
    private ImageButton fev;

    public GimbalResetButton(Context context0) {
    }

    public GimbalResetButton(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalResetButton(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dFC = Model.UNKNOWN_AIRCRAFT;
        this.fep = true;
        this.fcP = true;
        this.feq = false;
        this.fer = false;
        this.dTY = ProductKey.create("ModelName");
        this.fet = RemoteControllerKey.create("RcHasGimbalControl");
        this.eEB = false;
        this.cCd = new CompositeDisposable();
    }

    @Override  // com.dji.industry.pandora.uikit.widget.PopupImageButton
    public void SP() {
    }

    private void Wwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackState smartTrackState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, ResetDirection resetDirection0, int v) {
    }

    private void bgB() {
    }

    private boolean bgV() {
    }

    private void bgW() {
    }

    private void bgX() throws Exception {
    }

    private void bgY() {
    }

    private void ib(boolean z) {
    }

    private boolean isSupport() {
    }

    private void js(String s) {
    }

    public static void lambda$2hg-UgIqIE95fF6DjRa4F0qQ6mI(GimbalResetButton gimbalResetButton0) {
        gimbalResetButton0.bgX();
    }

    public static void lambda$6lCyVAjzaldl4JFX2OF-uu6kwww(GimbalResetButton gimbalResetButton0, int v, Boolean boolean0) {
    }

    public static void lambda$Fmz4goltsHuUIzwuW-VzARjEXCs(GimbalResetButton gimbalResetButton0, SmartTrackState smartTrackState0) {
        gimbalResetButton0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackState0);
    }

    public static void lambda$Pw1sGvZh3i0kd_tEpohjvSAm1EI(GimbalResetButton gimbalResetButton0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.cCd = new CompositeDisposable();
        this.bgW();
        RxBusUtil.register(this);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.PopupImageButton
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventGimbalResetEvent(Event professionalRC$Event0) {
    }

    public void onSpotlightChanged(Pair pair0) {
    }

    public void setForceInvisible(boolean z) {
        this.fcP = (int)z;
        this.Wwwwwwwwwwwwwwwwwwwww(((boolean)(((int)z) ^ 1)));
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

