package com.dji.industry.pilot.flightbase.setting.omniperception;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.RadarKey;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class OmniPerceptionMenuPresenter implements Presenter {
    public static final float drR;
    public static final float drS;
    public static final float drT;
    CameraInteractor dzs;
    private View edP;
    PerceptionInteractor edQ;
    KeyManagerDataRepository edR;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    public OmniPerceptionMenuPresenter(View omniPerceptionMenuContract$View0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable Xxx(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable Xxxx(float f) {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("OmniDownRadarDistance");
        return this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0, Float.valueOf(f)).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable Xxxxx(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable Xxxxxx(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable Xxxxxxx(float f) {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("OmniDownAvoidanceDistance");
        return this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0, Float.valueOf(f)).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable Xxxxxxxx(float f) {
    }

    private static Float aA(Object object0) throws Exception {
    }

    private static Float aB(Object object0) throws Exception {
    }

    private static Float aC(Object object0) throws Exception {
        return (float)(((Float)object0));
    }

    private static Float aD(Object object0) throws Exception {
    }

    private static Float aE(Object object0) throws Exception {
    }

    private static Boolean aF(Object object0) throws Exception {
    }

    private static Boolean aG(Object object0) throws Exception {
    }

    private static Boolean aH(Object object0) throws Exception {
        return Boolean.valueOf(((Boolean)object0).booleanValue());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHk() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHl() {
        RadarKey radarKey0 = RadarKey.create("RadarUpwardsObstacleAvoidanceEnabled");
        return this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(radarKey0).map(-..Lambda.OmniPerceptionMenuPresenter.01ybnFMSDbVXFjyPSTBefnwdkUo.INSTANCE).onErrorReturnItem(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHn() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHo() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHt() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("OmniUpRadarDistance");
        return this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).map(-..Lambda.OmniPerceptionMenuPresenter.Nqccm8RFLoVMRk-K6iaLWDY0ZbY.INSTANCE).onErrorReturnItem(Float.valueOf(10.0f)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHu() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHv() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public float aHw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public float aHx() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aHz() {
    }

    private static Boolean aI(Object object0) throws Exception {
    }

    private static Boolean aJ(Object object0) throws Exception {
        return Boolean.valueOf(((Boolean)object0).booleanValue());
    }

    private static Boolean aK(Object object0) throws Exception {
    }

    private static Boolean aL(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable afZ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable aga() {
        return this.edQ.agb().onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    private static FillLightMode ax(Object object0) throws Exception {
    }

    private static FillLightMode ay(Object object0) throws Exception {
    }

    private static Float az(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable bA(boolean z) {
        return this.edQ.bA(z).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable bz(boolean z) {
        return this.edQ.bz(z).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable eR(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable eS(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable eT(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable eU(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable eV(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract$Presenter
    public Observable eW(boolean z) {
    }

    public static Boolean lambda$01ybnFMSDbVXFjyPSTBefnwdkUo(Object object0) {
    }

    public static FillLightMode lambda$3ohAhwdfCKIhaB0XAXHBcb8oNLw(Object object0) {
    }

    public static Float lambda$6XpC3szPMr_JrmInR8TX3n6axYE(Object object0) {
        return (Float)object0;
    }

    public static FillLightMode lambda$DR5LgIoINd9HPUAiTCoemambf8A(Object object0) {
        return (FillLightMode)object0;
    }

    public static Float lambda$IpCuucUk-9aND_AiypE8dhnmueI(Object object0) {
    }

    public static Float lambda$Nqccm8RFLoVMRk-K6iaLWDY0ZbY(Object object0) {
    }

    public static Boolean lambda$RqPClnE5e8N8Ndad_IcoGAg1E8k(Object object0) {
    }

    public static Float lambda$a3pk5OBfwnhV7RoR-KjDTmhtRI8(Object object0) {
    }

    public static Boolean lambda$iN6D_bZ1rRQh4-uYdo2_EWTmQiI(Object object0) {
    }

    public static Boolean lambda$lmKpdKOMq6mwbvjiHpwALzRe-0I(Object object0) {
        return OmniPerceptionMenuPresenter.aI(object0);
    }

    public static Boolean lambda$lmTeoHFD1mYmWwa7f5moWw5ZyQU(Object object0) {
    }

    public static Boolean lambda$nkuxsIvghXD3SHFv3EyEnBjwWk0(Object object0) {
    }

    public static Boolean lambda$qxkow0D2SU74veYr6gje-DUCmUI(Object object0) {
    }

    public static Float lambda$zWYUAf5PFcInEx1tWQGOvHps2vM(Object object0) {
    }

    public static Float lambda$znngHrDB5bV4top4YAst7Oq_cDw(Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = null;
        }
    }
}

