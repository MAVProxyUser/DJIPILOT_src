package com.dji.industry.pilot.speaker;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class VoiceImportModule_ProvidePresenterFactory implements Factory {
    private final Provider csI;
    private final VoiceImportModule gnX;

    public VoiceImportModule_ProvidePresenterFactory(VoiceImportModule voiceImportModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VoiceImportModule voiceImportModule0, VoiceImportPresenter voiceImportPresenter0) {
        return (Presenter)Preconditions.checkNotNull(voiceImportModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(voiceImportPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static VoiceImportModule_ProvidePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VoiceImportModule voiceImportModule0, Provider provider0) {
    }

    public Presenter bDc() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

