package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.PopupImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Pair;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.flightassistant.SmartTrackInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SpotlightGimbalModeButton extends PopupImageButton implements KeyView {
    private static final String TAG;
    private CompositeDisposable cCd;
    private Model dFC;
    private final DJIKey dTY;
    private final String[] dWA;
    private final KeyPresenter drg;
    private Presenter eWD;
    private DJIKey eXU;
    private boolean faA;
    private boolean fcP;
    private boolean fep;
    private boolean feq;
    private boolean fer;
    private boolean fes;
    private final DJIKey fet;
    private static final int[] fgc;
    private SmartTrackSubMode fgd;

    static {
    }

    public SpotlightGimbalModeButton(Context context0) {
    }

    public SpotlightGimbalModeButton(Context context0, AttributeSet attributeSet0) {
    }

    public SpotlightGimbalModeButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.PopupImageButton
    public void SP() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.PopupImageButton
    public void SQ() {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackState smartTrackState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
        RxBus.aWN().post(new Builder(diagnostics$DiagnosticsType0).gv(s).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).apo());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackSubMode smartTrackSubMode0) throws Exception {
        LogUtil.saveLog("SpotlightGimbalModeButton", "setSpotlightTrackingMode success " + smartTrackSubMode0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackSubMode smartTrackSubMode0, Throwable throwable0) throws Exception {
    }

    private void bgB() {
    }

    private boolean bgV() {
        return this.eWD != null && (this.eWD.bdE()) && (this.fes);
    }

    private void bgW() {
    }

    public void bhn() {
    }

    private void bho() {
    }

    private void ii(boolean z) {
    }

    public static void lambda$5HUWTzrVvpQLesncMdbgKokH01Y(SpotlightGimbalModeButton spotlightGimbalModeButton0, SmartTrackState smartTrackState0) {
    }

    public static void lambda$KodJ9vNaEMN1HTdtZu5SBAFpjOY(SpotlightGimbalModeButton spotlightGimbalModeButton0, SmartTrackSubMode smartTrackSubMode0, Throwable throwable0) {
    }

    public static void lambda$TH0CE_XNbqwCoeh0peDldAQzQqQ(SpotlightGimbalModeButton spotlightGimbalModeButton0, SmartTrackInfo smartTrackInfo0) {
    }

    public static void lambda$iJlt2SQiILZ0ABmMXtW72U5G8Kk(SmartTrackSubMode smartTrackSubMode0) {
        SpotlightGimbalModeButton.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackSubMode0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bgB();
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

    public void onEventDualGimbalSync(Boolean boolean0) {
    }

    public void onSpotlightChanged(Pair pair0) {
    }

    public void onVisionStabilizationChanged(Pair pair0) {
    }

    private void qR(int v) {
    }

    public void setForceInvisible(boolean z) {
        this.fcP = (int)z;
        this.Wwwwwwwwwwwwwwwwwwwww(((boolean)(((int)z) ^ 1)));
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    private void setSpotlightTrackingMode(SmartTrackSubMode smartTrackSubMode0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

