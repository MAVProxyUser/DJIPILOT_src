package com.dji.industry.pilot.flightbase.setting.onboard;

import android.content.Context;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.Constant;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UserInteractor;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class OnBoardLocalConfigPresenter implements Presenter {
    FlightControllerDataRepository dBu;
    private Disposable disposable;
    FlightControllerInteractor eeT;
    SettingDataRepository eeU;
    UserInteractor eeV;
    private View efc;
    RemoteControllerDataRepository efd;
    private Context mContext;

    public OnBoardLocalConfigPresenter(View onBoardLocalConfigContract$View0, Context context0) {
    }

    private static void IIllllll(Throwable throwable0) throws Exception {
    }

    private void IIlllllll(Throwable throwable0) throws Exception {
    }

    private void IIllllllll(Throwable throwable0) throws Exception {
        LogUtil.e(this.getClass().getName(), "setOnBoardIO error: " + throwable0.getMessage());
    }

    private void IIlllllllll(Throwable throwable0) throws Exception {
        LogUtil.d(this.getClass().getName(), "initOnBoardIO error: " + throwable0.getMessage());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$Presenter
    public Observable Kkk(Long long0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
        return user0 == null ? Observable.error(new UnavailableException("user is null")) : this.Kkk(Long.valueOf(user0.ZX()));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0).delay(500L, TimeUnit.MILLISECONDS);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0) {
        Boolean boolean0 = Boolean.valueOf(false);
        if(iOConfigOnBoard0 == null) {
            return Observable.just(boolean0);
        }
        List list0 = iOConfigOnBoard0.Ww();
        return list0 == null || list0.size() <= 0 || list0.size() != Constant.cwb.length && (!ProductTypeUtils.Kkkk(GlobalParamsManager.getInstance().bNK()) || list0.size() != Constant.cwc.length) ? Observable.just(boolean0) : Observable.fromIterable(list0).flatMap(new -..Lambda.P2-pwB_HipceBCvY4Qd39lS7b1E(this));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Throwable throwable0) throws Exception {
        LogUtil.d(this.getClass().getName(), "setOnBoardIO error: " + throwable0.getMessage() + "," + "IOStatesOnBoard{ id:\'0\',configId:\'0\',index:\',0\',initiated:\'false\',ioMode:\'is null\',gpIOWorkModeOnBoard:\'is null\',frequencyOfPWM:\'0\',dutyRatioOfPWM:\'0\',isInHighElectricLevel:\'false\',isOpposeOfPWM:\'false\',isSelfDefDutyRangeOfPWM:\'false\',dutyMinOfPWM:\'0\',dutyMaxOfPWM:\'1000\',buttonID:\'is null\',functionID:\'is null\'}");
    }

    private static List Xx(List list0) throws Exception {
    }

    private void Xxxxxxxxxx(Boolean boolean0) throws Exception {
    }

    private void Xxxxxxxxxxx(Boolean boolean0) throws Exception {
    }

    private void Zzzzzzzzzzz(List list0) throws Exception {
    }

    private Observable aIi() {
    }

    public boolean aIj() {
    }

    public static ObservableSource lambda$-TXItz4c0UJCfgzFFq_tIhJhLPk(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) {
        return onBoardLocalConfigPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0, boolean0);
    }

    public static List lambda$45B7ahhAVxhXmVwsnh3WMv2s_Kw(List list0) {
    }

    public static void lambda$7r0GaNZidcAsUM5mhTZ8M7IbC98(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Throwable throwable0) {
    }

    public static void lambda$82dvOf4n6b6EPlqE7utrXxjOduQ(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Boolean boolean0) {
    }

    public static void lambda$Iwf3UxJW3LH8pB9lI4nXkL6GwIo(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, List list0) {
    }

    public static void lambda$UWz7POrYwUvZ2VhGea8qO5m-I9I(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Boolean boolean0) {
    }

    public static ObservableSource lambda$ZG5yqjpngLqYIZbrThy0iVH-W8g(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) {
        return onBoardLocalConfigPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0, boolean0);
    }

    public static void lambda$cdudSKjtE8XQTnBP4cMTcZ5_Aro(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, IOStatesOnBoard iOStatesOnBoard0, Throwable throwable0) {
    }

    public static ObservableSource lambda$j7Ia90665pf_lL2wdbuVvBwiywg(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, User user0) {
    }

    public static void lambda$mjLQ-oQL4jag4eK8hdBdgZ4cgrc(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Boolean boolean0, Boolean boolean1) {
        onBoardLocalConfigPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, boolean1);
    }

    public static void lambda$p4PjygnXhIVPt4vJaKTnHP_emsU(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Throwable throwable0) {
        onBoardLocalConfigPresenter0.IIlllllllll(throwable0);
    }

    public static void lambda$q3nmroaC1-JG71abbGw92CoRE4I(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Throwable throwable0) {
    }

    public static void lambda$tpewoxTkr_JqFVPpc4VIT1ruBpo(OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0, Boolean boolean0, Boolean boolean1) {
        onBoardLocalConfigPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, boolean1);
    }

    public static void lambda$wkFT0zMhcedf8pc51NuLbqnPLWY(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

