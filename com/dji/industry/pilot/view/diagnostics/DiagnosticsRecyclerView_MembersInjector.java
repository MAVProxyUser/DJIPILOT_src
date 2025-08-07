package com.dji.industry.pilot.view.diagnostics;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class DiagnosticsRecyclerView_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider dcF;

    public DiagnosticsRecyclerView_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsRecyclerView diagnosticsRecyclerView0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsRecyclerView diagnosticsRecyclerView0, DiagnosticRepository diagnosticRepository0) {
        diagnosticsRecyclerView0.dct = diagnosticRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsRecyclerView diagnosticsRecyclerView0, AircraftInteractor aircraftInteractor0) {
    }
}

