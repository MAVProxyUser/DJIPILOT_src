package com.dji.industry.pilot.data.repository.impl;

import android.content.Context;
import com.dji.industry.pilot.data.repository.ComponentDataRepository.CompletionCallbackWith;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.data.service.AircraftService;
import com.dji.industry.pilot.domain.model.RtkResponse;
import dji.common.basestation.BaseStationBatteryState;
import dji.common.error.DJIError;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.flightcontroller.rtk.NetworkServiceState.Callback;
import dji.common.flightcontroller.rtk.NetworkServiceState;
import dji.common.flightcontroller.rtk.RTKConnectionStateWithBaseStationReferenceSource;
import dji.internal.rtk.rtcm.RtcmManager;
import dji.keysdk.FlightControllerKey;
import dji.sdk.flightcontroller.FlightController;
import dji.sdk.flightcontroller.RTK;
import dji.sdk.network.RTKNetworkServiceProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.schedulers.Schedulers;

public class RtkDataRepository extends ComponentDataRepository implements RtkRepository {
    private void IIllll(ObservableEmitter observableEmitter0) throws Exception {
        RTKNetworkServiceProvider.getInstance().Wwwwwwwwwwwwwwww(new CompletionCallbackWith(this, observableEmitter0));
    }

    private void IIlllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void IIllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable QQOO(Context context0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable QQOOO(Context context0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        if(observableEmitter0 != null && !observableEmitter0.isDisposed()) {
            if(dJIError0 == null) {
                observableEmitter0.onNext(new RtkResponse(200));
            }
            else if(dJIError0 == DJIRTKNetworkServiceError.PAID_ALREADY) {
                observableEmitter0.onNext(new RtkResponse(1000002));
            }
            else if(dJIError0 == DJIRTKNetworkServiceError.PAY_CANCEL) {
                observableEmitter0.onNext(new RtkResponse(1000001));
            }
            else if(dJIError0 == DJIRTKNetworkServiceError.DEVICE_HAS_BEEN_RENEWED) {
                observableEmitter0.onNext(new RtkResponse(104010));
            }
            else if(dJIError0 == DJIRTKNetworkServiceError.SERVICE_NOT_OPEN) {
                observableEmitter0.onNext(new RtkResponse(104009));
            }
            else if(dJIError0 == DJIRTKNetworkServiceError.ACCOUNT_UNACTIVATED) {
                observableEmitter0.onNext(new RtkResponse(104011));
            }
            else {
                RtkResponse rtkResponse0 = new RtkResponse(1000000);
                rtkResponse0.gH(dJIError0.getDescription());
                if((dJIError0 instanceof DJIRTKNetworkServiceError)) {
                    rtkResponse0.mw(((DJIRTKNetworkServiceError)dJIError0).getErrCode());
                }
                else if(dJIError0 == DJIError.NO_NETWORK) {
                    rtkResponse0.mw(88001);
                }
                else if(dJIError0 == DJIError.COMMON_DISCONNECTED) {
                    rtkResponse0.mw(1000003);
                }
                observableEmitter0.onNext(rtkResponse0);
            }
            observableEmitter0.onComplete();
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        if(observableEmitter0 != null && !observableEmitter0.isDisposed()) {
            if(dJIError0 == null) {
                observableEmitter0.onNext(new RtkResponse(200));
            }
            else if((dJIError0 instanceof DJIRTKNetworkServiceError)) {
                RtkResponse rtkResponse0 = new RtkResponse(((DJIRTKNetworkServiceError)dJIError0).getErrCode());
                rtkResponse0.gH(dJIError0.getDescription());
                observableEmitter0.onNext(rtkResponse0);
            }
            else if(dJIError0 == DJIError.NO_NETWORK) {
                observableEmitter0.onNext(new RtkResponse(88001));
            }
            else {
                observableEmitter0.onNext(new RtkResponse(1000000, dJIError0.getDescription()));
            }
            observableEmitter0.onComplete();
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback networkServiceState$Callback0) throws Exception {
        RtcmManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(networkServiceState$Callback0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTK rTK0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, NetworkServiceState networkServiceState0) {
        Boolean boolean0 = Boolean.valueOf(false);
        if(networkServiceState0 != null) {
            switch(com.dji.industry.pilot.data.repository.impl.RtkDataRepository.1.cSb[networkServiceState0.getChannelState().ordinal()]) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: {
                    break;
                }
                default: {
                    observableEmitter0.onNext(boolean0);
                    return;
                }
            }
            observableEmitter0.onNext(Boolean.valueOf(true));
            return;
        }
        observableEmitter0.onNext(boolean0);
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0) {
        return Observable.create(new -..Lambda.RtkDataRepository.F-gJdeHAZa8VCYqJ5vquW_PVMI0(networkServicePlanType0)).subscribeOn(Schedulers.ekL());
    }

    private static BaseStationBatteryState ad(Object object0) throws Exception {
    }

    private static RTKConnectionStateWithBaseStationReferenceSource ae(Object object0) throws Exception {
    }

    private static Boolean af(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahk() {
        return Observable.create(new -..Lambda.RtkDataRepository.BsboeTkLOorMGiHjQ70Vp46Iya8(this)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahl() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahm() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahn() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable aho() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahp() {
        if(AircraftService.aiS() != null && (AircraftService.aiS().isConnected())) {
            FlightController flightController0 = AircraftService.aiS().getFlightController();
            if(flightController0 != null) {
                RTK rTK0 = flightController0.getRTK();
                return rTK0 == null ? Observable.error(new IllegalStateException("Aircraft not connect!")) : Observable.create(new -..Lambda.RtkDataRepository.lIqYhjXq6mxNUsbPVzJUuojy0Uo(rTK0)).subscribeOn(Schedulers.ekL());
            }
        }
        return Observable.error(new IllegalStateException("Aircraft not connect!"));
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahq() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public Observable ahr() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.createRTKKey("RTKBaseStationConnectionState"), true).map(-..Lambda.RtkDataRepository.pxosOvRYGY9_hKmCAvJ0vBzvoXg.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkRepository
    public RTKConnectionStateWithBaseStationReferenceSource ahs() {
    }

    public static void lambda$1mAn2W5Zkfrw96JzA8aIk824VqY(RtkDataRepository rtkDataRepository0, CoordinateSystem coordinateSystem0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$2ymN-iA_S41VIEWr7MZiyWS5fN0(Context context0, ObservableEmitter observableEmitter0) {
        RtkDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, observableEmitter0);
    }

    public static void lambda$3tvmyzHOEFlhOA62cZBPpWwVr9Y(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$BsboeTkLOorMGiHjQ70Vp46Iya8(RtkDataRepository rtkDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$F-gJdeHAZa8VCYqJ5vquW_PVMI0(NetworkServicePlanType networkServicePlanType0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$N9A-lF_i0nKXRTvi2O5txzEinqk(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static BaseStationBatteryState lambda$NJfp1_LZe6S3hTNA3182zxbE84M(Object object0) {
    }

    public static void lambda$NTGcVWzQW1xvrdGPUNN9kzwWFlA(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        RtkDataRepository.Wwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dJIError0);
    }

    public static Boolean lambda$RToTZY-YGApWXWuOPqFgC-wm_zs(Object object0) {
    }

    public static void lambda$YMMN61kbZf5T9CkDX6Wgvwd8w0A(ObservableEmitter observableEmitter0, NetworkServiceState networkServiceState0) {
        RtkDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, networkServiceState0);
    }

    public static void lambda$b55JAuXnko80Gg0IYig6XxY5R8Q(RTK rTK0) {
    }

    public static void lambda$eTYRWjrHFcxeOKBHwZQsyPT2-iU(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$lIqYhjXq6mxNUsbPVzJUuojy0Uo(RTK rTK0, ObservableEmitter observableEmitter0) {
        RtkDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTK0, observableEmitter0);
    }

    public static void lambda$mWgluTPwE7vt_pES5IWJSucMl3E(Callback networkServiceState$Callback0) {
    }

    public static RTKConnectionStateWithBaseStationReferenceSource lambda$pxosOvRYGY9_hKmCAvJ0vBzvoXg(Object object0) {
    }

    public static void lambda$vYzgF5hGpakAmlrCrXoI3na7nDI(RtkDataRepository rtkDataRepository0, ObservableEmitter observableEmitter0) {
        rtkDataRepository0.IIlllll(observableEmitter0);
    }

    public static void lambda$yRNnFAxJSsOdS37oFXpzlz8TEXo(Context context0, ObservableEmitter observableEmitter0) {
    }

    class com.dji.industry.pilot.data.repository.impl.RtkDataRepository.1 {
        static final int[] cSb;

        static {
        }
    }

}

