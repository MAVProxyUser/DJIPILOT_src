package com.dji.active.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.app.ActivityCompat;
import com.dji.active.ActivateWiFiManager;
import com.dji.active.DeviceCheckManager;
import com.dji.active.DeviceCheckStatus;
import com.dji.active.IActiveInject;
import com.dji.active.controller.DJIActiveLauncher;
import com.dji.active.controller.DJIActiveViewSelect;
import com.dji.active.controller.DJIIndustryCareManager;
import com.dji.realname.controller.DJIVerifyPhoneManager;
import dji.common.error.DJIError;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.util.DJIEventBusUtil;
import dji.publics.DJIObject.ActivateAction;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.listener.DJISetCallback;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIActiveActivity extends Activity {
    private DJIActiveViewSelect bOc;
    private ActivateDataManager bOd;
    IActiveInject inject;

    private void B(boolean z) {

        class com.dji.active.ui.DJIActiveActivity.1 implements DJISetCallback {
            final boolean bOe;
            final DJIActiveActivity bOf;

            com.dji.active.ui.DJIActiveActivity.1(DJIActiveActivity dJIActiveActivity0, boolean z) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {

                class com.dji.active.ui.DJIActiveActivity.1.1 implements Runnable {
                    final com.dji.active.ui.DJIActiveActivity.1 bOg;

                    com.dji.active.ui.DJIActiveActivity.1.1(com.dji.active.ui.DJIActiveActivity.1 dJIActiveActivity$10) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    private void C(boolean z) {
        DJISDKCache.getInstance().setValue(KeyHelper.getFlightControllerKey("MaxFlightRadius"), Integer.valueOf(480), new DJISetCallback(z) {
            final boolean bOe;
            final DJIActiveActivity bOf;

            {
                DJIActiveActivity.this = dJIActiveActivity0;
                this.bOe = z;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {

                class com.dji.active.ui.DJIActiveActivity.2.1 implements Runnable {
                    final com.dji.active.ui.DJIActiveActivity.2 bOh;

                    com.dji.active.ui.DJIActiveActivity.2.1(com.dji.active.ui.DJIActiveActivity.2 dJIActiveActivity$20) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    public void Jm() {
        int v = ActivityCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "android.permission.ACCESS_COARSE_LOCATION");
        if(Build.VERSION.SDK_INT >= 23 && v != 0) {
            ActivityCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 0);
            return;
        }
        ActivateWiFiManager.getInstance().FS();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveActivity dJIActiveActivity0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveActivity dJIActiveActivity0, boolean z) {
    }

    @Override  // android.app.Activity
    protected void attachBaseContext(Context context0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ActivateDataManager.getInstance().y(false);
        this.bOd.r(false);
        DJIEventBusUtil.getDefault().unregister(this);
        DJIVerifyPhoneManager.getInstance().HN();
        DJIActiveLauncher.getInstance().Hl();
        DJIEventBusUtil.getDefault().post(ActivateAction.DESTROY);
        DeviceCheckManager.bGn = DeviceCheckStatus.NotGet;
        DJIEventBusUtil.getDefault().post(ActivateAction.ACTIVE_FINISH);
        this.inject.GR();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        if(com.dji.active.ui.DJIActiveActivity.3.$SwitchMap$dji$midware$data$manager$P3$DataCameraEvent[dataCameraEvent0.ordinal()] == 2 && (ActivateDataManager.getInstance().Iu()) && !DJIIndustryCareManager.getInstance().HI()) {
            this.finish();
        }
    }

    @Override  // android.app.Activity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // android.app.Activity
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        ActivateWiFiManager.getInstance().FS();
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    @Override  // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.inject.sometimesNaive(true);
        if(this.inject.Gn()) {
            this.Jm();
            ActivateDataManager.getInstance().eK(ActivateWiFiManager.getInstance().FR());
            ActivateDataManager.getInstance().aw(ActivateWiFiManager.getInstance().FW());
        }
        DJIEventBusUtil.getDefault().post(ActivateAction.ACTIVE_START);
    }

    @Override  // android.app.Activity
    protected void onStop() {
    }

    class com.dji.active.ui.DJIActiveActivity.3 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;

        static {
        }
    }

}

