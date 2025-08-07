package com.dji.industry.pilot.manualflight.livevideo.widgets.focal;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.DJIRulerView.OnRulerChangeListener;
import com.dji.industry.pilot.view.DJIRulerView.OnRulerScrollListener;
import com.dji.industry.pilot.view.DJIRulerView;
import com.hwangjr.rxbus.RxBus;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.product.Model;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.keysdk.DJIKey;
import dji.publics.DJIUI.DJITextView;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Locale;

public class DefaultFocalZoomWidget extends ConstraintLayout implements KeyView, IFocalZoomWidget {
    static class CameraSizeInterpolator implements TimeInterpolator {
        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
        }
    }

    static final class ViewHandler extends Handler {
        private final WeakReference mOutCls;

        private ViewHandler(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
            super(Looper.getMainLooper());
            this.mOutCls = new WeakReference(defaultFocalZoomWidget0);
        }

        ViewHandler(DefaultFocalZoomWidget defaultFocalZoomWidget0, com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.1 defaultFocalZoomWidget$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    static class WheelSizeInterpolator implements TimeInterpolator {
        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
        }
    }

    private static final String TAG;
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
    private DJIKey faS;
    private DJIKey faT;
    private DJIKey faU;
    private ShootPhotoMode fba;
    private RightDial fbc;
    private boolean fbg;
    private DJIKey fdF;
    private DJIKey fdG;
    private int fdI;
    private int fdJ;
    private DJIKey ffQ;
    private int fiA;
    private boolean fiB;
    private ResolutionAndFrameRate fiC;
    private ResolutionAndFrameRate fiD;
    private CameraMode fiE;
    private CameraMode fiF;
    private boolean fiG;
    private TimeInterpolator fiH;
    private TimeInterpolator fiI;
    private boolean fiJ;
    private Disposable fiK;
    protected static final int fia;
    protected static final int fib;
    protected static final int fic;
    protected static final int fie;
    protected static final int fif;
    protected static final long fig;
    protected static final long fih;
    protected static final long fii;
    protected static final long fij;
    protected static final float fik;
    protected static final float fil;
    private static final long fim;
    private static final int fio;
    DJITextView fip;
    ImageView fiq;
    ImageView fir;
    DJIRulerView fit;
    TextView fiu;
    private OnRulerChangeListener fiv;
    private OnRulerScrollListener fiw;
    private boolean fix;
    private ViewHandler fiy;
    private boolean fiz;
    private CompositeDisposable mCompositeDisposable;
    private final DecimalFormat mDecimalFormat;
    private int mMaxSize;
    private View.OnClickListener mWidgetClickListener;

    public DefaultFocalZoomWidget(Context context0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.1 implements View.OnClickListener {
            final DefaultFocalZoomWidget fiL;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.1(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private int A(int v, int v1) {
    }

    private void B(int v, int v1) {
    }

    private void Illllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
        defaultFocalZoomWidget0.bdk();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
        return defaultFocalZoomWidget0.fdI;
    }

    static ViewHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
        if(events$CameraSettingAdvancedPanelControlEvent0.getIndex() == this.dwT) {
            this.eBR = events$CameraSettingAdvancedPanelControlEvent0.dYu();
            this.bdk();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, int v, int v1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, int v) {
        return defaultFocalZoomWidget0.qV(v);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, int v, int v1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, int v, int v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, Boolean boolean0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultFocalZoomWidget defaultFocalZoomWidget0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
        return settingsDefinitions$FlatCameraMode0 != FlatCameraMode.PHOTO_SUPER_RESOLUTION;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z, int v3) {
    }

    private void asD() {
    }

    private void bR(Boolean boolean0) throws Exception {
    }

    private ObservableSource bS(Boolean boolean0) throws Exception {
    }

    private void bT(Boolean boolean0) throws Exception {
    }

    private ObservableSource bU(Boolean boolean0) throws Exception {
    }

    public void bd(View view0) {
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

    private void bhT() {
    }

    private boolean bhU() {
    }

    private void bhV() {
        if(this.bhZ()) {
            this.fiu.setTextColor(AndUtil.jb(0x7F060121));  // color:focus_distance_pressed_color
        }
        else {
            this.fiu.setTextColor(AndUtil.jb(0x7F060389));  // color:white
        }
        this.fiu.setEnabled(true);
    }

    private boolean bhW() {
        return this.dwG != CameraType.DJICameraTypeGD610DualLight && this.dwG != CameraType.DJICameraTypeGD610TripleLight;
    }

    private void bhX() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.2 implements View.OnClickListener {
            final DefaultFocalZoomWidget fiL;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.2(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.3 implements OnRulerChangeListener {
            final DefaultFocalZoomWidget fiL;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.3(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.DJIRulerView$OnRulerChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView dJIRulerView0, int v, int v1, boolean z) {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.4 implements OnRulerScrollListener {
            final DefaultFocalZoomWidget fiL;

            com.dji.industry.pilot.manualflight.livevideo.widgets.focal.DefaultFocalZoomWidget.4(DefaultFocalZoomWidget defaultFocalZoomWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.DJIRulerView$OnRulerScrollListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView dJIRulerView0) {
            }

            @Override  // com.dji.industry.pilot.view.DJIRulerView$OnRulerScrollListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRulerView dJIRulerView0) {
            }
        }

    }

    private void bhY() {
    }

    private boolean bhZ() {
    }

    private boolean bia() {
    }

    private void bib() {
    }

    private void bic() {
    }

    private void bid() {
    }

    private boolean bie() {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void dispose() {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    private int getMaxWheelValue() {
    }

    private int getStep() {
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

    public static void lambda$5w8ZwcwtpqXmfYis9KiILDa83JY(DefaultFocalZoomWidget defaultFocalZoomWidget0, boolean z, int v, Boolean boolean0) {
    }

    public static void lambda$7QsJMxCK4hAEj2p75L0uTlxC85I(View view0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$AqL_naxKzzS9aXEF-29Zlw-xBv8(DefaultFocalZoomWidget defaultFocalZoomWidget0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    public static void lambda$N0aYkSFgGdYypM2_YbJvVk2gfrs(DefaultFocalZoomWidget defaultFocalZoomWidget0, Boolean boolean0) {
    }

    public static void lambda$ZN5EcRwGhPM1y2YE-Gd0qqHNVpk(DefaultFocalZoomWidget defaultFocalZoomWidget0, Boolean boolean0) {
        defaultFocalZoomWidget0.bT(boolean0);
    }

    public static ObservableSource lambda$ftfV-Rhxkad0tKA60DrZKXP0sMA(DefaultFocalZoomWidget defaultFocalZoomWidget0, Boolean boolean0) {
    }

    public static ObservableSource lambda$qi_h3Ns3Zn6ampggp_qQkft7KhI(DefaultFocalZoomWidget defaultFocalZoomWidget0, Boolean boolean0) {
        return defaultFocalZoomWidget0.bS(boolean0);
    }

    public static void lambda$qnGFpxW3BnRlrivBwu-msXJWqZQ(DefaultFocalZoomWidget defaultFocalZoomWidget0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
        defaultFocalZoomWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$CameraSettingAdvancedPanelControlEvent0);
    }

    public static void lambda$yHezUcJKaYvtcbgQdZmkO7tVTpA(DefaultFocalZoomWidget defaultFocalZoomWidget0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        defaultFocalZoomWidget0.Illllllllll(materialDialog0, dialogAction0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        Scheduler scheduler0 = AndroidSchedulers.mainThread();
        -..Lambda.DefaultFocalZoomWidget.qnGFpxW3BnRlrivBwu-msXJWqZQ -$$Lambda$DefaultFocalZoomWidget$qnGFpxW3BnRlrivBwu-msXJWqZQ0 = new -..Lambda.DefaultFocalZoomWidget.qnGFpxW3BnRlrivBwu-msXJWqZQ(this);
        this.eBP = UXSDKEventBus.getInstance().register(CameraSettingAdvancedPanelControlEvent.class).observeOn(scheduler0).subscribe(-$$Lambda$DefaultFocalZoomWidget$qnGFpxW3BnRlrivBwu-msXJWqZQ0);
        Scheduler scheduler1 = AndroidSchedulers.mainThread();
        -..Lambda.DefaultFocalZoomWidget.AqL_naxKzzS9aXEF-29Zlw-xBv8 -$$Lambda$DefaultFocalZoomWidget$AqL_naxKzzS9aXEF-29Zlw-xBv80 = new -..Lambda.DefaultFocalZoomWidget.AqL_naxKzzS9aXEF-29Zlw-xBv8(this);
        this.eBQ = UXSDKEventBus.getInstance().register(CameraSettingExposurePanelControlEvent.class).observeOn(scheduler1).subscribe(-$$Lambda$DefaultFocalZoomWidget$AqL_naxKzzS9aXEF-29Zlw-xBv80);
        RxBus.aWN().register(this);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventSetVisible(SimpleEvent simpleEvent0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return true;
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void qT(int v) {
    }

    private int qU(int v) {
    }

    private int qV(int v) {
    }

    private void qW(int v) {
        if(this.fdJ == 0) {
            this.fdJ = 1;
        }
        Locale locale0 = Locale.getDefault();
        this.fip.setText(String.format(locale0, "%.1fx", ((float)(((float)v) * 1.0f / ((float)this.fdJ)))));
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraMode(CameraMode settingsDefinitions$CameraMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.focal.IFocalZoomWidget
    public void setCameraType(CameraType settingsDefinitions$CameraType0) {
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
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

