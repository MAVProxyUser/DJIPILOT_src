package com.dji.industry.pilot.diagnostic.hms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.collection.LruCache;
import com.dji.diagnostic.faq.model.HMSModel;
import com.dji.diagnostic.log.manager.model.LogHistory;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.data.repository.HealthManagerRepository;
import com.dji.industry.pilot.diagnostic.hms.model.HMSDiagnostics;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModelCloneable;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.event.HMSDiagnosticsInjectEvent;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dji.log.DJILog;
import dji.log.DJILogUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class HealthManagerService {
    static final class Holder {
        private static final HealthManagerService dcC;

        static {
            Holder.dcC = new HealthManagerService(null);
        }

        static HealthManagerService akT() {
        }
    }

    private static final String TAG;
    private static final LruCache dcq;
    HealthManagerRepository dcr;
    FlightControllerRepository dcs;
    DiagnosticRepository dct;
    private final AtomicBoolean dcu;
    private final BehaviorSubject dcv;
    protected final Comparator dcw;
    private final Comparator dcx;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    private HealthManagerService() {
    }

    HealthManagerService(com.dji.industry.pilot.diagnostic.hms.HealthManagerService.1 healthManagerService$10) {
    }

    private static HMSModel Kkkkkkkkkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    private static ObservableSource O0(List list0) throws Exception {
    }

    private List O00(List list0) throws Exception {
    }

    private static List O000(List list0) throws Exception {
    }

    private List O0000(List list0) throws Exception {
        List list1 = new ArrayList();
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                list1.add(HMSDiagnostics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogHistory)object0)));
            }
        }
        Collections.sort(list1, this.dcx);
        return list1;
    }

    private static List OO000000000(List list0) throws Exception {
    }

    private static Observable Ssss(Context context0) {
    }

    private static List Wwwwwwwwww(Throwable throwable0) throws Exception {
        DJILog.logWriteE("HealthManagerSystem", DJILogUtils.exceptionToString(throwable0), "HealthManagerSystem");
        return new ArrayList();
    }

    public static Observable Wwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    public static Observable Wwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) throws Exception {
        if(!list0.isEmpty()) {
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(((HMSDiagnostics)object0).NF().startsWith(s.toLowerCase())) {
                    continue;
                }
                iterator0.remove();
            }
        }
        return true;
    }

    public static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        if(this.mCompositeDisposable == null || (this.mCompositeDisposable.isDisposed())) {
            this.mCompositeDisposable = new CompositeDisposable();
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List list0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ObservableEmitter observableEmitter0) throws Exception {
        com.dji.industry.pilot.diagnostic.hms.HealthManagerService.4 healthManagerService$40 = new BroadcastReceiver(observableEmitter0) {
            final ObservableEmitter dcB;

            @Override  // android.content.BroadcastReceiver
            public void onReceive(Context context0, Intent intent0) {
                if(!this.dcB.isDisposed()) {
                    this.dcB.onNext(Boolean.valueOf(true));
                }
            }
        };
        observableEmitter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HealthManagerService.1piq-Nhh7ZKROKyv00gOTw4lZxw(context0, healthManagerService$40));
        context0.registerReceiver(healthManagerService$40, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List list0) throws Exception {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0, HMSDiagnostics hMSDiagnostics1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0, HMSDiagnostics hMSDiagnostics1) {
    }

    private static HmsModelCloneable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModelCloneable hmsModelCloneable0, Context context0, Throwable throwable0) throws Exception {
        DJILog.logWriteE("HealthManagerSystem", DJILogUtils.exceptionToString(throwable0), "HealthManagerSystem");
        hmsModelCloneable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HealthManagerService.Kkkkkkkkkkkkkkkkkkkkkkk(context0, hmsModelCloneable0.NF()));
        return hmsModelCloneable0;
    }

    private static HmsModelCloneable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModelCloneable hmsModelCloneable0, HMSModel hMSModel0) throws Exception {
    }

    public static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0, boolean z) {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, HmsModelCloneable hmsModelCloneable0) throws Exception {
        if((hmsModelCloneable0.alp()) && !TextUtils.equals(hmsModelCloneable0.NF(), "0x0")) {
            String s = hmsModelCloneable0.NF();
            HMSModel hMSModel0 = (HMSModel)HealthManagerService.dcq.get(s);
            return hMSModel0 == null ? HealthManagerService.getInstance().dct.eL(hmsModelCloneable0.NF()).onErrorReturnItem(HealthManagerService.Kkkkkkkkkkkkkkkkkkkkkkk(context0, hmsModelCloneable0.NF())).doOnNext(new -..Lambda.HealthManagerService.32JyPABXFJxIFH9r7lFwJPZplGA(z, hmsModelCloneable0)).map(new -..Lambda.HealthManagerService.ZrjeCeRCZEMzGsAgTF0zvDDMYOw(hmsModelCloneable0)).onErrorReturn(new -..Lambda.HealthManagerService.Tp1y3tkCyshrbgHHdsiJzutOBZ4(hmsModelCloneable0, context0)) : Observable.just(hMSModel0).map(new -..Lambda.HealthManagerService.ZrjeCeRCZEMzGsAgTF0zvDDMYOw(hmsModelCloneable0)).onErrorReturn(new -..Lambda.HealthManagerService.Tp1y3tkCyshrbgHHdsiJzutOBZ4(hmsModelCloneable0, context0));
        }
        return Observable.just(hmsModelCloneable0);
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HealthManagerService healthManagerService0) {
        return healthManagerService0.dcu;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, BroadcastReceiver broadcastReceiver0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSModel hMSModel0) {
        if(!HealthManagerService.getInstance().dcs.aec()) {
            return;
        }
        if(HmsMultiStatusAlarmId.FLIGHT_STATUS.contains(hMSModel0.alarmId)) {
            try {
                String s = AndUtil.dA(HmsMultiStatusAlarmId.FLIGHT_STATUS.getFpvTipResourceKey(hMSModel0.alarmId));
                if(!TextUtils.isEmpty(s)) {
                    hMSModel0.fpvTipContent = s;
                }
            }
            catch(Exception unused_ex) {
            }
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Context context0, boolean z, ObservableEmitter observableEmitter0) throws Exception {
        Observable.fromIterable(list0).subscribeOn(Schedulers.ekK()).flatMap(new -..Lambda.HealthManagerService.yLg0kE5RfGpo7BQCq4u4VCV-ZyM(context0, z)).subscribe(new Observer(observableEmitter0) {
            final ObservableEmitter cBN;
            final List dcz;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModelCloneable hmsModelCloneable0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, HmsModelCloneable hmsModelCloneable0, HMSModel hMSModel0) throws Exception {
    }

    // This method was un-flattened
    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, List list0) throws Exception {
        if(!list0.isEmpty()) {
            Iterator iterator0 = list0.iterator();
        label_2:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                HMSDiagnostics hMSDiagnostics0 = (HMSDiagnostics)object0;
                int v = 0;
                while(true) {
                    if(v >= arr_s.length) {
                        iterator0.remove();
                        continue label_2;
                    }
                    if(hMSDiagnostics0.NF().startsWith(("0x" + arr_s[v]).toLowerCase())) {
                        continue label_2;
                    }
                    ++v;
                }
            }
        }
        return true;
    }

    private void akN() {
    }

    private Function akO() {
    }

    private Observable akP() {
        return Observable.just(new ArrayList());

        class com.dji.industry.pilot.diagnostic.hms.HealthManagerService.3 implements ObservableOnSubscribe {
            final HealthManagerService dcy;

            com.dji.industry.pilot.diagnostic.hms.HealthManagerService.3(HealthManagerService healthManagerService0) {
            }

            private static void aj(Object object0) throws Exception {
            }

            public static void lambda$pTAtu2IZ-nd494hbAZsWKH9WAIk(Object object0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.diagnostic.hms.HealthManagerService.3.1 {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.diagnostic.hms.HealthManagerService.3 dcA;

                    com.dji.industry.pilot.diagnostic.hms.HealthManagerService.3.1(ObservableEmitter observableEmitter0) {
                        com.dji.industry.pilot.diagnostic.hms.HealthManagerService.3.this = healthManagerService$30;
                        this.cBN = observableEmitter0;
                        super();
                    }

                    public void onDiagnosticsInjected(HMSDiagnosticsInjectEvent hMSDiagnosticsInjectEvent0) {
                    }
                }

            }
        }

    }

    private Observable akQ() {
    }

    public Observable akR() {
    }

    private void akS() throws Exception {
        ArrayList arrayList0 = new ArrayList();
        this.dcv.onNext(arrayList0);
    }

    public static Observable bT(boolean z) {
        return HealthManagerService.Wwwwwwwwwwwwwwwwwwwwww(z, false);
    }

    private void dispose() {
    }

    public static HealthManagerService getInstance() {
    }

    public static Observable gn(String s) {
    }

    public static List lambda$1173W-HxQYbHvQc_nxKV-o7wYMY(HealthManagerService healthManagerService0, List list0) {
    }

    public static void lambda$1piq-Nhh7ZKROKyv00gOTw4lZxw(Context context0, BroadcastReceiver broadcastReceiver0) {
    }

    public static void lambda$32JyPABXFJxIFH9r7lFwJPZplGA(boolean z, HmsModelCloneable hmsModelCloneable0, HMSModel hMSModel0) {
    }

    public static boolean lambda$3rC2NJdliWm2I-m2yEI8TEFA9Os(String s, List list0) {
    }

    public static boolean lambda$6tBB8iXSE4DOneIR9ntpXuJVSEc(boolean z, List list0) {
    }

    public static boolean lambda$O2squ9RAVKwBOateYbmgFbRTSjc(String[] arr_s, List list0) {
    }

    public static HmsModelCloneable lambda$Tp1y3tkCyshrbgHHdsiJzutOBZ4(HmsModelCloneable hmsModelCloneable0, Context context0, Throwable throwable0) {
        return HealthManagerService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsModelCloneable0, context0, throwable0);
    }

    public static List lambda$Ujv2fUglN8vFgCQ5Gy_yADuV370(HealthManagerService healthManagerService0, List list0) {
    }

    public static HmsModelCloneable lambda$ZrjeCeRCZEMzGsAgTF0zvDDMYOw(HmsModelCloneable hmsModelCloneable0, HMSModel hMSModel0) {
    }

    public static ObservableSource lambda$aOBRiYUeO_5v8amd2cl_iU8NhCg(List list0) {
        return HealthManagerService.O0(list0);
    }

    public static List lambda$axOh-I9fIFeiR1YMEfBppB3RSvA(List list0) {
    }

    public static List lambda$bcfCstMVah-zNh5h03hxwoPPCnM(Throwable throwable0) {
        return HealthManagerService.Wwwwwwwwww(throwable0);
    }

    public static int lambda$gP9DaRUM5TQI_rs2OI5gU8ze0zo(HMSDiagnostics hMSDiagnostics0, HMSDiagnostics hMSDiagnostics1) {
    }

    public static void lambda$jN3YgerrCCczR-fyAEQ3Y8Z1_r0(Context context0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$m2HVdIefvHPVlqUKF3uu5EOnin8(List list0, Context context0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static int lambda$nwPF1AUdQIWq7QldL5jK9_Z3UwI(HMSDiagnostics hMSDiagnostics0, HMSDiagnostics hMSDiagnostics1) {
    }

    public static List lambda$rQDfSEDf1YxC3zgoP6zFarszb0Q(HealthManagerService healthManagerService0, List list0, List list1) {
    }

    public static boolean lambda$vuQX3RvCDMbJ0bI21ZK_7zKi750(boolean z, List list0) {
    }

    public static void lambda$xZyjYYQRbvfT1nEHiUawgHSi87o(HealthManagerService healthManagerService0) {
    }

    public static ObservableSource lambda$yLg0kE5RfGpo7BQCq4u4VCV-ZyM(Context context0, boolean z, HmsModelCloneable hmsModelCloneable0) {
    }

    public void onDroneEventChange(DroneEvent droneEvent0) {
    }

    public void register() {

        class com.dji.industry.pilot.diagnostic.hms.HealthManagerService.1 implements Consumer {
            final HealthManagerService dcy;

            com.dji.industry.pilot.diagnostic.hms.HealthManagerService.1(HealthManagerService healthManagerService0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void unregister() {
    }
}

