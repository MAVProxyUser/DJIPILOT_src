package com.dji.industry.pilot.flightbase.setting.perception;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.reporter.Reporter;
import dji.keysdk.FlightControllerKey;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class PerceptionMenuPresenter implements Presenter {
    private CameraIndex duJ;
    CameraInteractor dzs;
    PerceptionInteractor edQ;
    KeyManagerDataRepository edR;
    private View ehI;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    public PerceptionMenuPresenter(View perceptionMenuContract$View0) {
    }

    private static Boolean IIl(Throwable throwable0) throws Exception {
    }

    private static Boolean IIll(Throwable throwable0) throws Exception {
        return Boolean.valueOf(false);
    }

    private void Llll(Boolean boolean0) throws Exception {
    }

    private static void Ss(String s, String s1) throws Exception {
        Reporter.getInstance().Wwwwwwwwwww(s, "edit_result", s1);
    }

    private ObservableTransformer Sssss(String s, String s1) {
    }

    private void Ssssss(Boolean boolean0) throws Exception {
        this.ehI.fs(boolean0.booleanValue());
    }

    private void Uu(Boolean boolean0) throws Exception {
    }

    private void Uuuuuuuuuuuu(Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Observable observable0) {
    }

    private void Xxx(Boolean boolean0) throws Exception {
    }

    private void Xxxx(Boolean boolean0) throws Exception {
        this.ehI.ft(boolean0.booleanValue());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable aHj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable aIN() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable aIO() {
    }

    private Single aIT() {
    }

    private static Boolean aO(Object object0) throws Exception {
    }

    private static Boolean aP(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable afU() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable afW() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable afX() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable afY() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable aga() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable agc() {
        return this.edQ.agc().onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable bA(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable bB(boolean z) {
        Observable observable0 = this.edQ.bB(z).onErrorReturnItem(Boolean.valueOf(false));
        return z ? observable0.compose(this.Sssss("DPilot_droneset_upward_obstacle", String.valueOf(2))) : observable0.compose(this.Sssss("DPilot_droneset_upward_obstacle", String.valueOf(1)));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable bw(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable bx(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable by(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable bz(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable eR(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable fq(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$Presenter
    public Observable fr(boolean z) {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("IsUserAvoidEnable");
        Observable observable0 = this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0, Boolean.valueOf(z)).onErrorReturnItem(Boolean.valueOf(false));
        return z ? observable0.compose(this.Sssss("DPilot_droneset_perception_forward", "2")) : observable0.compose(this.Sssss("DPilot_droneset_perception_forward", "1"));
    }

    public static void lambda$580KhCZ4ec5k0WA1oSiL3l4fYjQ(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$A4fanoxCjvxitkzKMllQdtYerwk(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$HXrFc2-_I2DZxMDC4nR95MSNZYo(SingleEmitter singleEmitter0) {
    }

    public static ObservableSource lambda$I9mcGqUYSQkawUY9CXoXqEhC6Gs(String s, String s1, Observable observable0) {
    }

    public static void lambda$Iti6ifB2OBsF15QgWHr_UzW2sv4(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$Wvhbnm3LcBrxQFOgeDDlF3uW-4U(Throwable throwable0) {
    }

    public static void lambda$byr0M1gh-pM_Wah5YdcrnvzbCJc(String s, String s1) {
        PerceptionMenuPresenter.Ss(s, s1);
    }

    public static void lambda$hyuCPm-HB5l8VTfDy6t8ZkFjn3w(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
        perceptionMenuPresenter0.Xxxx(boolean0);
    }

    public static void lambda$i2wrKvy2hTirH0wjY968N5C_t2w(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
        perceptionMenuPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean0);
    }

    public static void lambda$jHxWAqnF5l9kOqSmJN8TEOAFTrU(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
        perceptionMenuPresenter0.Uu(boolean0);
    }

    public static Boolean lambda$mGkqk8QqCfq6f4DhCocfSSZjuUk(Object object0) {
    }

    public static Boolean lambda$nCJS5rAH76XOg94OnRxPSqM-XDQ(Object object0) {
    }

    public static Boolean lambda$oWgOm-Fu8dQRL3q3B0B3O70mjHU(Throwable throwable0) {
    }

    public static void lambda$pWXLqpCpZS6HfdGUJw_DOKRYUic(PerceptionMenuPresenter perceptionMenuPresenter0, Boolean boolean0) {
        perceptionMenuPresenter0.Uuuuuuuuuuuu(boolean0);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

