package io.rx_cache2.internal;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.rx_cache2.ConfigProvider;
import io.rx_cache2.EvictDynamicKey;
import io.rx_cache2.EvictDynamicKeyGroup;
import io.rx_cache2.Reply;
import io.rx_cache2.internal.cache.EvictExpiredRecordsPersistence;
import io.rx_cache2.internal.cache.GetDeepCopy;
import io.rx_cache2.internal.cache.TwoLayersCache;
import io.rx_cache2.internal.migration.DoMigrations;
import java.util.concurrent.Callable;

public final class ProcessorProvidersBehaviour implements ProcessorProviders {
    private final TwoLayersCache nrs;
    private final Boolean nrt;
    private final GetDeepCopy nru;
    private final Observable nrv;
    private volatile Boolean nrw;

    public ProcessorProvidersBehaviour(TwoLayersCache twoLayersCache0, Boolean boolean0, EvictExpiredRecordsPersistence evictExpiredRecordsPersistence0, GetDeepCopy getDeepCopy0, DoMigrations doMigrations0) {
    }

    static TwoLayersCache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfigProvider configProvider0) {
        if(!configProvider0.elo().elu()) {
            return;
        }
        if((configProvider0.elo() instanceof EvictDynamicKeyGroup)) {
            this.nrs.Kk(configProvider0.eli(), configProvider0.elj().toString(), configProvider0.elk().toString());
            return;
        }
        if((configProvider0.elo() instanceof EvictDynamicKey)) {
            this.nrs.ad(configProvider0.eli(), configProvider0.elj().toString());
            return;
        }
        this.nrs.CJ(configProvider0.eli());
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
    }

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfigProvider configProvider0) {

        class io.rx_cache2.internal.ProcessorProvidersBehaviour.4 implements Function {
            final ProcessorProvidersBehaviour nry;
            final ConfigProvider nrz;

            io.rx_cache2.internal.ProcessorProvidersBehaviour.4(ProcessorProvidersBehaviour processorProvidersBehaviour0, ConfigProvider configProvider0) {
            }

            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reply reply0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Reply)object0));
            }
        }

    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfigProvider configProvider0, Record record0) {

        class io.rx_cache2.internal.ProcessorProvidersBehaviour.5 implements Function {
            final Record nrB;
            final ProcessorProvidersBehaviour nry;
            final ConfigProvider nrz;

            io.rx_cache2.internal.ProcessorProvidersBehaviour.5(ProcessorProvidersBehaviour processorProvidersBehaviour0, ConfigProvider configProvider0, Record record0) {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class io.rx_cache2.internal.ProcessorProvidersBehaviour.6 implements Function {
            final Record nrB;
            final ProcessorProvidersBehaviour nry;
            final ConfigProvider nrz;

            io.rx_cache2.internal.ProcessorProvidersBehaviour.6(ProcessorProvidersBehaviour processorProvidersBehaviour0, ConfigProvider configProvider0, Record record0) {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.fZ(object0);
            }

            public Reply fZ(Object object0) throws Exception {
            }
        }

    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoMigrations doMigrations0, EvictExpiredRecordsPersistence evictExpiredRecordsPersistence0) {

        class io.rx_cache2.internal.ProcessorProvidersBehaviour.1 implements Function {
            final EvictExpiredRecordsPersistence nrx;
            final ProcessorProvidersBehaviour nry;

            io.rx_cache2.internal.ProcessorProvidersBehaviour.1(ProcessorProvidersBehaviour processorProvidersBehaviour0, EvictExpiredRecordsPersistence evictExpiredRecordsPersistence0) {
            }

            public ObservableSource Kkkkkk(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class io.rx_cache2.internal.ProcessorProvidersBehaviour.2 implements Consumer {
            final ProcessorProvidersBehaviour nry;

            io.rx_cache2.internal.ProcessorProvidersBehaviour.2(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0, Boolean boolean0) {
        processorProvidersBehaviour0.nrw = boolean0;
        return boolean0;
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfigProvider configProvider0, Reply reply0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0, ConfigProvider configProvider0, Reply reply0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProcessorProvidersBehaviour processorProvidersBehaviour0, ConfigProvider configProvider0) {
    }

    @Override  // io.rx_cache2.internal.ProcessorProviders
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfigProvider configProvider0) {
        return Observable.defer(new Callable(configProvider0) {
            final ProcessorProvidersBehaviour nry;
            final ConfigProvider nrz;

            @Override
            public Object call() throws Exception {
                return this.elH();
            }

            public ObservableSource elH() throws Exception {

                class io.rx_cache2.internal.ProcessorProvidersBehaviour.3.1 implements Function {
                    final io.rx_cache2.internal.ProcessorProvidersBehaviour.3 nrA;

                    io.rx_cache2.internal.ProcessorProvidersBehaviour.3.1(io.rx_cache2.internal.ProcessorProvidersBehaviour.3 processorProvidersBehaviour$30) {
                    }

                    public ObservableSource Kkkkkk(Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                    }
                }

            }
        });
    }

    @Override  // io.rx_cache2.internal.ProcessorProviders
    public Observable elG() {

        class io.rx_cache2.internal.ProcessorProvidersBehaviour.7 implements Callable {
            final ProcessorProvidersBehaviour nry;

            io.rx_cache2.internal.ProcessorProvidersBehaviour.7(ProcessorProvidersBehaviour processorProvidersBehaviour0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public ObservableSource elH() throws Exception {
            }
        }

    }
}

