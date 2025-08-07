package com.dji.industry.pilot.injection.modules;

import com.dji.diagnostic.DiagnosticManager;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AppModule_ProvideDiagnosticRepositoryFactory implements Factory {
    private final AppModule eNs;
    private final Provider eNv;

    public AppModule_ProvideDiagnosticRepositoryFactory(AppModule appModule0, Provider provider0) {
        this.eNs = appModule0;
        this.eNv = provider0;
    }

    public static AppModule_ProvideDiagnosticRepositoryFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, Provider provider0) {
    }

    public static DiagnosticRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0, DiagnosticManager diagnosticManager0) {
    }

    public DiagnosticRepository akh() {
        DiagnosticManager diagnosticManager0 = (DiagnosticManager)this.eNv.get();
        return AppModule_ProvideDiagnosticRepositoryFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eNs, diagnosticManager0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.akh();
    }
}

