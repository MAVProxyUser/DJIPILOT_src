package com.dji.industry.reporter;

import android.content.Context;
import com.dji.analytics.DJIA;
import com.dji.industry.reporter.customized.AdsBReporter;
import com.dji.industry.reporter.customized.CameraReporter;
import com.dji.industry.reporter.customized.FirmwareReporter;
import com.dji.industry.reporter.customized.FlightReporter;
import com.dji.industry.reporter.customized.ProductReporter;
import com.dji.industry.reporter.customized.UpgradeReporter;
import com.dji.industry.reporter.internal.BaseReporter;
import com.dji.industry.reporter.internal.Trace;
import com.dji.industry.reporter.model.PayloadInfo;
import com.dji.industry.reporter.observer.ConnectionPublisher;
import com.dji.industry.reporter.observer.KeyObserve;
import dji.log.DJILog;
import dji.log.DJILogUtils;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

public class Reporter {
    static class LazyHolder {
        private static final Reporter gPS;

        static {
        }

        static Reporter bQC() {
        }
    }

    static final class ReportNotSuccessException extends RuntimeException {
        public ReportNotSuccessException(String s) {
        }
    }

    static class RetryTryReport implements Function {
        private RetryTryReport() {
        }

        RetryTryReport(com.dji.industry.reporter.Reporter.1 reporter$10) {
        }

        private static ObservableSource Llllllllll(Integer integer0) throws Exception {
        }

        public Observable Wwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
        }

        private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
            if((throwable0 instanceof ReportNotSuccessException)) {
                return integer0;
            }
            DJILog.logWriteE("Reporter", DJILogUtils.exceptionToString(throwable0), "Reporter");
            return (int)0;
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public static ObservableSource lambda$kFnparrau4T7lNLIi9B1Cf0TdFo(Integer integer0) {
        }

