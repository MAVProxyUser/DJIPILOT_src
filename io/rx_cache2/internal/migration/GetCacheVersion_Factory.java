package io.rx_cache2.internal.migration;

import dagger.internal.Factory;
import io.rx_cache2.internal.Persistence;
import javax.inject.Provider;

public final class GetCacheVersion_Factory implements Factory {
    private final Provider nsi;

    public GetCacheVersion_Factory(Provider provider0) {
    }

    public static GetCacheVersion_Factory Wwwwww(Provider provider0) {
        return new GetCacheVersion_Factory(provider0);
    }

    public static GetCacheVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Persistence persistence0) {
        return new GetCacheVersion(persistence0);
    }

    public GetCacheVersion emP() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

