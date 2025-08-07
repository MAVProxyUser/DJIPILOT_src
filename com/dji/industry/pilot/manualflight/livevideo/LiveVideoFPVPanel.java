package com.dji.industry.pilot.manualflight.livevideo;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel;
import com.dji.industry.pilot.flightbase.livevideo.VideoProxyView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGuideDialog;
import com.dji.industry.pilot.tracking.TrackingObjectARView;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.midware.util.MultiRcUtils.MultiRcEnableListener;
import dji.midware.util.MultiRcUtils;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class LiveVideoFPVPanel extends BaseLiveVideoPanel implements KeyView, MultiRcEnableListener {
    public interface CanShowMultiRcGuideListener {
        boolean canShowMultiRcGuide();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ControlFlightState extends Enum {
        public static final enum ControlFlightState eZQ;
        public static final enum ControlFlightState eZR;
        public static final enum ControlFlightState eZS;
        public static final enum ControlFlightState eZT;
        public static final enum ControlFlightState eZU;
        private static final ControlFlightState[] eZV;

        static {
        }

        private ControlFlightState(String s, int v) {
        }

        public static ControlFlightState valueOf(String s) {
        }

        public static ControlFlightState[] values() {
        }
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    protected ViewState dDf;
    private boolean dnk;
    private boolean dnm;
    private boolean dnn;
    protected KeyPresenter drg;
    private DJIKey dsT;
    private DJIKey dsx;
    private boolean eRz;
    private int eZB;
    private int eZC;
    private ControlFlightState eZD;
    private ControlFlightState eZE;
    private DJIKey eZF;
    private DJIKey eZG;
    private DJIKey eZH;
    private List eZI;
    private MultiRcGuideDialog eZJ;
    private MultiRcGuideDialog eZK;
    private CanShowMultiRcGuideListener eZL;
    private ViewTreeObserver.OnGlobalLayoutListener eZM;
    ImageView mControlFlightIV;
    private boolean mIsConnected;
    RelativeLayout mLivevideoPanelLayout;
    NavigationLEDButton mNavigationLEDButton;
    TrackingObjectARView mTrackingObjectARView;

    static {
    }

    public LiveVideoFPVPanel(Context context0) {
    }

    public LiveVideoFPVPanel(Context context0, AttributeSet attributeSet0) {
    }

    public LiveVideoFPVPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public boolean Gz() {
    }

    private static void Uuuuuuuuuu(Throwable throwable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            DJILog.saveLog(("middlelayer: setLiveVideoStream: videoStream is not null, mLockKey to false , MultiRcAuthority.getInstance()=" + MultiRcAuthority.getInstance().toString()), "MultiRcLog");
            MultiRcManager.getInstance().agt();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoFPVPanel liveVideoFPVPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoFPVPanel liveVideoFPVPanel0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoFPVPanel liveVideoFPVPanel0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    static VideoProxyView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoFPVPanel liveVideoFPVPanel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s, Level diagnostics$Level0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    private static void Xxxxxxx(Boolean boolean0) throws Exception {
    }

    private boolean aX(View view0) {
        if(this.eZD == ControlFlightState.eZR) {
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZF, new Object[]{Boolean.valueOf(true)}).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false)).subscribe(-..Lambda.LiveVideoFPVPanel.jVDm272fraWZR1MbZZse22rMM5o.INSTANCE));
            return true;
        }
        return false;
    }

    private void aY(View view0) {
    }

    public boolean aqh() {
    }

    public boolean aqi() {
    }

    protected void asD() {
    }

    private void beH() {
        MultiRcUtils.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void beI() {
    }

    public void beJ() {
        this.eRz = false;
    }

    private void beK() {
        int v = 8;
        if(!MultiRcUtils.getInstance().dJl()) {
            this.qO(8);
            return;
        }
        if(this.dDf == ViewState.Maximal && !this.eRz) {
            if(!this.beL() || !this.dnk) {
                v = 0;
            }
            this.qO(v);
            return;
        }
        this.qO(8);
    }

    private boolean beL() {
    }

    private void beM() {
    }

    private void beN() {
    }

    private void beO() {
    }

    private void beP() {
    }

    private void beQ() {
    }

    private void beR() {
    }

    private void beS() {
    }

    private void beT() {
    }

    private void beU() {
    }

    private void beV() {
    }

    public void beW() {
    }

    private void beX() {
    }

    private void beY() {
    }

    private static void bs(Boolean boolean0) throws Exception {
    }

    private ObservableSource bt(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void dw(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public int getLayout() {
    }

    public void hR(boolean z) {
        if(!this.avT()) {
            this.eRz = false;
            return;
        }
        this.eRz = z;
        this.beK();
    }

    @Override  // dji.midware.util.MultiRcUtils$MultiRcEnableListener
    public void hS(boolean z) {
    }

    private void initialize() {
        this.asD();
    }

    public static void lambda$7yVLz47DQ0pNW_aqri1L6WUTIhQ(Boolean boolean0) {
    }

    public static void lambda$ANty0gr5wgvSobg6RppbFDOjvKM(Throwable throwable0) {
    }

    public static ObservableSource lambda$DXULKoelSvh1-1UciaVlcx9tJS4(LiveVideoFPVPanel liveVideoFPVPanel0, Boolean boolean0) {
    }

    public static void lambda$Fo7mGkwfe-wbrR9rfVvbiONoKJ8(Boolean boolean0) {
    }

    public static void lambda$VMVGEHKJGzsSwkNHa19D-JS9BvQ(LiveVideoFPVPanel liveVideoFPVPanel0, View view0) {
    }

    public static void lambda$jVDm272fraWZR1MbZZse22rMM5o(Boolean boolean0) {
        LiveVideoFPVPanel.Xxxxxxx(boolean0);
    }

    public static void lambda$shR2IC-Bd-CIwQkJIA72z2YIiqg(LiveVideoFPVPanel liveVideoFPVPanel0) {
    }

    public static boolean lambda$w6tceMdpHyxPMHqcGF_pjUF5rv8(LiveVideoFPVPanel liveVideoFPVPanel0, View view0) {
    }

    public void mo(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel
    public void onVideoSizeChanged(int v, int v1, int v2, int v3) {
    }

    private void qO(int v) {
    }

    public void setCanShowMultiRcGuideListener(CanShowMultiRcGuideListener liveVideoFPVPanel$CanShowMultiRcGuideListener0) {
    }

    public void setControlFlight(boolean z) {
    }

    public void setLockControlFlight(boolean z) {
    }

    public void setProhibitControlFlight(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.1 implements ViewTreeObserver.OnGlobalLayoutListener {
        RectF eZN;
        final LiveVideoFPVPanel eZO;

        com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.1(LiveVideoFPVPanel liveVideoFPVPanel0) {
        }

        @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.eZN.set(((float)LiveVideoFPVPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZO).getLeft()), ((float)LiveVideoFPVPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZO).getTop()), ((float)LiveVideoFPVPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZO).getRight()), ((float)LiveVideoFPVPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eZO).getBottom()));
            if(this.eZO.dDf == ViewState.Maximal) {
                this.eZO.mTrackingObjectARView.Wwwwwwwwwwwwwwwwwwwww(this.eZN);
            }
        }
    }


    class com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2 {
        static final int[] eZP;

        static {
            com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2.eZP = new int[ControlFlightState.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2.eZP[ControlFlightState.eZQ.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2.eZP[ControlFlightState.eZR.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2.eZP[ControlFlightState.eZS.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2.eZP[ControlFlightState.eZU.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.LiveVideoFPVPanel.2.eZP[ControlFlightState.eZT.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

