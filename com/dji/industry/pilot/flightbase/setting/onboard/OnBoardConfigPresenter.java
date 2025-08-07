package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UserInteractor;
import com.dji.industry.pilot.domain.model.User;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class OnBoardConfigPresenter implements Presenter {
    private static final String TAG;
    FlightControllerDataRepository dBu;
    private CompositeDisposable dTP;
    private View eeS;
    FlightControllerInteractor eeT;
    SettingDataRepository eeU;
    UserInteractor eeV;
    SettingDataRepository eeW;
    RemoteControllerInteractor mRcInteractor;

    public OnBoardConfigPresenter(View onBoardConfigContract$View0) {
    }

    private void Llll(Boolean boolean0) throws Exception {
    }

    private void Ssssss(Boolean boolean0) throws Exception {
    }

    private void Uu(Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
        return this.eeU.OO000000000(user0.ZX());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0) {
    }

    private String Xxxx(List list0) throws Exception {
    }

    private static List Xxxxx(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable aHW() {
        return this.eeT.adX().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable aHX() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable aHY() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable aHZ() {
    }

    public Observable aId() {
    }

    private Observable adW() {
    }

    public Observable bf(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable fe(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable ff(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$Presenter
    public Observable fg(boolean z) {
    }

    public static void lambda$65dLPm1M9JyJ9seAHlIn18ayc1A(OnBoardConfigPresenter onBoardConfigPresenter0, Boolean boolean0) {
    }

    public static void lambda$D1zbxntFXmkbEgyzlPpQl-fwNHg(OnBoardConfigPresenter onBoardConfigPresenter0, Boolean boolean0) {
        onBoardConfigPresenter0.Llll(boolean0);
    }

    public static ObservableSource lambda$k2o51ME62EuDA8ppno5ke_q9DZc(OnBoardConfigPresenter onBoardConfigPresenter0, User user0) {
        return onBoardConfigPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwww(user0);
    }

    public static void lambda$nVUXou-ebAI_NrEPwp1Q0VVsFc8(OnBoardConfigPresenter onBoardConfigPresenter0, Boolean boolean0) {
    }

    public static String lambda$t8kneUJxCcX-IW9aGzpSj4bgUZk(OnBoardConfigPresenter onBoardConfigPresenter0, List list0) {
    }

    public static void lambda$xX9DI35ok4Dc0a5PeVCN2XHh5lE(OnBoardConfigPresenter onBoardConfigPresenter0, Boolean boolean0) {
    }

    public static List lambda$y7-e0IXDtY91OAihRkQpSzLMeFw(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

