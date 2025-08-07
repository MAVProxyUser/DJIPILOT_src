package com.dji.industry.pilot.injection.modules;

import com.dji.diagnostic.DiagnosticManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class AppModule_ProvideDiagnosticManagerFactory implements Factory {
    private final AppModule eNs;

    public AppModule_ProvideDiagnosticManagerFactory(AppModule appModule0) {
        this.eNs = appModule0;
    }

    public static DiagnosticManager Wwwwwwwwwwwwwwwww(AppModule appModule0) {
        return (DiagnosticManager)Preconditions.checkNotNull(appModule0.aWA(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AppModule_ProvideDiagnosticManagerFactory Wwwwwwwwwwwwwwwwww(AppModule appModule0) {
    }

    public DiagnosticManager aWG() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

