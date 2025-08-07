package com.dji.industry.pilot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import com.dji.config.ApiConfig;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AppStatus;
import com.dji.industry.pilot.common.AppActivity;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class SplashActivity extends AppActivity {
    class AssetInstallReceiver extends BroadcastReceiver {
        final SplashActivity csq;

        private AssetInstallReceiver(SplashActivity splashActivity0) {
        }

        AssetInstallReceiver(SplashActivity splashActivity0, com.dji.industry.pilot.SplashActivity.1 splashActivity$10) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

    private static final String TAG;
    private AssetInstallReceiver mAssetInstallReceiver;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    static void access$000(SplashActivity splashActivity0) {
    }

    static void access$100(SplashActivity splashActivity0) {
    }

    static void access$200(SplashActivity splashActivity0) {
    }

    static void access$300(SplashActivity splashActivity0) {
    }

    static String access$400() {
    }

    private void checkAccountManager() {
    }

    private void checkPrivacyLogic() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private String[] getRequiredPermissions() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isFullscreenTheme() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedCheckInit() {
    }

    public void lambda$null$0$SplashActivity(DialogInterface dialogInterface0, int v) {
    }

    public void lambda$showPermissionRational$1$SplashActivity(Boolean boolean0) throws Exception {
    }

    private void navigateToHome() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
        Log.i("SplashActivity", "onCreate 1");
        AppStatus.setAppStatus(100);
        super.onCreate(bundle0);
        Log.i("SplashActivity", "onCreate 2");
        this.mCompositeDisposable = new CompositeDisposable();
        RxBus.aWN().register(this);
        if(ApiConfig.Nb().isDebug()) {
            ToastBox.showToast("目前在测试环境");
        }
        this.startSecondLevelInitialize();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    private void registerAssetsInstallBroadcast() {
    }

    private void requestSystemPermissions() {

        class com.dji.industry.pilot.SplashActivity.1 implements Consumer {
            final SplashActivity csq;

            com.dji.industry.pilot.SplashActivity.1(SplashActivity splashActivity0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void showPermissionRational() {
    }

    private void startInstallActivity() {
    }

    private void startSecondLevelInitialize() {

        class com.dji.industry.pilot.SplashActivity.2 implements Consumer {
            final SplashActivity csq;

            com.dji.industry.pilot.SplashActivity.2(SplashActivity splashActivity0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.SplashActivity.3 implements Consumer {
            final SplashActivity csq;

            com.dji.industry.pilot.SplashActivity.3() {
                SplashActivity.this = splashActivity0;
                super();
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    private void unregisterAssetsInstallBroadcast() {
    }
}

