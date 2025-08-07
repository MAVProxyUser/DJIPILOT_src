package com.dji.industry.pilot.flightbase.landing;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.PerceptionDataRepository;
import com.dji.industry.pilot.view.FlatLandingDialog.onLandingClickListener;
import com.dji.industry.pilot.view.FlatLandingDialog;
import dji.common.flightcontroller.VisionControlState;
import dji.common.flightcontroller.VisionLandingProtectionState;
import dji.keysdk.FlightControllerKey;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

public class LandingProtectionController {
    static class LandingProtectionControllerHolder {
        private static final LandingProtectionController dBr;

        static {
        }

        static LandingProtectionController auv() {
        }
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    PerceptionDataRepository dBj;
    private WeakReference dBk;
    private Disposable dBl;
    private Disposable dBm;
    private FlatLandingDialog dBn;
    private VisionLandingProtectionState dBo;
    private boolean drV;
    KeyManagerDataRepository dzC;

    private LandingProtectionController() {
        this.dBk = new WeakReference(null);
        this.atQ();
    }

    LandingProtectionController(com.dji.industry.pilot.flightbase.landing.LandingProtectionController.1 landingProtectionController$10) {
    }

    private void Illlllllllllllll(Boolean boolean0) throws Exception {
    }

    private void Illllllllllllllll(Boolean boolean0) throws Exception {
    }

    private void Illlllllllllllllll(Boolean boolean0) throws Exception {
    }

    public void Kkkkkkkkkkkkkkkkkkk(Activity activity0) {
        this.dBk = new WeakReference(activity0);
        this.cCd = new CompositeDisposable();
        this.aul();
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Context context0, String s) {

        class com.dji.industry.pilot.flightbase.landing.LandingProtectionController.1 implements onLandingClickListener {
            final LandingProtectionController dBp;

            com.dji.industry.pilot.flightbase.landing.LandingProtectionController.1(LandingProtectionController landingProtectionController0) {
            }

            @Override  // com.dji.industry.pilot.view.FlatLandingDialog$onLandingClickListener
            public void aut() {
            }

            @Override  // com.dji.industry.pilot.view.FlatLandingDialog$onLandingClickListener
            public void auu() {
                LandingProtectionController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dBp);
                LandingProtectionController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dBp);
            }
        }

    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController landingProtectionController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionControlState visionControlState0) throws Exception {
        if(visionControlState0 != null && visionControlState0.landingProtectionState() != null) {
            this.dBo = visionControlState0.landingProtectionState();
            this.aun();
        }
    }

    private static Boolean aq(Object object0) throws Exception {
    }

    void atQ() {
    }

    private void aul() {
    }

    private void aum() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("IsFlying");
        this.dBm = this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).observeOn(AndroidSchedulers.eiu()).map(-..Lambda.LandingProtectionController.eeP3MtuFpyc-OEyxuxtqc4VQZEI.INSTANCE).subscribe(new -..Lambda.LandingProtectionController.nwlZpvgIHHfHC1eRea57y9QU9e8(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dBm);
    }

    private void aun() {
    }

    private void auo() {
    }

    private void aup() {
        CompositeDisposable compositeDisposable0 = this.cCd;
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        Scheduler scheduler0 = AndroidSchedulers.eiu();
        -..Lambda.LandingProtectionController.6bPRlf0dv3d3Uhn2Xupd2eUAWjk -$$Lambda$LandingProtectionController$6bPRlf0dv3d3Uhn2Xupd2eUAWjk0 = new -..Lambda.LandingProtectionController.6bPRlf0dv3d3Uhn2Xupd2eUAWjk(this);
        compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(Observable.just(Boolean.valueOf(true)).delay(8L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$LandingProtectionController$6bPRlf0dv3d3Uhn2Xupd2eUAWjk0));
    }

    private void auq() {
    }

    private void aur() {
    }

    public static LandingProtectionController aus() {
    }

    private void gP(String s) {
    }

    public static void lambda$0YaWkECK8W2NTnQ5T-gcLkjbgHM(LandingProtectionController landingProtectionController0, Boolean boolean0) {
    }

    public static void lambda$6bPRlf0dv3d3Uhn2Xupd2eUAWjk(LandingProtectionController landingProtectionController0, Boolean boolean0) {
    }

    public static void lambda$9IM5jj7u98PMO86Lk64PfujMyvc(Throwable throwable0) {
    }

    public static void lambda$Sq2rViBxSBc9nnOKh4I3Mv2CMgk(LandingProtectionController landingProtectionController0, DialogInterface dialogInterface0) {
    }

    public static Boolean lambda$eeP3MtuFpyc-OEyxuxtqc4VQZEI(Object object0) {
    }

    public static void lambda$nwlZpvgIHHfHC1eRea57y9QU9e8(LandingProtectionController landingProtectionController0, Boolean boolean0) {
    }

    public static void lambda$qnfN-gRrAeCAF-0Icw_rVdFsP8Q(LandingProtectionController landingProtectionController0, VisionControlState visionControlState0) {
    }

    public void onEventFlatLanding(Boolean boolean0) {
    }

    public void unregister() {
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
        }
    }

    class com.dji.industry.pilot.flightbase.landing.LandingProtectionController.2 {
        static final int[] dBq;

        static {
        }
    }

}

