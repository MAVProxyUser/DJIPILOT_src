package io.rx_cache2.internal.cache;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import javax.inject.Inject;

public final class EvictExpirableRecordsPersistence extends Action {
    private boolean isEncrypted;
    private final Integer nrS;
    private final String nrT;
    private static final float nsc;
    public static final float nsd;
    private final Observable nse;
    private boolean nsf;

    @Inject
    public EvictExpirableRecordsPersistence(Memory memory0, Persistence persistence0, Integer integer0, String s) {
        super(memory0, persistence0);
        this.nrS = integer0;
        this.nrT = s;
        this.nsf = true;
        this.nse = this.emj();
    }

    private boolean Kkkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    private boolean WN(int v) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EvictExpirableRecordsPersistence evictExpirableRecordsPersistence0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EvictExpirableRecordsPersistence evictExpirableRecordsPersistence0) {
        return evictExpirableRecordsPersistence0.isEncrypted;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EvictExpirableRecordsPersistence evictExpirableRecordsPersistence0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EvictExpirableRecordsPersistence evictExpirableRecordsPersistence0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EvictExpirableRecordsPersistence evictExpirableRecordsPersistence0, int v, float f) {
        return evictExpirableRecordsPersistence0.Kkkkkkkkkkkkkkkkkkkk(v, f);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EvictExpirableRecordsPersistence evictExpirableRecordsPersistence0, boolean z) {
        evictExpirableRecordsPersistence0.nsf = z;
        return z;
    }

    private Observable emj() {
        return Observable.create(new ObservableOnSubscribe() {
            final EvictExpirableRecordsPersistence nsg;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL()).observeOn(Schedulers.ekL()).doOnError(new Consumer() {
            final EvictExpirableRecordsPersistence nsg;

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }).share();
    }

    Observable xf(boolean z) {
    }
}

