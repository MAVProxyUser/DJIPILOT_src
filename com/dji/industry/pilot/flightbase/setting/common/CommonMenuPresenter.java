package com.dji.industry.pilot.flightbase.setting.common;

import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.impl.BatteryDataRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.ui.utils.UILibSharedPreferences;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class CommonMenuPresenter implements Presenter {
    private static final String TAG;
    CameraRepository cNe;
    UserRepository csM;
    FlightControllerInteractor csN;
    PayloadDataRepository dLW;
    View dQI;
    FlightHubInteractor dQJ;
    BatteryDataRepository dQK;
    private String dQL;
    private CompositeDisposable dQM;
    RemoteControllerInteractor dsQ;
    GimbalInteractor dsR;
    FlyZoneRepository dtk;
    KeyManagerDataRepository dzC;
    CameraInteractor dzs;
    AircraftInteractor mAircraftInteractor;

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable Illllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable Illlllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable Illllllllllllllllllll(CameraIndex cameraIndex0) {
    }

    private static String Kkkkkkk(Throwable throwable0) throws Exception {
        return "N/A";
    }

    private static String Kkkkkkkk(Throwable throwable0) throws Exception {
        return "N/A";
    }

    private static String Kkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private static String Kkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private static String Kkkkkkkkkkk(Throwable throwable0) throws Exception {
        return "N/A";
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean Kkkkkkkkkkkkkk(CameraIndex cameraIndex0) {
        return this.dzs.Kkkkkkkkkkkkkk(cameraIndex0);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public String Wwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        return this.dzs.Wwwwwwwwwwwwwwwwwwwww(cameraIndex0);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
        return this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0);
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, boolean z) {
        return this.dtk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customUnlockZone0, z).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean Zi() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean aBA() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean aBB() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public List aBC() {
        return this.dzs.acM();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aBp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aBq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aBr() {
        return this.dsQ.aed().onErrorReturn(-..Lambda.CommonMenuPresenter.8ccNP4b8phCpUHXO4xOTF1Q_8oU.INSTANCE).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aBs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public int aBt() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean aBu() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean aBv() {
        return PreferencesUtil.getBoolean("pref_key_show_gps", true);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public int aBw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public int aBx() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public int aBy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aBz() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aco() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aen() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable aew() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable afx() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable afy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public boolean axN() {
        return PreferencesUtil.getBoolean("pref_key_show_route", true);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable bm(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void dY(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void dZ(boolean z) {
        PreferencesUtil.putBoolean("pref_key_show_route", z);
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_show_route_changed", Boolean.valueOf(z));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void ea(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable f(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable g(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public int getUnit() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable h(CameraIndex cameraIndex0) {
    }

    public static String lambda$8ccNP4b8phCpUHXO4xOTF1Q_8oU(Throwable throwable0) {
    }

    public static String lambda$Hzu_aH8y2tSCJd3t8wxsxi83Vck(Throwable throwable0) {
    }

    public static String lambda$RdQSUEEn6sNhzXYNd-OEtTvyl-E(Throwable throwable0) {
    }

    public static String lambda$iJGFBg4ZKe0ljpm2QR9IXDKJYoc(Throwable throwable0) {
    }

    public static String lambda$r9zaspx0NjPVyVAHSMp31fK4GsQ(CameraIndex cameraIndex0, Throwable throwable0) {
    }

    public static String lambda$zrRVPI543nmLsF7x5YXFKUc30_w(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void nF(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void nG(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void nH(int v) {
        SharedPreferencesUtil.putInt("pref_key_area_unit", v, false);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void nI(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public void nJ(int v) {
        PreferencesUtil.putInt("pref_key_gps_format_pattern", v);
        UILibSharedPreferences.Illlllll(Pandora.getContext(), v);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$Presenter
    public Observable nK(int v) {
    }

    private boolean nL(int v) {
        switch(v) {
            case 0: 
            case 3: 
            case 5: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

