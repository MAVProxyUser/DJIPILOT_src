package com.dji.industry.pilot.flightbase.setting.hd.sdr;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.HDInterference;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;

public class SdrChannelPresenter implements Presenter {
    private static final String TAG;
    AirLinkInteractor dYJ;
    CameraInteractor dzs;
    private View edA;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;
    RemoteControllerInteractor mRcInteractor;

    @Inject
    public SdrChannelPresenter(View sdrChannelContract$View0) {
        this.edA = sdrChannelContract$View0;
    }

    private void Il(Throwable throwable0) throws Exception {
    }

    private static Boolean Ill(Throwable throwable0) throws Exception {
    }

    private void Kk(Throwable throwable0) throws Exception {
        LogUtil.e("HDMenuPresenter", "HDInterferences error" + throwable0.getMessage());
        this.edA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    private static void Ooooooooooo(String s, String s1) throws Exception {
    }

    private ObservableTransformer Sssss(String s, String s1) {
    }

    private void Ssssss(Boolean boolean0) throws Exception {
    }

    private void Uuuuuuuuuuuu(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer) throws Exception {
        this.abI().subscribe(new -..Lambda.SdrChannelPresenter.J5ZXKD41a5H0tQjQtC_1VB09Hjs(this, arr_integer));
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Observable observable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDInterference[] arr_hDInterference) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Boolean boolean0) throws Exception {
        boolean z = true;
        this.edA.oN(((int)integer0) - 1);
        if((boolean0.booleanValue()) || (GlobalParamsManager.getInstance().bNF())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer, Integer integer0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public boolean aFW() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable aGW() {
    }

    private void aGd() {
    }

    public boolean aGe() {
    }

    private void aGh() {
    }

    private void aHa() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable aX(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable abH() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable abI() {
        return this.dYJ.abI().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable abL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable abZ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable kq(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$Presenter
    public Observable kr(int v) {
    }

    public static void lambda$8s-1i5pzuz6529YUarN9uX8yBpw(String s, String s1) {
    }

    public static ObservableSource lambda$EL2kPI0J3_2-dByMEbXOJcPWgpY(String s, String s1, Observable observable0) {
    }

    public static void lambda$IjeuLHkgsmQe0bIHdDed90Ql8Mo(SdrChannelPresenter sdrChannelPresenter0, HDInterference[] arr_hDInterference) {
    }

    public static void lambda$J5ZXKD41a5H0tQjQtC_1VB09Hjs(SdrChannelPresenter sdrChannelPresenter0, Integer[] arr_integer, Integer integer0) {
    }

    public static void lambda$RALyAyhqzyFYFRb4eiVSd87lqiQ(SdrChannelPresenter sdrChannelPresenter0, Boolean boolean0) {
    }

    public static void lambda$Vv5eUz2h29Zyja5xz9gY6kVTN4w(SdrChannelPresenter sdrChannelPresenter0, Integer[] arr_integer) {
    }

    public static Boolean lambda$WgFVFA48nqQbdnjoYWmkN9Oxxvc(SdrChannelPresenter sdrChannelPresenter0, Integer integer0, Boolean boolean0) {
    }

    public static void lambda$YrqELqTLocl-2Li7OkY9ru5d1bE(SdrChannelPresenter sdrChannelPresenter0, Throwable throwable0) {
        sdrChannelPresenter0.Kk(throwable0);
    }

    public static void lambda$iJ8oTzjpunLI8Re3UJ6dwS-eMck(SdrChannelPresenter sdrChannelPresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$tv6Bjn8Vizcrlo5RULXa64Pfg94(Throwable throwable0) {
        return SdrChannelPresenter.Ill(throwable0);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

