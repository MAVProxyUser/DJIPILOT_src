package com.dji.industry.pilot.homepage.setting;

import com.dji.industry.pilot.common.ErrorConsumer;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class HomeSettingPresenter implements Presenter {
    private CompositeDisposable cCd;
    UserRepository csM;
    FlightControllerInteractor eKG;
    View eKH;

    private void Wwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
    }

    private void aSo() {
        if(!this.csM.isLogin()) {
            this.eKH.aRG();
            return;
        }
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.csM.ahw().Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HomeSettingPresenter.VceCfb61LuY8jBI3RpBSlzYOCnM(this), new ErrorConsumer()));
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingContract$Presenter
    public Single aTM() {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingContract$Presenter
    public void aTN() {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingContract$Presenter
    public boolean acg() {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.HomeSettingContract$Presenter
    public boolean aeM() {
    }

    public static void lambda$VceCfb61LuY8jBI3RpBSlzYOCnM(HomeSettingPresenter homeSettingPresenter0, User user0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

