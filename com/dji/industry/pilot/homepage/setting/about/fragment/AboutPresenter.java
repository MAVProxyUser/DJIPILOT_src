package com.dji.industry.pilot.homepage.setting.about.fragment;

import com.dji.industry.pilot.common.BaseConsumer;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.model.AppUpgrade;
import com.dji.industry.pilot.domain.model.UpgradeRequest;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.disposables.CompositeDisposable;

public class AboutPresenter implements Presenter {
    private static final String TAG;
    private CompositeDisposable cCd;
    UserRepository csM;
    UpgradeInteractor eFJ;
    View eKZ;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, AppUpgrade appUpgrade0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.about.fragment.AboutContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeRequest upgradeRequest0, boolean z) {

        class com.dji.industry.pilot.homepage.setting.about.fragment.AboutPresenter.1 extends BaseConsumer {
            final AboutPresenter eLa;

            com.dji.industry.pilot.homepage.setting.about.fragment.AboutPresenter.1() {
                AboutPresenter.this = aboutPresenter0;
            }

            @Override  // com.dji.industry.pilot.common.BaseConsumer
            public void accept(Object object0) throws Exception {
                this.accept(((Throwable)object0));
            }

            @Override  // com.dji.industry.pilot.common.BaseConsumer
            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public static void lambda$cea3Pi9X19eHuxljs2RYWPxjtcc(AboutPresenter aboutPresenter0, boolean z, AppUpgrade appUpgrade0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.cCd = new CompositeDisposable();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

