package io.rx_cache2.internal;

import dagger.Provides;
import io.rx_cache2.internal.encrypt.Encryptor;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Singleton;

public final class RxCacheModule {
    private final boolean nrQ;
    private final Integer nrS;
    private final String nrT;
    private final List nrU;
    private final File nrc;
    private final JolyglotGenerics nre;

    public RxCacheModule(File file0, Boolean boolean0, Integer integer0, String s, List list0, JolyglotGenerics jolyglotGenerics0) {
    }

    ProcessorProviders Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
    }

    Persistence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disk disk0) {
    }

    File elT() {
    }

    Boolean elU() {
    }

    Memory elV() {
    }

    Integer elW() {
    }

    Encryptor elX() {
    }

    String elY() {
    }

    @Provides
    @Singleton
    List elZ() {
        List list0 = this.nrU;
        return list0 == null ? new ArrayList() : list0;
    }

    JolyglotGenerics ema() {
    }
}

