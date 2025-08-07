package com.dji.industry.pilot.flightbase.landing;

import android.app.Activity;
import android.content.Context;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.manualflight.SlidingConfirmDialog.OnSlidingConfirmChangeListener;
import com.dji.industry.pilot.manualflight.SlidingConfirmDialog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;

public class TwoStageLandingController {
    static class TwoStageLandingDialogHolder {
        private static final TwoStageLandingController dBz;

        static {
        }

        static TwoStageLandingController auB() {
        }
    }

    private CompositeDisposable cCd;
    private WeakReference dBk;
    FlightControllerDataRepository dBu;
    private boolean dBv;
    private SlidingConfirmDialog dBw;
    private SimpleDialog dBx;

    private TwoStageLandingController() {
    }

    TwoStageLandingController(com.dji.industry.pilot.flightbase.landing.TwoStageLandingController.1 twoStageLandingController$10) {
    }

    private void Illllllllllllll(Boolean boolean0) throws Exception {
    }

    public void Kkkkkkkkkkkkkkkkkkk(Activity activity0) {
    }

    private void Ooooooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwoStageLandingController twoStageLandingController0) {
    }

    private LandingType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Boolean boolean0, Integer integer1, float[] arr_f) {
    }

    private LandingType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, Integer integer0, Boolean boolean0, Integer integer1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, float f) {

        class com.dji.industry.pilot.flightbase.landing.TwoStageLandingController.1 implements OnSlidingConfirmChangeListener {
            final TwoStageLandingController dBy;

            com.dji.industry.pilot.flightbase.landing.TwoStageLandingController.1() {
                TwoStageLandingController.this = twoStageLandingController0;
                super();
            }

            @Override  // com.dji.industry.pilot.manualflight.SlidingConfirmDialog$OnSlidingConfirmChangeListener
            public void dq(boolean z) {
                if(z) {
                    TwoStageLandingController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwoStageLandingController.this);
                    TwoStageLandingController.this.auz();
                }
            }

            @Override  // com.dji.industry.pilot.manualflight.SlidingConfirmDialog$OnSlidingConfirmChangeListener
            public void onCancelClicked() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingType landingType0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwoStageLandingController twoStageLandingController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, LandingType landingType0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(landingType0, arr_f[0]);
    }

    private void atQ() {
    }

    public static TwoStageLandingController auA() {
        return TwoStageLandingDialogHolder.auB();
    }

    private void auw() {
        float[] arr_f = {0.0f};
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(Observable.combineLatest(this.dBu.aeI(), this.dBu.aeH(), this.dBu.aeq(), new -..Lambda.TwoStageLandingController.QjtQXRIBxWFPOrwXex9njLndqTs(this, arr_f)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.TwoStageLandingController.hyYFndiKVAt2glRXcXuX7JuBavA(this, arr_f)));
    }

    private void aux() {
    }

    private void auy() {
    }

    public void auz() {
    }

    private void confirmLanding() {
    }

    public static void lambda$DXQzQdgKWezdhbW_LWItBa2PnH4(TwoStageLandingController twoStageLandingController0, Boolean boolean0) {
    }

    public static void lambda$FrW1AIS1PNWTb_ji9842OtdrKLA(TwoStageLandingController twoStageLandingController0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static LandingType lambda$QjtQXRIBxWFPOrwXex9njLndqTs(TwoStageLandingController twoStageLandingController0, float[] arr_f, Integer integer0, Boolean boolean0, Integer integer1) {
    }

    public static void lambda$hyYFndiKVAt2glRXcXuX7JuBavA(TwoStageLandingController twoStageLandingController0, float[] arr_f, LandingType landingType0) {
        twoStageLandingController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f, landingType0);
    }

    public void unregister() {
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
        }
    }
}

