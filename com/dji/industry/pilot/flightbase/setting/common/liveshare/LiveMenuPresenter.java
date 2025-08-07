package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import android.content.Context;
import android.text.TextUtils;
import com.dji.industry.pilot.data.entity.GBLiveConfig;
import com.dji.industry.pilot.data.exception.ServiceException;
import com.dji.industry.pilot.domain.event.LiveVideoEvent;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.FlightHubLevel;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class LiveMenuPresenter implements Presenter {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LiveShareType extends Enum {
        public static final enum LiveShareType DJI_CUSTOM_LIVE_SHARE;
        public static final enum LiveShareType DJI_PLATFORM_LIVE_SHARE;
        public static final enum LiveShareType GB_LIVE_SHARE;
        private static final LiveShareType[] dSe;
        private final int value;

        static {
        }

        private LiveShareType(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareType liveMenuPresenter$LiveShareType0) {
        }

        public int getValue() {
        }

        public static LiveShareType valueOf(String s) {
        }

        public static LiveShareType[] values() {
        }
    }

    private static final String TAG;
    UserRepository csM;
    FlightControllerInteractor dER;
    FlightHubInteractor dQJ;
    private View dRU;
    AircraftInteractor dRW;
    private volatile String dRX;
    private final int dRY;
    private final int dRZ;
    private final int dSa;
    private CompositeDisposable dSb;
    private Disposable dSc;
    private LiveShareType dSd;
    CameraInteractor dzs;
    private Context mContext;

    public LiveMenuPresenter(Context context0, View liveMenuContract$View0) {
    }

    private void Kk(Throwable throwable0) throws Exception {
    }

    private void Kkk(Throwable throwable0) throws Exception {
    }

    private static void Kkkk(Throwable throwable0) throws Exception {
    }

    private void Kkkkk(Throwable throwable0) {
    }

    private void OO0(Boolean boolean0) throws Exception {
    }

    private SingleSource QQOOOOO(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            return this.aCw();
        }
        FlightHubLevel flightHubLevel0 = new FlightHubLevel();
        flightHubLevel0.setFlag(-1);
        return Single.fE(flightHubLevel0);
    }

    private void QQOOOOOO(Boolean boolean0) throws Exception {
    }

    private void QQOOOOOOO(Boolean boolean0) throws Exception {
    }

    private void QQOOOOOOOO(Boolean boolean0) throws Exception {
    }

    private void QQOOOOOOOOO(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GBLiveConfig gBLiveConfig0, CameraIndex cameraIndex0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubLevel flightHubLevel0) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CameraIndex cameraIndex0, int v) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GBLiveConfig gBLiveConfig0, CameraIndex cameraIndex0, String s) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CameraIndex cameraIndex0, String s1) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Long long0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GBLiveConfig gBLiveConfig0, CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CameraIndex cameraIndex0) {
        this.dSd = LiveShareType.DJI_CUSTOM_LIVE_SHARE;
        this.dSb.Wwwwwwwwwwwwwwwwwwwwwwww(this.aCF().onErrorReturnItem("").observeOn(AndroidSchedulers.eiu()).flatMap(new -..Lambda.LiveMenuPresenter.sWx6RNtuICAOx-7r3pMsxJg3Qts(this, s, cameraIndex0)).doOnSubscribe(new -..Lambda.LiveMenuPresenter.bAlhJ_Ff6Q_A2_Takd6iIHJ4R_8(this)).subscribe(new -..Lambda.LiveMenuPresenter.mGp2vZd2jbR7Rb3rMA-zSuMiNew(this), new -..Lambda.LiveMenuPresenter.WgvGjbXFNHFenBRkRJlbj2Mjp1M(this)));
    }

    public Single aCE() {
    }

    private Observable aCF() {
    }

    private boolean aCG() {
    }

    private void aCH() {
    }

    private void aCI() {
        if(this.dSc != null && !this.dSc.isDisposed()) {
            this.dSc.dispose();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public void aCv() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public Single aCw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public boolean aoI() {
    }

    private Single eQ(String s) {
    }

    private void ej(boolean z) {
    }

    private void hs(String s) throws Exception {
        if(!TextUtils.isEmpty(s)) {
            this.dSc = Observable.interval(30L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.eiu()).flatMap(new -..Lambda.LiveMenuPresenter.AmTZXH-ZaN9KBeaUJytjImGdsXI(this, s)).subscribe(new -..Lambda.LiveMenuPresenter.3zPKbrk3hsPMpGnp7vsb4mnO5Z4(this), new -..Lambda.LiveMenuPresenter.M9Gr_kqspt7hEmcDEOSXxMy_XLA(this));
        }
    }

    private void ht(String s) throws Exception {
    }

    private ObservableSource hu(String s) throws Exception {
        return TextUtils.isEmpty(s) ? Observable.error(new ServiceException(290, "Failed to obtain device SN. Please make sure the device is connected properly.")) : this.eQ(s).ehB();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public void i(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$Presenter
    public boolean j(CameraIndex cameraIndex0) {
    }

    public static ObservableSource lambda$0QH86bIN7RGabYdRikurpAspBok(LiveMenuPresenter liveMenuPresenter0, GBLiveConfig gBLiveConfig0, CameraIndex cameraIndex0, String s) {
    }

    public static ObservableSource lambda$2xETkNj80kPXAitdBKPjtlIQe2I(LiveMenuPresenter liveMenuPresenter0, CameraIndex cameraIndex0, String s) {
    }

    public static void lambda$3zPKbrk3hsPMpGnp7vsb4mnO5Z4(LiveMenuPresenter liveMenuPresenter0, Boolean boolean0) {
    }

    public static ObservableSource lambda$AmTZXH-ZaN9KBeaUJytjImGdsXI(LiveMenuPresenter liveMenuPresenter0, String s, Long long0) {
    }

    public static void lambda$FsXYrMH05xecoNVRDPZTJVs4ec0(LiveMenuPresenter liveMenuPresenter0, String s) {
    }

    public static void lambda$KQzbasb5sFWrXpPdZazjNKRnygI(Throwable throwable0) {
        LiveMenuPresenter.Kkkk(throwable0);
    }

    public static void lambda$KV-N5jvsV6jSEfhoG2DPqcv3ryo(LiveMenuPresenter liveMenuPresenter0, Disposable disposable0) {
    }

    public static void lambda$M9Gr_kqspt7hEmcDEOSXxMy_XLA(LiveMenuPresenter liveMenuPresenter0, Throwable throwable0) {
        liveMenuPresenter0.Kkk(throwable0);
    }

    public static void lambda$WgvGjbXFNHFenBRkRJlbj2Mjp1M(LiveMenuPresenter liveMenuPresenter0, Throwable throwable0) {
    }

    public static void lambda$aNPWjhDUMWCP2HNkbgAoO_IjEsA(LiveMenuPresenter liveMenuPresenter0, Boolean boolean0) {
    }

    public static ObservableSource lambda$awkC9M8ueolETjW-mY6ZCkp8Ko8(LiveMenuPresenter liveMenuPresenter0, String s) {
    }

    public static void lambda$bAlhJ_Ff6Q_A2_Takd6iIHJ4R_8(LiveMenuPresenter liveMenuPresenter0, Disposable disposable0) {
    }

    public static void lambda$mGp2vZd2jbR7Rb3rMA-zSuMiNew(LiveMenuPresenter liveMenuPresenter0, Boolean boolean0) {
        liveMenuPresenter0.QQOOOOOOO(boolean0);
    }

    public static SingleSource lambda$mR90-AOSIR0KC4JJJdy5uooVzi4(LiveMenuPresenter liveMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$qAkIUUQJmNuLpQw-wMgJEE6i1DM(LiveMenuPresenter liveMenuPresenter0, FlightHubLevel flightHubLevel0) {
    }

    public static void lambda$s8wzHQq-Pg6fe8CfAmBxZFVJ-mE(LiveMenuPresenter liveMenuPresenter0, Disposable disposable0) {
    }

    public static void lambda$srqfHloPjqVPG9vLLoQOc2o5v3w(LiveMenuPresenter liveMenuPresenter0, Throwable throwable0) {
    }

    public static void lambda$y5xTFsXHEbGx442M_GrTEYZ8L_Q(LiveMenuPresenter liveMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$yX6ht_g23wKoD0PJPQvlYDfoU8k(LiveMenuPresenter liveMenuPresenter0, Boolean boolean0) {
        liveMenuPresenter0.QQOOOOOO(boolean0);
    }

    public void onEventRcModeChange(RemoteControllerMode remoteControllerMode0) {
    }

    public void onEventUpdateButton(LiveVideoEvent liveVideoEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

