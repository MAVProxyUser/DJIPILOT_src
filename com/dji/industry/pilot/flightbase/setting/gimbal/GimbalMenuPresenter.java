package com.dji.industry.pilot.flightbase.setting.gimbal;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.model.Axis;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.reporter.Reporter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

public class GimbalMenuPresenter implements MultiRcGimbalStateListener, Presenter {
    FlightControllerInteractor csP;
    private CameraIndex dWT;
    private View dWU;
    public static final int dWV;
    private Disposable dWW;
    List dWX;
    private Disposable dWY;
    private Disposable dWZ;
    GimbalInteractor dsR;
    private CameraIndex duJ;
    CameraInteractor dzs;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    @Inject
    public GimbalMenuPresenter(View gimbalMenuContract$View0) {
        this.duJ = CameraIndex.CAMERA_1;
        this.dWU = gimbalMenuContract$View0;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Ccc(int v, int v1) {
    }

    private void Il(Integer integer0) throws Exception {
    }

    private static ObservableSource Lllllll(Boolean boolean0) throws Exception {
    }

    private static void Sss(String s, String s1) throws Exception {
    }

    private ObservableTransformer Sssss(String s, String s1) {
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.17 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.17(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.16 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.16() {
                GimbalMenuPresenter.this = gimbalMenuPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuPresenter gimbalMenuPresenter0) {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Observable observable0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.13 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.13(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
                LogUtil.e(throwable0.getMessage(), new Object[0]);
                return (int)0;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.14 implements Action {
            final Axis cPd;
            final int cPf;
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.14(GimbalMenuPresenter gimbalMenuPresenter0, Axis axis0, int v) {
            }

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.15 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.15(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                if(!(throwable0 instanceof UnavailableException)) {
                    ToastBox.iT(0x7F1119B4);  // string:setting_menu_setting_fail "Setting failed"
                }
                LogUtil.e(throwable0.getMessage(), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.10 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.10(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
        return this.dsR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, axis0, v).observeOn(AndroidSchedulers.eiu()).onErrorReturn(new Function() {
            final GimbalMenuPresenter dXa;

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).doOnComplete(new Action(axis0, v) {
            final Axis cPd;
            final int cPe;
            final GimbalMenuPresenter dXa;

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
                HashMap hashMap0 = new HashMap(2);
                hashMap0.put("axis", String.valueOf(this.cPd.value()));
                hashMap0.put("edit_result", String.valueOf(this.cPe));
                Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_droneset_gimbal_smooth_setup", hashMap0);
            }
        });
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEj() {
        return this.dsR.Lllll(this.duJ).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEk() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEl() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEn() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEo() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEt() {
        return this.dsR.Uu(this.duJ).onErrorReturnItem(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aEu() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public void aEv() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public int aEw() {
        return this.duJ.gimbalIndex();
    }

    private void aEy() {
    }

    private void aFe() {
    }

    private void aFf() {
        if(this.dWW == null || (this.dWW.isDisposed())) {
            this.dWW = Observable.fromCallable(new -..Lambda.GimbalMenuPresenter.80EMVLlX1gHEr1cZTp6AP4PyiwM(this)).flatMap(-..Lambda.GimbalMenuPresenter.17s00u8zq97DmpWWydjenfbHsYs.INSTANCE).retryWhen(-..Lambda.GimbalMenuPresenter.3TazH-tKZuFFgy1YRmqC7xurjkQ.INSTANCE).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.GimbalMenuPresenter.YKCYQRD7MvbhfSbEw_lIc5SjwTU(this));
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dWW);
    }

    private boolean aFg() {
        return this.dsR.Llllllllllll(this.duJ);
    }

    private boolean aFh() {
        return this.dsR.afH().size() > 0;
    }

    private void aFi() {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.1 implements Consumer {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.1() {
                GimbalMenuPresenter.this = gimbalMenuPresenter0;
                super();
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.2 implements Consumer {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.2(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void aFj() {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.3 implements Consumer {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.3(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.4 implements Consumer {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.4() {
                GimbalMenuPresenter.this = gimbalMenuPresenter0;
                super();
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void aFk() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis.PITCH).subscribe(new Consumer() {
            final GimbalMenuPresenter dXa;

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis.YAW).subscribe(new Consumer() {
            final GimbalMenuPresenter dXa;

            {
                GimbalMenuPresenter.this = gimbalMenuPresenter0;
                super();
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Illllllllllll(((Integer)object0));
            }
        }));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis.ROLL).subscribe(new Consumer() {
            final GimbalMenuPresenter dXa;

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }));
    }

    private void aFl() {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.8 implements Consumer {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.8(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void aFm() {
        if(this.dWY != null && !this.dWY.isDisposed()) {
            this.dWY.dispose();
        }
        this.dWY = this.dsR.Uuuu(this.duJ).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new Consumer() {
            final GimbalMenuPresenter dXa;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        });
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dWY);
    }

    private void aFn() {
        this.dWU.ou((this.dzs.Kkkkkkkkkkk(this.duJ) ? 0 : 8));
    }

    public Observable aFo() {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.19 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.19() {
                GimbalMenuPresenter.this = gimbalMenuPresenter0;
                super();
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void aFp() {
    }

    private void aFq() {
    }

    public int aFr() {
    }

    private void aFs() {
        this.aEy();
        this.aFi();
        this.aFl();
        this.aFj();
        this.aFk();
        this.aFm();
        this.aFn();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable aen() {
        return this.csP.aen().observeOn(AndroidSchedulers.eiu());
    }

    private void av(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable es(boolean z) {
        Observable observable0 = this.dsR.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, z).onErrorReturnItem(Boolean.valueOf(false));
        return z ? observable0.compose(this.Sssss("DPilot_droneset_pitch_extension_enable", "2")) : observable0.compose(this.Sssss("DPilot_droneset_pitch_extension_enable", "1"));
    }

    private int l(CameraIndex cameraIndex0) {
    }

    public static ObservableSource lambda$17s00u8zq97DmpWWydjenfbHsYs(Boolean boolean0) {
        return GimbalMenuPresenter.Lllllll(boolean0);
    }

    public static ObservableSource lambda$3TazH-tKZuFFgy1YRmqC7xurjkQ(Observable observable0) {
    }

    public static boolean lambda$80EMVLlX1gHEr1cZTp6AP4PyiwM(GimbalMenuPresenter gimbalMenuPresenter0) {
        return gimbalMenuPresenter0.aFg();
    }

    public static void lambda$A6FcnUyOnCHRumtp6pPxNdvp4bM(String s, String s1) {
    }

    public static ObservableSource lambda$O1HvuSKr_bIKrzHg9Rn85uOiLh8(String s, String s1, Observable observable0) {
        return GimbalMenuPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, observable0);
    }

    public static void lambda$YKCYQRD7MvbhfSbEw_lIc5SjwTU(GimbalMenuPresenter gimbalMenuPresenter0, Object object0) {
    }

    public static void lambda$b84WIG2cmZLzxNIA6q85vyL9Vno(GimbalMenuPresenter gimbalMenuPresenter0, Integer integer0) {
    }

    public static void lambda$ddkFeHXdyzf80Qejfh8Kl_fl4Hs(GimbalMenuPresenter gimbalMenuPresenter0) {
    }

    private boolean m(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable oh(int v) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.18 implements Function {
            final GimbalMenuPresenter dXa;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuPresenter.18(GimbalMenuPresenter gimbalMenuPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public void oi(int v) {
        this.duJ = this.dWX == null ? CameraIndex.CAMERA_1 : ((CameraIndex)this.dWX.get(v));
        this.aFs();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public Observable oj(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$Presenter
    public void ok(int v) {
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcGimbalStateListener
    public void onMultiRcControlGimbalStateChanged(MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

