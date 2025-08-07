package com.dji.industry.pilot.playback;

import android.content.DialogInterface;
import android.os.Bundle;
import com.dji.industry.pilot.domain.model.media.Album;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import com.dji.industry.pilot.view.CommonProgressDialog;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class SharedMediaActivity extends ThemedActivity implements View {
    Presenter gda;
    protected boolean gdb;
    protected CommonProgressDialog gdc;

    private void OO00(ObservableEmitter observableEmitter0) throws Exception {
        this.gda.aOw().subscribe(new -..Lambda.SharedMediaActivity.JF5ikdiLbFE_cJrrG8-Z1Jb7lCQ(this, observableEmitter0), new -..Lambda.SharedMediaActivity.9j2S-YH53E3bnQu4GEDTY2OjQRc(this, observableEmitter0));
    }

    public void OO000(ObservableEmitter observableEmitter0) {
        this.hideLoadingDialog();
        CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111883, this, new OnClickListener(observableEmitter0) {  // string:setting_menu_common_no_team_tips "No team information found, please join 
                                                                                                                          // a team to continue."
            final ObservableEmitter cBN;
            final SharedMediaActivity gdd;

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
        atomicInteger0.set(v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, Throwable throwable0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, List list0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, List list0, AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$View
    public void byG() {
        if(this.gdb) {
            this.gdb = false;
            this.hideLoadingDialog();
            this.gda.uK(-1);
            if(this.gdc != null && (this.gdc.isShowing())) {
                this.gdc.dismiss();
            }
        }
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$View
    public void byc() {
    }

    protected void byo() {
    }

    public ArrayList byv() {
    }

    public Album bze() {
    }

    protected Observable bzf() {
        this.showLoadingDialog();
        return Observable.create(new -..Lambda.SharedMediaActivity.YZ8T47DjLtR1So36i4vhNGVvbZg(this));
    }

    @Override  // android.app.Activity
    public void finish() {
        Presenter playBackContract$Presenter0 = this.gda;
        if(playBackContract$Presenter0 != null) {
            playBackContract$Presenter0.byy();
            this.gda.uK(-1);
        }
        super.finish();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    protected void kh(boolean z) {
    }

    protected void ki(boolean z) {
    }

    public static void lambda$9CBfTxC9e1B2O0ubvMMirWlcUHg(AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    public static void lambda$9j2S-YH53E3bnQu4GEDTY2OjQRc(SharedMediaActivity sharedMediaActivity0, ObservableEmitter observableEmitter0, Throwable throwable0) {
    }

    public static void lambda$JF5ikdiLbFE_cJrrG8-Z1Jb7lCQ(SharedMediaActivity sharedMediaActivity0, ObservableEmitter observableEmitter0, List list0) {
    }

    public static void lambda$YZ8T47DjLtR1So36i4vhNGVvbZg(SharedMediaActivity sharedMediaActivity0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$eisH4n_zu965QuA-zmZQ7THgSzM(ObservableEmitter observableEmitter0, List list0, AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.gda.onStart();
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
        if(this.isNeedStop) {
            super.onDestroy();
            return;
        }
        this.gda.onStop();
        super.onDestroy();
    }
}

