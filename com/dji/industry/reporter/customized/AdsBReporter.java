package com.dji.industry.reporter.customized;

import com.dji.industry.reporter.internal.BaseReporter;
import com.dji.industry.reporter.observer.ConnectionPublisher;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicInteger;

public class AdsBReporter extends BaseReporter {
    private Disposable gQO;
    private AtomicInteger gQP;
    private AtomicInteger gQQ;
    private AtomicInteger gQR;
    private AtomicInteger gQS;

    private void O0(Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState[] arr_airSenseAirplaneState) throws Exception {
    }

    private void bQD() {
        if(this.cCd == null) {
            return;
        }
        CompositeDisposable compositeDisposable0 = this.cCd;
        Scheduler scheduler0 = Schedulers.ekO();
        -..Lambda.AdsBReporter.3VUK1OpMvJLhUwTGTbDMEP3S5Lo -$$Lambda$AdsBReporter$3VUK1OpMvJLhUwTGTbDMEP3S5Lo0 = new -..Lambda.AdsBReporter.3VUK1OpMvJLhUwTGTbDMEP3S5Lo(this);
        compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(ConnectionPublisher.getInstance().bRo().flatMap(-..Lambda.AdsBReporter.sEHlhL13Sz5zaXCacQXLx9P1Wxo.INSTANCE).flatMap(-..Lambda.AdsBReporter.gfInbqNOXxFqrTIjPrJsTFdgyro.INSTANCE).subscribeOn(scheduler0).subscribe(-$$Lambda$AdsBReporter$3VUK1OpMvJLhUwTGTbDMEP3S5Lo0));
    }

    private void bQE() throws Exception {
    }

    private static AirSenseAirplaneState[] cU(Object object0) throws Exception {
    }

    private static Boolean cV(Object object0) throws Exception {
    }

    private static ObservableSource do(Boolean boolean0) throws Exception {
    }

    private static ObservableSource dp(Boolean boolean0) throws Exception {
    }

    public static void lambda$3VUK1OpMvJLhUwTGTbDMEP3S5Lo(AdsBReporter adsBReporter0, AirSenseAirplaneState[] arr_airSenseAirplaneState) {
    }

    public static void lambda$V9BO1URzTMKAQ0TC2d3Wfj_p218(AdsBReporter adsBReporter0) {
    }

    public static AirSenseAirplaneState[] lambda$aYpyfkDVyisiH-7Psv5VjKO7ExQ(Object object0) {
    }

    public static Boolean lambda$eLdXEsVuxVE_uJaB7iHBJL0Oemk(Object object0) {
        return (Boolean)object0;
    }

    public static ObservableSource lambda$gfInbqNOXxFqrTIjPrJsTFdgyro(Boolean boolean0) {
    }

    public static void lambda$ipWlCLtM6P1qKBbokxEgNhK9Sf8(AdsBReporter adsBReporter0, Long long0) {
    }

    public static ObservableSource lambda$sEHlhL13Sz5zaXCacQXLx9P1Wxo(Boolean boolean0) {
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStart() {
        super.onStart();
        this.bQD();
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStop() {
    }
}

