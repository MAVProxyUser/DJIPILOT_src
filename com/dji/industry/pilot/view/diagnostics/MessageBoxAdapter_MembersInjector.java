package com.dji.industry.pilot.view.diagnostics;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MessageBoxAdapter_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider dcF;

    public MessageBoxAdapter_MembersInjector(Provider provider0, Provider provider1) {
        this.dcF = provider0;
        this.csx = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxAdapter messageBoxAdapter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxAdapter messageBoxAdapter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxAdapter messageBoxAdapter0, AircraftInteractor aircraftInteractor0) {
    }
}

