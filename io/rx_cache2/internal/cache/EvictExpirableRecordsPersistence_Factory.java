package io.rx_cache2.internal.cache;

import dagger.internal.Factory;
import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import javax.inject.Provider;

public final class EvictExpirableRecordsPersistence_Factory implements Factory {
    private final Provider nsh;
    private final Provider nsi;
    private final Provider nsj;
    private final Provider nsk;

    public EvictExpirableRecordsPersistence_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static EvictExpirableRecordsPersistence_Factory Wwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public EvictExpirableRecordsPersistence emk() {
        return new EvictExpirableRecordsPersistence(((Memory)this.nsh.get()), ((Persistence)this.nsi.get()), ((Integer)this.nsj.get()), ((String)this.nsk.get()));
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