        public static Integer lambda$lcYi39PHnHnSWo80FtZ9YUvicGY(Throwable throwable0, Integer integer0) {
            return RetryTryReport.Wwwwwwwwwwwwwwwwwwwwwwwwww(throwable0, integer0);
        }
    }

    private static final String TAG;
    private static final String cTK;
    private CompositeDisposable csJ;
    private String gPO;
    private PublishSubject gPP;
    private Interceptor gPQ;
    private List gPR;

    private Reporter() {
    }

    Reporter(com.dji.industry.reporter.Reporter.1 reporter$10) {
    }

    private static void Kkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private static Publisher Lllllllllll(Integer integer0) throws Exception {
    }

    private static ObservableSource Llllllllllll(Integer integer0) throws Exception {
    }

    private static ObservableSource Ooo(Integer integer0) throws Exception {
    }

    private static ObservableSource Oooo(Integer integer0) throws Exception {
    }

    private static Publisher Ooooo(Integer integer0) throws Exception {
    }

    private static ObservableSource Oooooo(Integer integer0) throws Exception {
    }

    private static ObservableSource Ooooooo(Integer integer0) throws Exception {
        return Observable.timer(((long)Math.pow(2.0, integer0.intValue())), TimeUnit.SECONDS);
    }

    private static PayloadInfo Oooooooo(Integer integer0) throws Exception {
    }

    public void Uuuuu(String s, String s1) {
    }

    public void Wwwwwwwwwww(String s, String s1, String s2) {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
        return observable0.zipWith(Observable.range(1, 3), -..Lambda.Reporter.IU47R_47SekWtfkjR4r3eqnCoM0.INSTANCE).flatMap(-..Lambda.Reporter.A_N-qJwjUIODaZrCOWg26OtxVvY.INSTANCE);
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
        return observable0.zipWith(Observable.range(1, 3), -..Lambda.Reporter.MfL4Hb3X-SEVcyYA39JZ-ssxQVI.INSTANCE).flatMap(-..Lambda.Reporter.XIvzUj-gZxg7f_KULl0ppgMrLPs.INSTANCE);
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
        return observable0.zipWith(Observable.range(1, 4), -..Lambda.Reporter.GT69MRTVRTgRnHirh9NJo6gjiJU.INSTANCE).flatMap(-..Lambda.Reporter.W3gHN0gzHEYp1ByOhy-qWwEY9Wk.INSTANCE);
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, Boolean boolean0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
        return integer0;
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, Boolean boolean0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0, boolean z) {
    }

    private static PayloadInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0, Object object0) throws Exception {
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0) throws Exception {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0) throws Exception {
        DJIA.addExtraData("device_payload1", payloadInfo0.bRk());
        DJIA.addExtraData("device_payload1_sign", payloadInfo0.bRl());
        DJIA.addExtraData("device_payload1_ver", payloadInfo0.bRm());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0, boolean z) {
    }

    private static PayloadInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0, Object object0) throws Exception {
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, Boolean boolean0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0) throws Exception {
        -..Lambda.Reporter.QmiGeA8SnJ82vZk7y6iVAbAbz80 -$$Lambda$Reporter$QmiGeA8SnJ82vZk7y6iVAbAbz800 = new -..Lambda.Reporter.QmiGeA8SnJ82vZk7y6iVAbAbz80(trace0);
        return ConnectionPublisher.getInstance().bRo().firstElement().ehB().flatMap(-$$Lambda$Reporter$QmiGeA8SnJ82vZk7y6iVAbAbz800);
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
        return integer0;
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0) throws Exception {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0) throws Exception {
    }

    private static PayloadInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0, PayloadInfo payloadInfo1, Object object0) throws Exception {
        payloadInfo0.mM(((String)object0));
        return payloadInfo1;
    }

    private PayloadInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0, Object object0) throws Exception {
        payloadInfo0.mL(this.in(((String)object0)));
        return payloadInfo0;
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, int v, Integer integer0) throws Exception {
        return ((int)integer0) == 0 ? Observable.just(trace0) : Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.Reporter.p4EmfpWK4xxq84LIlfCuEpsiciU(v)).ehB().onErrorReturnItem(Boolean.valueOf(true)).flatMap(new -..Lambda.Reporter.E8h7aBFa9Toes3w2mCy7Cp-XTp8(trace0)).retryWhen(-..Lambda.Reporter.krBEZL-r3MQAxgXS4ojIMkUyLw4.INSTANCE);
    }

    private static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, Boolean boolean0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Trace trace0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0) throws Exception {
    }

    private Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PayloadInfo payloadInfo0) throws Exception {
    }

    private Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0) throws Exception {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0, PayloadInfo payloadInfo1) throws Exception {
    }

    private Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Boolean boolean0) throws Exception {
        return boolean0 == null || !boolean0.booleanValue() ? Flowable.fv(Boolean.valueOf(false)).Wwwwwwwwwwwww(-..Lambda.Reporter.TpL7f6SYNWGVnrIkDwTee7TUrsY.INSTANCE) : KeyObserve.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0).ehz().Wwwwwwwwwwwww(new -..Lambda.Reporter.-z5MCGTAAa2ic2HQF8eKaE3v_-I(this)).Wwwwwww(-..Lambda.Reporter.mq5QbF9szBruPYaEQx3i3QN1LMw.INSTANCE);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Trace trace0, ObservableEmitter observableEmitter0) throws Exception {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(trace0.getEventId(), trace0.bRg(), trace0.bRh())) {
            ReportTestTool.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(trace0.getEventId(), trace0.bRg());
            return;
        }
        throw new ReportNotSuccessException(trace0.getEventId());
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfo payloadInfo0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0, boolean z, SingleEmitter singleEmitter0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2, boolean z) {
        this.gPO = s2;
        this.csJ = new CompositeDisposable();
        DJIA.Wwwwwwwwwwwwwwwwwwwwwwwwwww(context0, s, s1);
        if(z) {
            DJIA.G(false);
            DJIA.E(true);
            DJIA.F(true);
            ConnectionPublisher.getInstance().init();
            this.bQw();
            this.bQz();
            this.bQA();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interceptor interceptor0) {
        this.gPQ = interceptor0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0, boolean z, boolean z1) {
    }

    private void bQA() {
        this.gPR = new ArrayList();
        this.gPR.add(new FlightReporter());
        this.gPR.add(new ProductReporter());
        this.gPR.add(new FirmwareReporter());
        this.gPR.add(new CameraReporter());
        this.gPR.add(new AdsBReporter());
        this.gPR.add(new UpgradeReporter());
        for(Object object0: this.gPR) {
            ((BaseReporter)object0).onStart();
        }
    }

    private void bQB() {
    }

    private void bQw() {
    }

    private Function bQx() {
    }

    private Function bQy() {
    }

    private void bQz() {
    }

    private static void cP(Object object0) throws Exception {
    }

    private static void cQ(Object object0) throws Exception {
    }

    private static void cR(Object object0) throws Exception {
    }

    private static void cS(Object object0) throws Exception {
    }

    private Boolean cT(Object object0) throws Exception {
    }

    public void destroy() {
    }

    private static Boolean dl(Boolean boolean0) throws Exception {
    }

    private static Boolean dm(Boolean boolean0) throws Exception {
    }

    private static Boolean dn(Boolean boolean0) throws Exception {
    }

    public void fN(String s) {
    }

    public static Reporter getInstance() {
    }

    private String in(String s) {
    }

    public static Boolean lambda$-z5MCGTAAa2ic2HQF8eKaE3v_-I(Reporter reporter0, Object object0) {
    }

    public static Publisher lambda$0onSlX2Whs0c3wbY9JNow7k2b_M(Reporter reporter0, int v, PayloadInfo payloadInfo0) {
    }

    public static Observable lambda$2LyHXG06aJinKPLA5utQ48dmtxQ(Trace trace0, int v, Integer integer0) {
    }

    public static void lambda$2_nqa9kdRwClYvu_di92COOcDxc(Reporter reporter0, String s, HashMap hashMap0, boolean z, SingleEmitter singleEmitter0) {
    }

    public static Publisher lambda$3g24G53oN39-iQC5-sQbAdt2YW0(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0, PayloadInfo payloadInfo1) {
    }

    public static void lambda$4-Hq-KbvY9NifDswrerGZ4s2Mlw(PayloadInfo payloadInfo0) {
    }

    public static ObservableSource lambda$8GQp2Rkf5ATrld1QlrIgsGGXXRU(Observable observable0) {
    }

    public static ObservableSource lambda$A_N-qJwjUIODaZrCOWg26OtxVvY(Integer integer0) {
    }

    public static Integer lambda$AztgilWOIwm45nmB-Qel-mJuCtQ(Throwable throwable0, Integer integer0) {
    }

    public static ObservableSource lambda$BUH85eWIl9LeH5A8lhZ3uHKU5tI(Trace trace0) {
    }

    public static PayloadInfo lambda$BcXbOLDSeLvxiO5B2ANNwqsWVBk(PayloadInfo payloadInfo0, Object object0) {
    }

    public static void lambda$D97_ecIFvJn95IaOCW0lBI4po64(Object object0) {
    }

    public static Observable lambda$E8h7aBFa9Toes3w2mCy7Cp-XTp8(Trace trace0, Boolean boolean0) {
    }

    public static Publisher lambda$FEjtJd00ZTT4cR-jh47F6Av6Tpo(Reporter reporter0, DJISDKCacheKey dJISDKCacheKey0, Boolean boolean0) {
    }

    public static Boolean lambda$FoAmo0FCtLFW6EiJpsZsRnnGueg(Boolean boolean0) {
    }

    public static Publisher lambda$GHxM0y7mtitE_-Rg0sr0R3ARxDY(Reporter reporter0, DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0) {
    }

    public static ObservableSource lambda$GJA1MXqSpbl0gBRvzuEfQvg8xhY(Reporter reporter0, Trace trace0) {
    }

    public static Integer lambda$GT69MRTVRTgRnHirh9NJo6gjiJU(Throwable throwable0, Integer integer0) {
    }

    public static PayloadInfo lambda$HHCGEgbwyMx9OicPcml5f2T0MXw(PayloadInfo payloadInfo0, Object object0) {
    }

    public static Integer lambda$IU47R_47SekWtfkjR4r3eqnCoM0(Throwable throwable0, Integer integer0) {
    }

    public static void lambda$JeW1DrmwwHju67rJkJY4QefJye0(Reporter reporter0, Trace trace0, ObservableEmitter observableEmitter0) {
    }

    public static PayloadInfo lambda$Lpg30O3CeV9bs1IPbdTxjN_YhPM(Reporter reporter0, PayloadInfo payloadInfo0, Object object0) {
        return reporter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadInfo0, object0);
    }

    public static void lambda$MUuMefBApSW58h5yEPr1ZlBUfB4(SingleEmitter singleEmitter0) {
    }

    public static Integer lambda$MfL4Hb3X-SEVcyYA39JZ-ssxQVI(Throwable throwable0, Integer integer0) {
    }

    public static Boolean lambda$P41nL5odBsbKv79p7aVMEnjOanE(Boolean boolean0) {
    }

    public static void lambda$PUKEAK2mTKsdwNHJ5jdNGVOt2pM(Object object0) {
    }

    public static Observable lambda$QmiGeA8SnJ82vZk7y6iVAbAbz80(Trace trace0, Boolean boolean0) {
    }

    public static Observable lambda$RY551vO7shkc5wklu5wgfpQMctE(Trace trace0, Boolean boolean0) {
    }

    public static Boolean lambda$TpL7f6SYNWGVnrIkDwTee7TUrsY(Boolean boolean0) {
    }

    public static Publisher lambda$UZE4DlI8PcS_zN1qGhydsIhtzwM(Integer integer0) {
    }

    public static void lambda$UxF_UgXlMabWcNdMSmyUyOb2xn8(Object object0) {
    }

    public static ObservableSource lambda$W3gHN0gzHEYp1ByOhy-qWwEY9Wk(Integer integer0) {
        return Reporter.Oooo(integer0);
    }

    public static ObservableSource lambda$Wuba1FrHpdoLQDHEdp_Rx6s6wF8(Integer integer0) {
    }

    public static ObservableSource lambda$XIvzUj-gZxg7f_KULl0ppgMrLPs(Integer integer0) {
    }

    public static void lambda$ZUsxOaqv3bgqMfYq7rGd4AQSPVY(PayloadInfo payloadInfo0) {
    }

    public static void lambda$Zu5ocV77mhlZAdamo3dB9WM0bAU(Object object0) {
    }

    public static Integer lambda$aUl17FdhZ1nDvMsvlL06OPwfD-4(Throwable throwable0, Integer integer0) {
    }

    public static Publisher lambda$cOgVsb4XgQK1ZhniSf1MUoljPJU(Integer integer0) {
    }

    public static ObservableSource lambda$civR9Dl3CiUNpUjXySGBzGqg1nQ(Observable observable0) {
        return Reporter.Wwwwwwwwwwwwwwwwwwwwwwwwww(observable0);
    }

    public static ObservableSource lambda$eO3oDsAb4QxkM-uZr35AO53t8kA(int v, Trace trace0) {
    }

    public static Integer lambda$fSJnKzmkUC9Ad__MorvQlcAj3X0(Throwable throwable0, Integer integer0) {
    }

    public static Observable lambda$hdcRpEebimXwttkcs2SuOKCyfOI(Trace trace0, Boolean boolean0) {
    }

    public static Publisher lambda$iny3dP9_pXQtORyuNiOTKaC1dVs(Flowable flowable0) {
    }

    public static ObservableSource lambda$krBEZL-r3MQAxgXS4ojIMkUyLw4(Observable observable0) {
    }

    public static Publisher lambda$mq5QbF9szBruPYaEQx3i3QN1LMw(Flowable flowable0) {
    }

    public static void lambda$oMcP2qXFj7k_LdalnuYkUghn0IU(PayloadInfo payloadInfo0) {
        Reporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadInfo0);
    }

    public static void lambda$p4EmfpWK4xxq84LIlfCuEpsiciU(int v, SingleEmitter singleEmitter0) {
    }

    public static PayloadInfo lambda$pmBIx843GT5D2y4lafSuwtfb91Y(Integer integer0) {
    }

    public static PayloadInfo lambda$ty8Cxrv0luZm8vcy-RPERaDydJ8(PayloadInfo payloadInfo0, PayloadInfo payloadInfo1, Object object0) {
        return Reporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadInfo0, payloadInfo1, object0);
    }

    public static ObservableSource lambda$vSdzk6Pszoj86YdTP38CTF67diU(Integer integer0) {
    }

    public static Integer lambda$wKA-2Db2b1KJVWfLJmuVOzF3QTM(Throwable throwable0, Integer integer0) {
    }

    public static Publisher lambda$wiaKLmhNgipaDV-jTlSvww6-9ic(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0) {
    }

    public static ObservableSource lambda$wsySVTB7DMNXZ5ewSbCpWdfqR4E(Observable observable0) {
    }

    public static Publisher lambda$zM_7JqR8PBEylNCPRhqisx2s__M(DJISDKCacheKey dJISDKCacheKey0, PayloadInfo payloadInfo0) {
    }

    public static ObservableSource lambda$zlNle0qB22Kw0AqHlZqUFuEX4qk(Observable observable0) {
    }

    public void setDebug(boolean z) {
    }

    private Function xR(int v) {
    }

    private Flowable xS(int v) {
        -..Lambda.Reporter.0onSlX2Whs0c3wbY9JNow7k2b_M -$$Lambda$Reporter$0onSlX2Whs0c3wbY9JNow7k2b_M0 = new -..Lambda.Reporter.0onSlX2Whs0c3wbY9JNow7k2b_M(this, v);
        return ConnectionPublisher.getInstance().ya(v).map(-..Lambda.Reporter.pmBIx843GT5D2y4lafSuwtfb91Y.INSTANCE).toFlowable(BackpressureStrategy.LATEST).Wwwwwwwwwwwwwwwwww(-$$Lambda$Reporter$0onSlX2Whs0c3wbY9JNow7k2b_M0);
    }

    class com.dji.industry.reporter.Reporter.1 {
    }

}

