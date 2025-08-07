package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pandora.media.FetchCompleteCallback;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.data.exception.ComponentException;
import com.dji.industry.pilot.data.exception.DjiSdkErrorException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneDatabaseState;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flightcontroller.flyzone.SubFlyZoneShape;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.flyzone.CountDownLandingModel.Callback;
import dji.internal.flyzone.CountDownLandingModel;
import dji.internal.flyzone.FlyZoneTipsModel;
import dji.internal.flyzone.FlyZoneWarningModel;
import dji.midware.data.forbid.model.FlyForbidElement.AreaShape;
import dji.midware.data.forbid.model.FlyForbidElement;
import dji.sdk.flightcontroller.FlyZoneManager;
import dji.sdk.sdkmanager.DJISDKManager;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.Subject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class FlyZoneDataRepository extends ComponentDataRepository implements FlyZoneRepository, Callback, dji.internal.flyzone.FlyZoneTipsModel.Callback, dji.internal.flyzone.FlyZoneWarningModel.Callback {
    private static final String DATE_FORMAT;
    private boolean cRs;
    private Subject cRt;
    private Subject cRu;
    private Subject cRv;
    private MediaFetcher cRw;

    private void IIlllllllll(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.1 implements CompletionCallbackWith {
            final ObservableEmitter cBN;
            final FlyZoneDataRepository cRx;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.1(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Il(ObservableEmitter observableEmitter0) throws Exception {
        FlyZoneManager flyZoneManager0 = DJISDKManager.getInstance().getFlyZoneManager();
        if(flyZoneManager0 != null) {
            flyZoneManager0.getBasicDatabaseVersion(new CompletionCallbackWith() {
                final FlyZoneDataRepository cRx;

                {
                    FlyZoneDataRepository.this = flyZoneDataRepository0;
                    super();
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                    this.onSuccess(((String)object0));
                }

                public void onSuccess(String s) {
                }
            });
            flyZoneManager0.getBasicDatabaseState(new CompletionCallbackWith(observableEmitter0) {
                final ObservableEmitter cBN;
                final FlyZoneDataRepository cRx;

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneDatabaseState flyZoneDatabaseState0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    private void Ill(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.5 implements CompletionCallbackWith {
            final ObservableEmitter cBN;
            final FlyZoneDataRepository cRx;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.5(ObservableEmitter observableEmitter0) {
                FlyZoneDataRepository.this = flyZoneDataRepository0;
                this.cBN = observableEmitter0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneDatabaseState flyZoneDatabaseState0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private static void Illl(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Illll(ObservableEmitter observableEmitter0) throws Exception {
        FlyZoneManager flyZoneManager0 = DJISDKManager.getInstance().getFlyZoneManager();
        if(flyZoneManager0 != null) {
            flyZoneManager0.setBasicDatabaseUpgradeProgressUpdatedCallback(new -..Lambda.FlyZoneDataRepository.o8FhWwrwivXz4N_dIuzJ_0VDoAM(observableEmitter0));
        }
    }

    private static void Illlll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Illllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illlllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illlllllll(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.7 implements CompletionCallbackWith {
            final ObservableEmitter cBN;
            final FlyZoneDataRepository cRx;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.7(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                this.cBN.onError(new Throwable("getLoadedUnlockedZoneGroups " + dJIError0.getDescription()));
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private void Illllllllll(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.8 implements CompletionCallback {
            final ObservableEmitter cBN;
            final FlyZoneDataRepository cRx;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.8(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 == null) {
                    this.cBN.onNext(Boolean.valueOf(true));
                    this.cBN.onComplete();
                    return;
                }
                Throwable throwable0 = new Throwable(dJIError0.getDescription());
                this.cBN.onError(throwable0);
            }
        }

    }

    private void Illlllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illllllllllll(ObservableEmitter observableEmitter0) throws Exception {
        if(this.afG()) {
            FlyZoneManager flyZoneManager0 = DJISDKManager.getInstance().getFlyZoneManager();
            if(flyZoneManager0 != null) {
                WeakReference weakReference0 = new WeakReference(observableEmitter0);
                this.cRw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FlyZoneDataRepository.4LdJhfEBr8H7WXpeWxcKBvfw92k(this, flyZoneManager0, weakReference0));
                return;
            }
        }
        else {
            observableEmitter0.onError(new DjiSdkErrorException(DJIError.COMMON_UNSUPPORTED));
        }
    }

    private void Illlllllllllll(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.12 implements CompletionCallbackWith {
            final ObservableEmitter cBN;
            final FlyZoneDataRepository cRx;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.12(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void Illllllllllllll(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.13 implements CompletionCallbackWith {
            final ObservableEmitter cBN;
            final FlyZoneManager cRA;
            final FlyZoneDataRepository cRx;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.13(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0, FlyZoneManager flyZoneManager0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                if(!this.cBN.isDisposed()) {
                    ComponentException componentException0 = new ComponentException(dJIError0.getDescription());
                    this.cBN.onError(componentException0);
                    this.cRA.setPreciseRemoteDbVersionCallback(null);
                }
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private static void Illlllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Illllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static Boolean K(Object object0) throws Exception {
    }

    private static Boolean L(Object object0) throws Exception {
    }

    private static Boolean M(Object object0) throws Exception {
    }

    private static List N(Object object0) throws Exception {
    }

    private static List O(Object object0) throws Exception {
    }

    private void OO000(long v) throws Exception {
    }

    private void OO0000(long v) throws Exception {
        this.cRw.remove(v);
    }

    private void OO00000(long v) throws Exception {
    }

    private static Boolean P(Object object0) throws Exception {
        return (Boolean)object0;
    }

    private static List Q(Object object0) throws Exception {
        return (List)object0;
    }

    private static List R(Object object0) throws Exception {
    }

    private static List S(Object object0) throws Exception {
    }

    private static Boolean T(Object object0) throws Exception {
    }

    private static Boolean U(Object object0) throws Exception {
    }

    private static ArrayList V(Object object0) throws Exception {
        return (ArrayList)object0;
    }

    private static ArrayList W(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable Wwwwwwwwwwwwwwwwwwwww(double f, double f1) {
        return Observable.create(new -..Lambda.FlyZoneDataRepository.u43avRf1czryzVx2pN0C5gA8iFM(this, f, f1)).map(-..Lambda.FlyZoneDataRepository.tRhIODmLdC8wkH8pL3bQ44LbvLA.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        if(dJIError0 == null) {
            observableEmitter0.onNext(Boolean.valueOf(true));
            return;
        }
        observableEmitter0.onError(new DjiSdkErrorException(dJIError0));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneManager flyZoneManager0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.6 implements CompletionCallbackWith {
            final WeakReference cRB;
            final FlyZoneDataRepository cRx;
            final FetchCompleteCallback cRz;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.6(FlyZoneDataRepository flyZoneDataRepository0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                if(this.cRB.get() != null) {
                    ((Emitter)this.cRB.get()).onError(new Throwable("getUnlockedFlyZonesForAircraft " + dJIError0.getDescription()));
                }
                this.cRz.onComplete();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneManager flyZoneManager0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.9 implements CompletionCallbackWith {
            final FlyZoneDataRepository cRx;
            final WeakReference cRy;
            final FetchCompleteCallback cRz;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.9(FlyZoneDataRepository flyZoneDataRepository0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, ObservableEmitter observableEmitter0) throws Exception {
        FlyZoneManager flyZoneManager0 = DJISDKManager.getInstance().getFlyZoneManager();
        if(flyZoneManager0 != null) {
            flyZoneManager0.getFlyZonesInSurroundingArea(f, f1, new CompletionCallbackWith(observableEmitter0) {
                final ObservableEmitter cBN;
                final FlyZoneDataRepository cRx;

                public void Wwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        observableEmitter0.onError(new UnavailableException("FlyZoneManager"));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.11 implements CompletionCallbackWith {
            final FlyZoneDataRepository cRx;
            final WeakReference cRy;
            final FetchCompleteCallback cRz;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.11(WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
                FlyZoneDataRepository.this = flyZoneDataRepository0;
                this.cRy = weakReference0;
                this.cRz = fetchCompleteCallback0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((Boolean)object0));
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneManager flyZoneManager0) throws Exception {
        flyZoneManager0.setPreciseRemoteDbVersionCallback(null);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneManager flyZoneManager0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.10 implements CompletionCallbackWith {
            final FlyZoneDataRepository cRx;
            final WeakReference cRy;
            final FetchCompleteCallback cRz;

            com.dji.industry.pilot.data.repository.impl.FlyZoneDataRepository.10(FlyZoneDataRepository flyZoneDataRepository0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, float f) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, boolean z) {
    }

    @Override  // dji.internal.flyzone.CountDownLandingModel$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountDownLandingModel countDownLandingModel0) {
    }

    @Override  // dji.internal.flyzone.FlyZoneTipsModel$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneTipsModel flyZoneTipsModel0) {
    }

    @Override  // dji.internal.flyzone.FlyZoneWarningModel$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneWarningModel flyZoneWarningModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afA() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afB() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afC() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afD() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afE() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afF() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public boolean afG() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afl() {
        return Observable.create(new -..Lambda.FlyZoneDataRepository.usRPo1rjNMcuASMuQAmQsSluNVs(this)).map(-..Lambda.FlyZoneDataRepository.y2Twe4exsVtxlJJCwhIcDzrIhaI.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afm() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afn() {
        return Observable.create(new -..Lambda.FlyZoneDataRepository.9jjl_T-9oDzv7n_bjpuFbinACRA(this));
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afo() {
        return Observable.create(new -..Lambda.FlyZoneDataRepository.LHj0QqIDWMO1VPC8VPF9qoB6T7o(this));
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afp() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afq() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afr() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afs() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public void aft() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afu() {
        return Observable.create(new -..Lambda.FlyZoneDataRepository.ZLz9D1aaTj87Cis46__fYbCUJzo(this)).subscribeOn(Schedulers.ekL()).map(-..Lambda.FlyZoneDataRepository.PhP7WiBqB7vxEk0p496YQvlNO1g.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afv() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afw() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afx() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afy() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public Observable afz() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlyZoneRepository
    public boolean isCustomUnlockZoneSupported() {
    }

    public static List lambda$-DrB1VW--XDP_Rf-bd2fNxsQbHw(Object object0) {
    }

    public static Boolean lambda$-gFuSDduMgvRPoA7boHWastS2NQ(Object object0) {
    }

    public static void lambda$1xIBjudgb9C9GKFTfQgZ1dKclr0(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$3hwPoDRn0tHIXZGbheOa4YEnulg(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        FlyZoneDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dJIError0);
    }

    public static void lambda$4LdJhfEBr8H7WXpeWxcKBvfw92k(FlyZoneDataRepository flyZoneDataRepository0, FlyZoneManager flyZoneManager0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$4gddZJHGHaTynMsyW10NDE970Os(FlyZoneDataRepository flyZoneDataRepository0, FlyZoneManager flyZoneManager0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static Boolean lambda$90jCv1kbebTtjCtbjio70Mbn7r4(Object object0) {
        return (Boolean)object0;
    }

    public static void lambda$9FBKr00ywHMAxz8Xptr911WoolM(FlyZoneDataRepository flyZoneDataRepository0, long v) {
        flyZoneDataRepository0.OO00000(v);
    }

    public static void lambda$9jjl_T-9oDzv7n_bjpuFbinACRA(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$A6fPxnBoogNToN8Mf2jQk7JGsdU(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$AKEkX2M2JrdQIX2IvO0aLFbSXsU(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$AqYzcpiaBaN7j_t4IJjziy0fsxs(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static List lambda$Az2c5BOY52YmJKRW7-uxD5vxyAA(Object object0) {
        return (List)object0;
    }

    public static void lambda$EE8cHTvFXwBIrMhhUeQ1g3dhcLQ(FlyZoneDataRepository flyZoneDataRepository0, long v) {
        flyZoneDataRepository0.OO000(v);
    }

    public static void lambda$EoOtiYTQRwNZgbbBsGaocyQD5GY(FlyZoneDataRepository flyZoneDataRepository0, FlyZoneInformation flyZoneInformation0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$In6y_aOldyK8c9BO2r1ipgKmFPg(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$JiG-hXeCVC__HAvOm8OofiOU2ZU(FlyZoneInformation flyZoneInformation0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$KBSMmKzYl__KCg6LzbWfsEPgycs(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$KwPXcFumKBLOolKcsk949Nxv6h4(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$LHj0QqIDWMO1VPC8VPF9qoB6T7o(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static List lambda$MuZI4TpXaARGUBdAO_x8tpQZJ-E(Object object0) {
    }

    public static List lambda$PhP7WiBqB7vxEk0p496YQvlNO1g(Object object0) {
    }

    public static void lambda$PmAWGtTrHGaKfA5sYzxaP9KJeEI(ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$PtM_WIocn_EXUbQ7Vvjy2jcwBXc(Object object0) {
    }

    public static void lambda$QNEQMYy51XjjN0zl7j9ic0V9lPQ(ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$RtblEbSiyg2rTMhhiiG-QK90FM0(Object object0) {
        return (Boolean)object0;
    }

    public static void lambda$S6DRzppKd8o4_KWisXDGyo6w_ZI(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$UBVBWpSwmNLdigM6YmJKZTYySTY(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$Y8yl4g7EC11-HHI0Q3i-a9h5enM(ArrayList arrayList0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$ZLz9D1aaTj87Cis46__fYbCUJzo(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$_u08TUYDsaX1kirHdW_fEq1pBTA(CustomUnlockZone customUnlockZone0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$cTLVsPs0O3yKcPpNv0_R5OefLiE(ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$gSeDcM49YPIXGn48ebquuM1QCMM(Object object0) {
    }

    public static Boolean lambda$iQZaDj2C5yJE-tID9YGxFhQeDwY(Object object0) {
    }

    public static void lambda$kXnkzHwdFxWRpe_4E4v0H1wfbSk(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static List lambda$lJ3Bvi6wqgy33PmDzKiT0a-jx0w(Object object0) {
    }

    public static void lambda$nqMLL_5WGzZDmpS680gIg_NMIPk(FlyZoneDataRepository flyZoneDataRepository0, FlyZoneInformation flyZoneInformation0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$o8FhWwrwivXz4N_dIuzJ_0VDoAM(ObservableEmitter observableEmitter0, float f) {
    }

    public static void lambda$rMqljZCBAQ_ajQMFkvwWyml7pRc(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$s9GiAnqR9SfYEd6kGetPAnvdCyI(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static ArrayList lambda$tRhIODmLdC8wkH8pL3bQ44LbvLA(Object object0) {
        return (ArrayList)object0;
    }

    public static void lambda$u43avRf1czryzVx2pN0C5gA8iFM(FlyZoneDataRepository flyZoneDataRepository0, double f, double f1, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$usRPo1rjNMcuASMuQAmQsSluNVs(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$vEfZK7jZ3cXvoZNw543qTjRmtZI(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$vWsW5qxoOzXxJdfRaVvo06mPOcs(FlyZoneDataRepository flyZoneDataRepository0, FlyZoneManager flyZoneManager0, WeakReference weakReference0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$v_JMsuIgpie0_rLjPXYcpMu9cYU(FlyZoneDataRepository flyZoneDataRepository0, ObservableEmitter observableEmitter0) {
        flyZoneDataRepository0.Illllllllllll(observableEmitter0);
    }

    public static ArrayList lambda$y2Twe4exsVtxlJJCwhIcDzrIhaI(Object object0) {
    }

    public static void lambda$yia7KcVfJfT1ZyVMHFJ0af6AE6s(FlyZoneDataRepository flyZoneDataRepository0, long v) {
    }

    private SubFlyZoneShape transformShapeType(AreaShape flyForbidElement$AreaShape0) {
    }

    private FlyZoneInformation translateForbidElement(FlyForbidElement flyForbidElement0) {
    }
}

