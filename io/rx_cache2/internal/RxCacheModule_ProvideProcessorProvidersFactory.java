package io.rx_cache2.internal;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class RxCacheModule_ProvideProcessorProvidersFactory implements Factory {
    private final RxCacheModule nrV;
    private final Provider nrX;

    public RxCacheModule_ProvideProcessorProvidersFactory(RxCacheModule rxCacheModule0, Provider provider0) {
    }

    public static RxCacheModule_ProvideProcessorProvidersFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxCacheModule rxCacheModule0, Provider provider0) {
    }

    public static ProcessorProviders Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxCacheModule rxCacheModule0, ProcessorProvidersBehaviour processorProvidersBehaviour0) {
        return (ProcessorProviders)Preconditions.checkNotNull(rxCacheModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(processorProvidersBehaviour0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public ProcessorProviders emh() {
        ProcessorProvidersBehaviour processorProvidersBehaviour0 = (ProcessorProvidersBehaviour)this.nrX.get();
        return (ProcessorProviders)Preconditions.checkNotNull(this.nrV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(processorProvidersBehaviour0), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

