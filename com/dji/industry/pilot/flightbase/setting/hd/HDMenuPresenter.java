package com.dji.industry.pilot.flightbase.setting.hd;

import android.database.ContentObserver;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.exception.NotSupportException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.HDMIDisplayEvent;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.domain.model.SecondaryVideoFormat;
import com.dji.industry.pilot.domain.model.SecondaryVideoOutputPort;
import com.dji.industry.pilot.domain.model.SystemHDMIMode;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class HDMenuPresenter implements Presenter {
    class HDMIStateObserver extends ContentObserver {
        final HDMenuPresenter dYL;

        private HDMIStateObserver(HDMenuPresenter hDMenuPresenter0) {
        }

        HDMIStateObserver(HDMenuPresenter hDMenuPresenter0, com.dji.industry.pilot.flightbase.setting.hd.HDMenuPresenter.1 hDMenuPresenter$10) {
        }

        @Override  // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            if(this.dYL.mCompositeDisposable != null) {
                this.dYL.aGi();
            }
        }
    }

    private static final String TAG;
    private View dYI;
    AirLinkInteractor dYJ;
    private HDMIStateObserver dYK;
    CameraInteractor dzs;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;
    RemoteControllerInteractor mRcInteractor;

    public HDMenuPresenter(View hDMenuContract$View0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public String Ccccccc(CameraIndex cameraIndex0) {
    }

    private void IIlllllll(Integer integer0) throws Exception {
    }

    private void IIllllllll(Integer integer0) throws Exception {
        this.dYI.oE(integer0.intValue());
    }

    private void Illll(Throwable throwable0) throws Exception {
    }

    private static Boolean Illlll(Throwable throwable0) throws Exception {
    }

    private static Boolean Illllll(Throwable throwable0) throws Exception {
    }

    private static Boolean Illlllll(Throwable throwable0) throws Exception {
    }

    private static Boolean Illllllll(Throwable throwable0) throws Exception {
    }

    private void Illlllllll(Throwable throwable0) throws Exception {
        this.dYI.aFY();
    }

    private boolean Illllllllll(Throwable throwable0) {
        return ((throwable0 instanceof NotSupportException)) || ((throwable0 instanceof UnavailableException));
    }

    private void Kk(Throwable throwable0) throws Exception {
    }

    private void Llll(Boolean boolean0) throws Exception {
    }

    private void Lllll(Boolean boolean0) throws Exception {
        this.dYI.eG(boolean0.booleanValue());
    }

    private void Llllll(Boolean boolean0) throws Exception {
    }

    private static void O0(ObservableEmitter observableEmitter0) throws Exception {
        observableEmitter0.onNext(Integer.valueOf(SharedPreferencesUtil.getInt("pref_key_system_hdmi_mode", 0, false)));
        observableEmitter0.onComplete();
    }

    private static void Ss(String s, String s1) throws Exception {
    }

    private ObservableTransformer Sssss(String s, String s1) {
    }

    private void Ssssss(Boolean boolean0) throws Exception {
        this.dYI.eB(boolean0.booleanValue());
    }

    private void Wwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
        if(!boolean1.booleanValue()) {
            return "";
        }
        return boolean0.booleanValue() ? AndUtil.iY(0x7F1106A9) : AndUtil.iY(0x7F1106A8);  // string:fh_cloud_is_on "On"
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Observable observable0) {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoFormat secondaryVideoFormat0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SystemHDMIMode systemHDMIMode0, int v, Boolean boolean0) throws Exception {
        HDMIDisplayEvent hDMIDisplayEvent0 = new HDMIDisplayEvent();
        hDMIDisplayEvent0.cp(true);
        hDMIDisplayEvent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(systemHDMIMode0);
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("event_toggle_hdmi_display", hDMIDisplayEvent0);
        this.dYI.oE(v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOutputPort[] arr_secondaryVideoOutputPort) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOutputPort[] arr_secondaryVideoOutputPort, Boolean boolean0) throws Exception {
        this.dYI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_secondaryVideoOutputPort, (boolean0.booleanValue() ? SecondaryVideoOutputPort.HDMI : SecondaryVideoOutputPort.SDI));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0, int v) {
        return this.mRcInteractor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonPosition0, v).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable aFS() {
        return this.dzs.Kkkkkkkkkkkkkkkkkk(CameraIndex.CAMERA_1).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public List aFT() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable aFU() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public boolean aFV() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public boolean aFW() {
    }

    private void aGd() {
    }

    private boolean aGe() {
    }

    private void aGf() {
    }

    public Observable aGg() {
    }

    private void aGh() {
        Boolean boolean0 = Boolean.valueOf(false);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dYJ.acb().onErrorReturnItem(boolean0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HDMenuPresenter.MUkdzU-yqmGtJ4cFUd-fWoMXok4(this)));
        if(this.dYJ.aoi().booleanValue()) {
            Disposable disposable0 = Observable.combineLatest(this.dYJ.aca().onErrorReturnItem(boolean0), this.dYJ.abV().onErrorReturnItem(boolean0), -..Lambda.HDMenuPresenter.6CBtCX-9bGajWI2vxBrdRR_fISA.INSTANCE).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HDMenuPresenter.s-rvede9cerQs-Tu0cU-QCg8X-M(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    private void aGi() {
    }

    private void aGj() {
    }

    private void aGk() {
    }

    private void aGl() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable aX(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable abH() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable abI() {
        return this.dYJ.abI().observeOn(AndroidSchedulers.eiu());
    }

    public Observable abL() {
    }

    private Observable abZ() {
    }

    public Observable agY() {
        return this.mRcInteractor.agY().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable ahc() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable ahd() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable ahe() {
        return this.mRcInteractor.ahe().observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(CommonPosition.BOTTOM_RIGHT);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable bE(boolean z) {
        Observable observable0 = this.mRcInteractor.bE(z).onErrorReturn(-..Lambda.HDMenuPresenter.tlo-3w7CDEKQXS9CCGKA_LPZjzw.INSTANCE);
        return z ? observable0.compose(this.Sssss("DPilot_droneset_HDMI_switch", "2")) : observable0.compose(this.Sssss("DPilot_droneset_HDMI_switch", "1"));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable bH(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable bI(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public void eA(boolean z) {
        Disposable disposable0 = this.mRcInteractor.bJ(z).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HDMenuPresenter.vYU6kCK0LlH3wr2QxmYXdb8FZF0(this, z));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void hC(String s) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public boolean isLteUsing() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable kq(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable kr(int v) {
    }

    public static void lambda$3zSxK9ltwmHVuia41IHag6zBOak(HDMenuPresenter hDMenuPresenter0, Integer integer0) {
        hDMenuPresenter0.IIllllllll(integer0);
    }

    public static String lambda$6CBtCX-9bGajWI2vxBrdRR_fISA(Boolean boolean0, Boolean boolean1) {
    }

    public static Boolean lambda$8Ysj7FdQGzNSkTLdGE2JN_vogoo(Throwable throwable0) {
    }

    public static void lambda$BwIofTEi7fQjat9vngWkase-vy4(HDMenuPresenter hDMenuPresenter0, Throwable throwable0) {
    }

    public static void lambda$H6k-bC-zFQ2_julJ4e99RAt5fnU(HDMenuPresenter hDMenuPresenter0, SecondaryVideoOutputPort[] arr_secondaryVideoOutputPort, Boolean boolean0) {
    }

    public static void lambda$I3TRk644na9AlX48CYYlNgRtxUg(String s, String s1) {
    }

    public static void lambda$JIcrkbFQqK3UAwvqzjF_FmNgz7w(HDMenuPresenter hDMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$LvrbbTSys4PlTkB8I15I9_LGxsM(HDMenuPresenter hDMenuPresenter0, Throwable throwable0) {
    }

    public static void lambda$MUkdzU-yqmGtJ4cFUd-fWoMXok4(HDMenuPresenter hDMenuPresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$U787xuEKJFgY5xFXqouF_n7QIJA(Throwable throwable0) {
    }

    public static void lambda$VSDVNGK-PJEb2fawIp79oNt9fDE(HDMenuPresenter hDMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$Vg7sfgZVjS4o9UHdQcuO5FumjQQ(HDMenuPresenter hDMenuPresenter0, SecondaryVideoOutputPort[] arr_secondaryVideoOutputPort) {
    }

    public static void lambda$bj7PjD4jPxlEimzY0g4GKLG3UPY(HDMenuPresenter hDMenuPresenter0, Boolean boolean0) {
        hDMenuPresenter0.Llllll(boolean0);
    }

    public static ObservableSource lambda$cLP1opUWO9BKo27-Cw-AEEsX9KU(String s, String s1, Observable observable0) {
    }

    public static void lambda$d7aabuBapvYuT6MwpfthVWs6tq4(HDMenuPresenter hDMenuPresenter0, SystemHDMIMode systemHDMIMode0, int v, Boolean boolean0) {
    }

    public static void lambda$iQBRbsb1J7PksZYpZdqRPYAMjwc(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$kxyoM97ImgH5fSFylzmq7bznv-w(HDMenuPresenter hDMenuPresenter0, Integer integer0) {
    }

    public static void lambda$q2UYGkpO_HUOE6ruJRZHwNwL8QU(int v, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$tDn9XdIvD_a77tXGZ0rh4wSraKI(HDMenuPresenter hDMenuPresenter0, Throwable throwable0) {
    }

    public static Boolean lambda$tlo-3w7CDEKQXS9CCGKA_LPZjzw(Throwable throwable0) {
    }

    public static void lambda$vYU6kCK0LlH3wr2QxmYXdb8FZF0(HDMenuPresenter hDMenuPresenter0, boolean z, Boolean boolean0) {
    }

    public static Boolean lambda$xaJyZ8n0uYADgL71UuTBP6am7Bc(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable oA(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable oB(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public void oC(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$Presenter
    public Observable oz(int v) {
    }

    class com.dji.industry.pilot.flightbase.setting.hd.HDMenuPresenter.1 {
    }

}

