package com.dji.industry.pilot.common;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.dji.industry.pandora.uikit.BaseActivity;
import com.dji.industry.pandora.uikit.systemui.SystemUiHelper;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.logics.ProductSupportLogic.SupportEvent;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.common.remotecontroller.ProfessionalRC.Event;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public abstract class AppActivity extends BaseActivity implements OnBackPressedHandler {
    public final String TAG;
    protected boolean isRcConnected;
    AircraftInteractor mAircraftInteractor;
    private AppFragment mBackHandedFragment;
    private Object mBusListener;
    public CompositeDisposable mCompositeDisposable;
    private Disposable mDataLockerDisposable;
    DataLockerRepository mDataLockerRepository;
    protected boolean mHasFocus;
    public boolean mIsAircraftConnected;
    protected boolean mIsShowing;
    protected CommonLoadingDialog mLoadingDialog;
    protected ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    RemoteControllerInteractor mRcInteractor;
    protected View mRootLayout;
    protected SystemUiHelper mSystemUiHelper;
    private static AccessLockerState sDataProtectionState;

    static void access$000(AppActivity appActivity0, int v) {
    }

    static void access$100(AppActivity appActivity0) {
    }

    protected void addCompositeDisposable(Disposable disposable0) {
    }

    private void checkHasInit() {
    }

    private void finishFromPlayBack() {
    }

    public ActivityModule getActivityModule() {
    }

    public AppComponent getAppComponent() {
    }

    public CameraIndex getCurrentCameraIndex() {
        return CameraIndex.CAMERA_1;
    }

    private void handleRCButtonEvent(int v) {
    }

    private boolean hasInit() {
    }

    public void hideLoadingDialog() {
    }

    protected void initializeInjector() {
    }

    protected boolean isFullscreenTheme() {
    }

    public boolean isLogin() {
    }

    protected boolean isNeedCheckInit() {
    }

    protected boolean isNeedGlobalLayoutListener() {
        return false;
    }

    public boolean isShowLoadingDialog() {
        return this.mLoadingDialog != null && (this.mLoadingDialog.isShowing());
    }

    public void lambda$onCreate$0$AppActivity(int v) {
    }

    public void lambda$registerDataLockerListener$1$AppActivity(AccessLockerState accessLockerState0) throws Exception {
    }

    protected void onAircraftConnected() {
    }

    protected void onAircraftDisconnected() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.common.AppActivity.2 {
            final AppActivity ctC;

            com.dji.industry.pilot.common.AppActivity.2() {
                AppActivity.this = appActivity0;
                super();
            }

            @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
            public void onEventDeviceDisconnected(DroneEvent droneEvent0) {
                if(AppActivity.this.mIsAircraftConnected != AppActivity.this.mAircraftInteractor.acg()) {
                    AppActivity.this.mIsAircraftConnected = AppActivity.this.mAircraftInteractor.acg();
                    if(AppActivity.this.mIsAircraftConnected) {
                        AppActivity.this.onAircraftConnected();
                    }
                    else {
                        AppActivity.this.onAircraftDisconnected();
                    }
                }
                if(!AppActivity.this.isRcConnected && (AppActivity.this.mRcInteractor.isConnected())) {
                    AppActivity.this.isRcConnected = true;
                    return;
                }
                if((AppActivity.this.isRcConnected) && !AppActivity.this.mRcInteractor.isConnected()) {
                    AppActivity.this.isRcConnected = false;
                }
            }

            public void onEventProfessionalButton(Event professionalRC$Event0) {
            }

            @Subscribe(tags = {@Tag("RC_Button_Event")}, thread = EventThread.MAIN_THREAD)
            public void onEventRemoveAllPlayBackActivity(RCButtonEvent rCButtonEvent0) {
                if(rCButtonEvent0.aoe()) {
                    AppActivity.access$000(AppActivity.this, rCButtonEvent0.aod());
                }
            }

            public void onEventRestartFlight(Boolean boolean0) {
            }

            public void onSupportEvent(SupportEvent productSupportLogic$SupportEvent0) {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onPause() {
    }

    protected void onRcConnected() {
    }

    protected void onRcDisconnected() {
    }

    protected void onRestartFlight() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onStop() {
    }

    @Override  // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.app.Activity
    public void onWindowFocusChanged(boolean z) {
    }

    public void onWindowShownChanged(boolean z) {
        this.setWindowBackgroundAlpha((z ? 0.7f : 1.0f));
    }

    private void registerDataLockerListener() {
    }

    protected void removeCompositeDisposable(Disposable disposable0) {
        if(disposable0 != null) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    @Override  // com.dji.industry.pilot.common.OnBackPressedHandler
    public void setSelectedFragment(AppFragment appFragment0) {
    }

    public void setWindowBackgroundAlpha(float f) {
    }

    public void showLoadingDialog() {
    }

    class com.dji.industry.pilot.common.AppActivity.1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final AppActivity ctC;

        com.dji.industry.pilot.common.AppActivity.1(AppActivity appActivity0) {
        }

        @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.ctC.mSystemUiHelper.hide();
        }
    }


    class com.dji.industry.pilot.common.AppActivity.3 {
        static final int[] ctD;

        static {
        }
    }

}

