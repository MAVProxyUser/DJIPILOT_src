package com.dji.industry.pilot.flighthub;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.BaseSingleObserver;
import com.dji.industry.pilot.common.WebviewActivity;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MyTeamWebActivity extends WebviewActivity implements View {
    private CompositeDisposable dTP;
    MyTeamPresenter exn;
    private static final String exo;
    private int exq;

    @Override  // com.dji.industry.pilot.common.WebviewActivity
    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyTeamWebActivity myTeamWebActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyTeamWebActivity myTeamWebActivity0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {

        class com.dji.industry.pilot.flighthub.MyTeamWebActivity.2 extends BaseSingleObserver {
            final MyTeamWebActivity exr;

            com.dji.industry.pilot.flighthub.MyTeamWebActivity.2(MyTeamWebActivity myTeamWebActivity0) {
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                MyTeamWebActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.exr).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
                this.exr.showLoadingDialog();
            }

            public void onSuccess(Boolean boolean0) {
                this.exr.hideLoadingDialog();
                ToastBox.iT((boolean0.booleanValue() ? 0x7F1106B9 : 0x7F1106B7));  // string:fh_logout_team_success "Exited team successfully."
                if(boolean0.booleanValue()) {
                    MyTeamWebActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.exr);
                }
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    public void Zz(List list0) {
    }

    private void aOB() {

        class com.dji.industry.pilot.flighthub.MyTeamWebActivity.1 extends BaseSingleObserver {
            final MyTeamWebActivity exr;

            com.dji.industry.pilot.flighthub.MyTeamWebActivity.1(MyTeamWebActivity myTeamWebActivity0) {
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    @Override  // android.app.Activity
    public ComponentName getCallingActivity() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$QCH9L-tRw70RSKB1-cQ0yIoQAhg(AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    public static void lambda$pEdYgooh2yEqy0HcKfSV7P-xMWY(MyTeamWebActivity myTeamWebActivity0, List list0, AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    @Override  // com.dji.industry.pilot.common.WebviewActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.common.WebviewActivity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }
}

