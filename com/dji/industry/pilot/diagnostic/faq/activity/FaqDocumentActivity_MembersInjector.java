package com.dji.industry.pilot.diagnostic.faq.activity;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.Presenter;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FaqDocumentActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public FaqDocumentActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((RemoteControllerInteractor)this.csw.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((AircraftInteractor)this.csx.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((DataLockerRepository)this.csy.get()));
        FaqDocumentActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0, Presenter faqDocContract$Presenter0) {
    }
}

