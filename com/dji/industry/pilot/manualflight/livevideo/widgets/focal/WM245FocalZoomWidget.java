package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.product.Model;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.keysdk.RemoteControllerKey;
import dji.log.DJILog;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import org.greenrobot.eventbus.EventBus;

public class WM245FocalZoomWidget extends ConstraintLayout implements KeyView, IFocalZoomWidget {
    static final class ViewHandler extends Handler {
        private final WeakReference mOutCls;

        private ViewHandler(WM245FocalZoomWidget wM245FocalZoomWidget0) {
        }

        ViewHandler(WM245FocalZoomWidget wM245FocalZoomWidget0, com.dji.industry.pilot.manualflight.livevideo.widgets.focal.WM245FocalZoomWidget.1 wM245FocalZoomWidget$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private DisplayMode cKM;
    private boolean dHQ;
    private DJIKey dSx;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey dtR;
    private DJIKey dvq;
    private CameraType dwG;
    private boolean dwK;
    private int dwT;
    private DJIKey dwy;
    private ResolutionAndFrameRate dyK;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;
    private int euL;
    private DJIKey faQ;
    private DJIKey faR;
    private DJIKey faS;
    private DJIKey faT;
    private DJIKey faU;
    private ShootPhotoMode fba;
    private RightDial fbc;
    private boolean fbg;
    private boolean fbh;
    private DJIKey fcz;
    private DJIKey fdF;
    private DJIKey fdG;
    private int fdI;
    private int fdJ;
    private DJIKey ffQ;
    private boolean fiB;
    private CameraMode fiE;
    private boolean fiG;
    private static final int fiM;
    private long fiQ;
    private Emitter fiS;
    protected static final int fib;
    protected static final int fie;
    protected static final int fif;
    protected static final long fih;
    protected static final long fij;
    private static final long fim;
    private boolean fix;
    FocalZoomSliderView fkx;
    private ViewHandler fky;
    private CompositeDisposable mCompositeDisposable;
    private int mMaxSize;

    static {
        WM245FocalZoomWidget.TAG = WM245FocalZoomWidget.class.getSimpleName();
    }

    public WM245FocalZoomWidget(Context context0) {
    }

    private void OO00000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private boolean QQOOOO(Integer integer0) throws Exception {
    }

    private void QQOOOOO(Integer integer0) throws Exception {
        DJILog.saveLog(("throttleLast:" + integer0), "focal");
        DJILog.d(WM245FocalZoomWidget.TAG, "throttleLast:" + integer0, new Object[]{"focal"});
        this.qX(integer0.intValue());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM245FocalZoomWidget wM245FocalZoomWidget0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM245FocalZoomWidget wM245FocalZoomWidget0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z, int v3) {
    }

    private void asD() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.fdF = CameraKey.createLensKey("HybridZoomSpec", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.faS = CameraKey.create("ShootPhotoMode", this.dwT);
        this.faQ = CameraKey.createLensKey("IsHybridZoomSupported", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.faR = CameraKey.createLensKey("IsContinuousDigitalZoom", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.dvq = CameraKey.create("CameraType", this.dwT);
        this.fdG = CameraKey.createLensKey("HybridZoomFocalLength", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.dSx = CameraKey.create("Connection", this.dwT);
        this.dwy = CameraKey.create("Mode", this.dwT);
        this.faT = CameraKey.createLensKey("ResolutionFrameRate", this.dwT, CommonUtil.getCurrentLensIndex(this.dwT));
        this.faU = RemoteControllerKey.create("RightDial");
        this.dtR = ProductKey.create("ModelName");
        this.ffQ = CameraKey.create("FlatCameraMode", this.dwT);
        this.fcz = CameraKey.createLensKey("DisplayModeForXT2", this.dwT, CommonUtil.getIrLensIndex(this.dwT));
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fdF);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faS);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faQ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faR);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dvq);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fdG);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dSx);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwy);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faT);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faU);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtR);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ffQ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz);
        this.drg.onStart();
    }

    private static void bV(Boolean boolean0) throws Exception {
    }

    private void bdk() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bgU() {
    }

    public void bhN() {
    }

    public void bhO() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhQ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhR() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void bhS() {
    }

    private boolean bhZ() {
    }

    private boolean bia() {
    }

    private void bid() {
        this.fky.removeMessages(0x1002);
        this.fky.sendEmptyMessageDelayed(0x1002, 1000L);
    }

    private boolean bie() {
    }

    private void big() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void dispose() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public View getView() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void hide() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void io(boolean z) {
    }

    private void ir(boolean z) {
    }

    public static void lambda$APBjl5EtriZBA8-nqJjw2Ry9_Gg(Boolean boolean0) {
    }

    public static void lambda$By7Myn5GnhdBD-CbSjmTllUoIGo(WM245FocalZoomWidget wM245FocalZoomWidget0, Integer integer0) {
    }

    public static boolean lambda$KBHGRuYe621YZjojhSuBW-Nz9dk(WM245FocalZoomWidget wM245FocalZoomWidget0, Integer integer0) {
    }

    public static void lambda$XnQOXMmxVwKKqL7NM_HM6JhpGJg(WM245FocalZoomWidget wM245FocalZoomWidget0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
        wM245FocalZoomWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$CameraSettingAdvancedPanelControlEvent0);
    }

    public static void lambda$jvtJuBBvQG-drEXVykwYGSwH0ho(WM245FocalZoomWidget wM245FocalZoomWidget0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$xewGZNQGR8AWhvs8LJvit98kYgs(WM245FocalZoomWidget wM245FocalZoomWidget0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        if(EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
        if(compositeDisposable0 != null) {
            compositeDisposable0.dispose();
        }
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        Subscription subscription0 = this.eBP;
        if(subscription0 != null) {
            subscription0.unsubscribe();
        }
        Subscription subscription1 = this.eBQ;
        if(subscription1 != null) {
            subscription1.unsubscribe();
        }
        this.fky.removeCallbacksAndMessages(null);
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(tags = {@Tag("tag_camera_zoom_manual")}, thread = EventThread.MAIN_THREAD)
    public void onEventCameraZoomManual(SimpleEvent simpleEvent0) {
        if(simpleEvent0.getCameraIndex() != this.dwT) {
            return;
        }
        if(!((Boolean)simpleEvent0.getValue()).booleanValue()) {
            return;
        }
        if((CommonUtil.is245ZoomCamera(this.dwT)) || ((CommonUtil.isDualLight245Camera(this.dwT)) || (CommonUtil.isWM247Camera(this.dwT))) && (this.cKM == DisplayMode.VISUAL_ONLY || this.cKM == DisplayMode.PIP)) {
            int v = Math.round(this.fkx.getCurrentTimesValue() * ((float)this.fdJ));
            int v1 = this.euL;
            int v2 = v % v1;
            if(v2 != 0) {
                v = v2 * 10 >= v1 * 5 ? v + (v1 - v2) : v - v2;
            }
            this.setFocusDistanceKey(v);
        }
    }

    public void onEventSetVisible(SimpleEvent simpleEvent0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
        super.onVisibilityChanged(view0, v);
        if(view0 == this) {
            new SimpleEvent("tag_focus_distance_visible_changed", Boolean.valueOf(v == 0), this.dwT).send();
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void qT(int v) {
    }

    private void qX(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraMode(CameraMode settingsDefinitions$CameraMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraType(CameraType settingsDefinitions$CameraType0) {
    }

    private void setFocusDistanceKey(int v) {
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setRightWheel(RightDial hardwareState$RightDial0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setVideoSize(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    private void setZoomVisible(boolean z) {
        if(z) {
            this.setVisibility(0);
        }
        else {
            this.setVisibility(8);
        }
        new SimpleEvent("tag_focus_distance_visible_changed", Boolean.valueOf(z), this.dwT).send();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.WM245FocalZoomWidget.1 {
    }

}

