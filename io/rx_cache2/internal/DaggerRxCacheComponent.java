package io.rx_cache2.internal;

import io.rx_cache2.internal.cache.EvictExpiredRecordsPersistence;
import io.rx_cache2.internal.cache.EvictRecord_Factory;
import io.rx_cache2.internal.cache.GetDeepCopy;
import io.rx_cache2.internal.cache.RetrieveRecord_Factory;
import io.rx_cache2.internal.cache.SaveRecord_Factory;
import io.rx_cache2.internal.cache.TwoLayersCache;
import io.rx_cache2.internal.encrypt.FileEncryptor_Factory;
import io.rx_cache2.internal.migration.DoMigrations;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.util.List;
import javax.inject.Provider;

public final class DaggerRxCacheComponent implements RxCacheComponent {
    public static final class Builder {
        private RxCacheModule nqK;

        private Builder() {
        }

        Builder(io.rx_cache2.internal.DaggerRxCacheComponent.1 daggerRxCacheComponent$10) {
        }

        static RxCacheModule Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder daggerRxCacheComponent$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxCacheModule rxCacheModule0) {
        }

        public RxCacheComponent elC() {
        }
    }

    private RxCacheModule nqK;
    private Provider nqL;
    private Provider nqM;
    private Provider nqN;
    private FileEncryptor_Factory nqO;
    private Provider nqP;
    private Disk_Factory nqQ;
    private Provider nqR;
    private EvictRecord_Factory nqS;
    private Provider nqT;
    private RetrieveRecord_Factory nqU;
    private Provider nqV;
    private Provider nqW;
    private SaveRecord_Factory nqX;
    private Provider nqY;
    private Provider nqZ;
    private Provider nra;
    private Provider nrb;

    private DaggerRxCacheComponent(Builder daggerRxCacheComponent$Builder0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(daggerRxCacheComponent$Builder0);
    }

    DaggerRxCacheComponent(Builder daggerRxCacheComponent$Builder0, io.rx_cache2.internal.DaggerRxCacheComponent.1 daggerRxCacheComponent$10) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder daggerRxCacheComponent$Builder0) {
    }

    private ProcessorProvidersBehaviour elA() {
        return new ProcessorProvidersBehaviour(((TwoLayersCache)this.nqY.get()), ((Boolean)this.nqZ.get()), ((EvictExpiredRecordsPersistence)this.nra.get()), this.ely(), this.elz());
    }

    @Override  // io.rx_cache2.internal.RxCacheComponent
    public ProcessorProviders elB() {
    }

    public static Builder elx() {
    }

    private GetDeepCopy ely() {
        return new GetDeepCopy(((Memory)this.nqL.get()), ((Persistence)this.nqR.get()), ((JolyglotGenerics)this.nqP.get()));
    }

    private DoMigrations elz() {
        return new DoMigrations(((Persistence)this.nqR.get()), ((List)this.nrb.get()), ((String)this.nqT.get()));
    }

    class io.rx_cache2.internal.DaggerRxCacheComponent.1 {
    }

}

