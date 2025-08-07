package com.dji.industry.pilot.data.repository;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.data.exception.ComponentException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.AircraftLocationEvent;
import com.dji.industry.pilot.domain.model.AircraftBindingStatus;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CompassCalibrationStatus;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.battery.BatteryOverview;
import dji.common.error.DJIError;
import dji.common.flightcontroller.BatteryThresholdBehavior;
import dji.common.flightcontroller.CompassCalibrationState;
import dji.common.flightcontroller.ConnectionFailSafeBehavior;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.FlightMode;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.IOStateOnBoard;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.flightcontroller.OSDKEnabledState;
import dji.common.flightcontroller.RTKState;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.common.flightcontroller.adsb.AirSenseWarningLevel;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.flightcontroller.imu.IMUState.Callback;
import dji.common.flightcontroller.imu.IMUState;
import dji.common.product.Model;
import dji.common.realname.AircraftBindingState;
import dji.keysdk.BatteryKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.ProductKey;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.sdk.flightcontroller.Compass;
import dji.sdk.flightcontroller.FlightController;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

public class FlightControllerDataRepository extends ComponentDataRepository implements FlightControllerRepository {
    CameraStreamRepository cNf;
    private static final String cOk;
    private static final String cOl;
    private DJISaveCompressedFlightLogManager cOm;

    @Inject
    public FlightControllerDataRepository(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, CameraStreamRepository cameraStreamRepository0) {
        this.cOm = dJISaveCompressedFlightLogManager0;
        this.cNf = cameraStreamRepository0;
    }

    private static Boolean Cc(Object object0) throws Exception {
    }

    private static Integer Ccc(Object object0) throws Exception {
    }

    private static Integer Cccc(Object object0) throws Exception {
    }

    private static Integer Ccccc(Object object0) throws Exception {
    }

    private static Integer Cccccc(Object object0) throws Exception {
        return (Integer)object0;
    }

    private static Integer Ccccccc(Object object0) throws Exception {
    }

    private static Boolean Cccccccc(Object object0) throws Exception {
    }

    private static Integer Ccccccccc(Object object0) throws Exception {
    }

    private static RTKState Cccccccccc(Object object0) throws Exception {
    }

    private static RTKState Ccccccccccc(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean Ooo(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable Oooo(CameraIndex cameraIndex0) {
        return Observable.create(new ObservableOnSubscribe(cameraIndex0) {
            final CameraIndex cNx;
            final FlightControllerDataRepository cOn;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.21.1 implements SetCallback {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.FlightControllerDataRepository.21 cOp;

                    com.dji.industry.pilot.data.repository.FlightControllerDataRepository.21.1(com.dji.industry.pilot.data.repository.FlightControllerDataRepository.21 flightControllerDataRepository$210, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                }

            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable Ooooo(CameraIndex cameraIndex0) {
        return Observable.create(new -..Lambda.FlightControllerDataRepository.nAJPGrCiMKkMTrvlN0C8pZiOj-E(this, cameraIndex0)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable Oooooo(CameraIndex cameraIndex0) {
        return Observable.create(new ObservableOnSubscribe(cameraIndex0) {
            final CameraIndex cNx;
            final FlightControllerDataRepository cOn;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                ControlGimbalBehavior controlGimbalBehavior0;
                FlightController flightController0 = this.cOn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightController0 != null) {
                    if(this.cNx == CameraIndex.ALL) {
                        controlGimbalBehavior0 = ControlGimbalBehavior.BOTH_MOVE;
                    }
                    else {
                        controlGimbalBehavior0 = this.cNx == CameraIndex.CAMERA_2 ? ControlGimbalBehavior.ONLY_RIGHT_MOVE : ControlGimbalBehavior.ONLY_LEFT_MOVE;
                    }
                    flightController0.setControlGimbalBehavior(controlGimbalBehavior0, new CompletionCallback(this.cOn, observableEmitter0));
                }
            }
        }).subscribeOn(Schedulers.ekL());
    }

    public Observable UW() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("AirSenseAirplaneStates")).map(new Function() {
            final FlightControllerDataRepository cOn;

            public AirSenseAirplaneState[] Mmmmmmmmmm(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    private static Boolean Uu(Object object0) throws Exception {
        return !((LEDsSettings)object0).isStatusIndicatorOn() || !((LEDsSettings)object0).areFrontLEDsOn() || !((LEDsSettings)object0).areRearLEDsOn() ? Boolean.valueOf(false) : Boolean.valueOf(true);
    }

    private static Boolean Uuu(Object object0) throws Exception {
    }

    private static Boolean Uuuu(Object object0) throws Exception {
    }

    private static Boolean Uuuuu(Object object0) throws Exception {
        return (Boolean)object0;
    }

    private void Wwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        FlightController flightController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(flightController0 != null) {
            flightController0.getMaxFlightRadius(new CompletionCallbackWith(this, observableEmitter0));
        }
    }

    private void Wwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        FlightController flightController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(flightController0 != null) {
            flightController0.getMaxFlightRadiusLimitationEnabled(new CompletionCallbackWith(this, observableEmitter0));
        }
    }

    private void Wwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        FlightController flightController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(flightController0 != null) {
            Compass compass0 = flightController0.getCompass();
            if(compass0 == null) {
                observableEmitter0.onNext(Boolean.valueOf(false));
                return;
            }
            compass0.startCalibration(new CompletionCallback(this, observableEmitter0));
        }
    }

    private void Wwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        FlightController flightController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(flightController0 != null) {
            flightController0.startIMUCalibration(new CompletionCallback(this, observableEmitter0));
        }
    }

    private void Wwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        FlightController flightController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(flightController0 != null) {
            flightController0.setIMUStateCallback(new Callback(observableEmitter0) {
                final ObservableEmitter cBN;
                final FlightControllerDataRepository cOn;

                @Override  // dji.common.flightcontroller.imu.IMUState$Callback
                public void onUpdate(IMUState iMUState0) {
                }
            });
        }
    }

    private void Wwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.36 implements dji.common.util.CommonCallbacks.CompletionCallbackWith {
            final ObservableEmitter cBN;
            final FlightControllerDataRepository cOn;
            final FlightController cOu;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.36(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0, FlightController flightController0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(Boolean boolean0) {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(boolean0);
                    return;
                }
                this.cOu.setUpgradeSelfCallback(null);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwww(Object[] arr_object) throws Exception {
        boolean z = false;
        for(int v = 0; v < arr_object.length; ++v) {
            if(arr_object[v] == Boolean.FALSE) {
                return Boolean.valueOf(z);
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
        FlightController flightController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
        if(flightController0 != null) {
            flightController0.getOnBoardIO(Integer.valueOf(v), new dji.common.util.CommonCallbacks.CompletionCallbackWith(observableEmitter0, v) {
                final ObservableEmitter cBN;
                final FlightControllerDataRepository cOn;
                final int val$index;

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0) {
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
        observableEmitter0.onError(new UnavailableException("Flight controller is null"));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private FlightController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, IOStateOnBoard iOStateOnBoard0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private static CompassCalibrationStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibrationState compassCalibrationState0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, DJIKey dJIKey1, DJILatLng dJILatLng0, Object object0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0) throws Exception {
        return Observable.create(new -..Lambda.FlightControllerDataRepository.cwtBdsJn8Tq-eXtaNtaqgq7dEGQ(this, flightController0));
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, Object object0, Object object1) throws Exception {
    }

    private static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0, Location2D location2D1) throws Exception {
    }

    private Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, DJIKey dJIKey1, DJIKey dJIKey2, Float float0) throws Exception {
    }

    private static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Float float1) throws Exception {
        return (float)Math.sqrt(((float)float0) * ((float)float0) + ((float)float1) * ((float)float1));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, IOStateOnBoard iOStateOnBoard0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.20 implements ActionCallback {
            final ObservableEmitter cBN;
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.20(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
                if(!this.cBN.isDisposed()) {
                    ComponentException componentException0 = new ComponentException(dJIError0.getDescription());
                    this.cBN.onError(componentException0);
                }
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Compass compass0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Compass compass0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, CompassCalibrationState compassCalibrationState0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, FlightController flightController0, FlightControllerState flightControllerState0) {
        if(!observableEmitter0.isDisposed()) {
            observableEmitter0.onNext(flightControllerState0);
            return;
        }
        LogUtil.e("setStateCallback null", new Object[0]);
        flightController0.setStateCallback(null);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AircraftBindingStatus aircraftBindingStatus0) {
        Object[] arr_object = {AircraftBindingState.find(aircraftBindingStatus0.value()), s};
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("BindingState"), arr_object);
    }

    private static Integer Xx(Object object0) throws Exception {
    }

    private static Integer Xxx(Object object0) throws Exception {
    }

    private static Boolean Xxxx(Object object0) throws Exception {
    }

    private static Integer Xxxxx(Object object0) throws Exception {
        return (Integer)object0;
    }

    private static Byte Xxxxxx(Object object0) throws Exception {
        return (Byte)object0;
    }

    private static Boolean Xxxxxxx(Object object0) throws Exception {
        return (Boolean)object0;
    }

    private static Boolean Xxxxxxxx(Object object0) throws Exception {
    }

    private static Integer Xxxxxxxxx(Object object0) throws Exception {
    }

    private static Boolean Xxxxxxxxxx(Object object0) throws Exception {
    }

    private static Integer Xxxxxxxxxxx(Object object0) throws Exception {
    }

    public Observable Zj() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("AirSenseSystemConnected")).map(new Function() {
            final FlightControllerDataRepository cOn;

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    public Observable Zk() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.31 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.31(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public AirSenseWarningLevel Mmmmmmmmmmm(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable Zl() {
    }

    public Observable Zm() {
    }

    private static CameraIndex Zz(Object object0) throws Exception {
    }

    private static Integer Zzz(Object object0) throws Exception {
        return (Integer)object0;
    }

    private static Boolean Zzzz(Object object0) throws Exception {
    }

    private static GPSSignalLevel Zzzzz(Object object0) throws Exception {
    }

    private static Integer Zzzzzz(Object object0) throws Exception {
    }

    private static String Zzzzzzz(Object object0) throws Exception {
    }

    private static Integer Zzzzzzzz(Object object0) throws Exception {
        return ((BatteryThresholdBehavior)object0).value();
    }

    private static Integer Zzzzzzzzz(Object object0) throws Exception {
        return ((FlightMode)object0).value();
    }

    private static Boolean Zzzzzzzzzz(Object object0) throws Exception {
    }

    private static Integer Zzzzzzzzzzz(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aco() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.22 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.22(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adA() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adB() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adC() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adD() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adE() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adF() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.5 implements Predicate {
            final FlightControllerDataRepository cOn;
            private Location2D cOv;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.5(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
                if(this.cOv != null && (this.cOv.isAvailable()) && (!this.cOv.Wwwwwwwwwwwwwwwwwww(location2D0.latitude, location2D0.longitude) || !location2D0.isAvailable())) {
                    return false;
                }
                this.cOv = location2D0;
                return true;
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adG() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adH() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createRTKKey("RTKFusionHomeLocationDataSource");
        FlightControllerKey flightControllerKey1 = FlightControllerKey.createRTKKey("IsRTKFusionDataUsable");
        FlightControllerKey flightControllerKey2 = FlightControllerKey.createRTKKey("RTKFusionAircraftToHomeDistance");
        return Observable.combineLatest(this.adF(), this.adG(), -..Lambda.FlightControllerDataRepository.cTdDE4k9GmEmVRzafmb8AQLZ9uI.INSTANCE).filter(new Predicate() {
            final FlightControllerDataRepository cOn;
            float distance;

            public boolean Wwwwwwwwwww(Float float0) throws Exception {
                float f = ConvertUtil.toFloat(float0);
                if((Math.abs(this.distance - f) > 0.1f)) {
                    this.distance = f;
                    return true;
                }
                return false;
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }).map(new -..Lambda.FlightControllerDataRepository.3Zf67rSXg5Mk7dxjedgcGRZKCR8(this, flightControllerKey1, flightControllerKey0, flightControllerKey2));
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adI() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adJ() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adK() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("Altitude")).map(-..Lambda._hT_z7vdYMMEd4L6T0ZJ75glBbQ.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adL() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adM() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adN() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adO() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adP() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adQ() {
    }

    public Observable adR() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adS() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adT() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean adU() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adV() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("ResetMotor"));
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adW() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.10 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.10(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                FlightController flightController0 = this.cOn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightController0 != null) {
                    flightController0.getPowerSupplyPortEnabled(new CompletionCallbackWith(this.cOn, observableEmitter0));
                    return;
                }
                observableEmitter0.onError(new UnavailableException("FlightController is null"));
            }
        }


        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.9 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.9(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Www(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adX() {
        return Observable.create(new ObservableOnSubscribe() {
            final FlightControllerDataRepository cOn;

            {
                FlightControllerDataRepository.this = flightControllerDataRepository0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).map(new Function() {
            final FlightControllerDataRepository cOn;

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSDKEnabledState oSDKEnabledState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).retryWhen(this.ks(3)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adY() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.15 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.15(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSDKEnabledState oSDKEnabledState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.16 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.16() {
                FlightControllerDataRepository.this = flightControllerDataRepository0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adZ() {
        return Observable.create(new ObservableOnSubscribe() {
            final FlightControllerDataRepository cOn;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).map(new Function() {
            final FlightControllerDataRepository cOn;

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSDKEnabledState oSDKEnabledState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).retryWhen(this.kt(3)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adg() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adh() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.1 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.1(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionFailSafeBehavior connectionFailSafeBehavior0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adi() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adj() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("HomeLocationLatitude");
        FlightControllerKey flightControllerKey1 = FlightControllerKey.create("HomeLocationLongitude");
        return Observable.combineLatest(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).map(-..Lambda.KnxkpqxvwaYp4hPXte7xDJPdA24.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey1).map(-..Lambda.KnxkpqxvwaYp4hPXte7xDJPdA24.INSTANCE), -..Lambda.JIeMJLc_ZNYyQwiHZAq6O-5nx58.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adk() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("GoHomeAltitude")).map(-..Lambda.FlightControllerDataRepository.aX6b1xN3zNUAZxaj_khYUoHx4Sk.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adl() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.2 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.2(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return (Integer)object0;
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adm() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adn() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable ado() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adp() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adq() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.3 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.3(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adr() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable ads() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adt() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adu() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("SmartReturnToHomeEnabled")).map(-..Lambda.FlightControllerDataRepository.vAahvfpjXJURBuDWvRDtzfr4St8.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adv() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adw() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adx() {
        FlightController flightController0 = FlightControllerDataRepository.getFlightController();
        if(flightController0 != null && flightController0.getCompass() != null) {
            Compass compass0 = flightController0.getCompass();
            return Observable.create(new -..Lambda.FlightControllerDataRepository.V1S3ug-7iWfZgjkZXMnQiW67utc(compass0)).map(-..Lambda.FlightControllerDataRepository.FlZpADy0yrR5Rz7SwARvwhbs784.INSTANCE).doOnDispose(new -..Lambda.FlightControllerDataRepository.MwEs3_a6BEM3XUpZpZHxU7cG738(compass0)).subscribeOn(Schedulers.ekL());
        }
        return Observable.error(new UnavailableException(Compass.class.getName()));
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean ady() {
        FlightController flightController0 = FlightControllerDataRepository.getFlightController();
        return flightController0 != null && flightController0.getCompass() != null && (flightController0.getCompass().isCalibrating());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable adz() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeA() {
    }

    private DJILatLng aeB() {
        DJILatLng dJILatLng0 = new DJILatLng(0.0, 0.0);
        Double double0 = SharedPreferencesUtil.getDouble("HomePointLocationLat", 0.0, false);
        Double double1 = SharedPreferencesUtil.getDouble("HomePointLocationLng", 0.0, false);
        dJILatLng0.setLatitude(double0.doubleValue());
        dJILatLng0.setLongitude(double1.doubleValue());
        return dJILatLng0;
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeC() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeD() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeE() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeF() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("AircraftGoHomeCountDown")).map(-..Lambda.FlightControllerDataRepository.a7KoEv7oSzrr1kgmvRX69Xd7Sa4.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeG() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeH() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("isLandingConfirmationNeeded");
        FlightControllerKey flightControllerKey1 = FlightControllerKey.create("isInLandingMode");
        return Observable.combineLatest(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).map(-..Lambda.FlightControllerDataRepository.JGQG-KiiDcw0gfCmXl5HDKu4IkA.INSTANCE), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey1).map(-..Lambda.FlightControllerDataRepository.gFtg4amlHQcNwk2Np4fju6bTU0s.INSTANCE), -..Lambda.FlightControllerDataRepository.AIB-5J6uc5qScKHYhq7GoA5aDEw.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeI() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("ForceLandingHeight")).map(-..Lambda.FlightControllerDataRepository.j9rl9w1tOci5Y4WmY2EQHXljYcc.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeJ() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeK() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("confirmLanding")).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeL() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean aeM() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeN() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeO() {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(this.aeV());
        if(this.aeZ()) {
            BatteryOverview[] arr_batteryOverview = this.aeP();
            for(int v = 0; v < arr_batteryOverview.length; ++v) {
                BatteryOverview batteryOverview0 = arr_batteryOverview[v];
                if(batteryOverview0.isConnected()) {
                    arrayList0.add(this.kQ(batteryOverview0.getIndex()));
                }
            }
        }
        if(this.afa()) {
            arrayList0.add(this.aeW());
        }
        if(this.aeQ().booleanValue()) {
            arrayList0.add(this.aeR());
        }
        if(this.aeS().booleanValue()) {
            arrayList0.add(this.aeT());
        }
        return Observable.combineLatest(arrayList0, -..Lambda.FlightControllerDataRepository.Hir_RSFXsUpkV78ATxqkLJWDCSU.INSTANCE).sample(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.eiu());
    }

    private BatteryOverview[] aeP() {
    }

    private Boolean aeQ() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.createFlightAssistantKey("TopAuxiliaryLightMode");
        return KeyManager.getInstance() == null || !KeyManager.getInstance().isKeySupported(flightControllerKey0) ? Boolean.valueOf(false) : Boolean.valueOf(true);
    }

    private Observable aeR() {
    }

    private Boolean aeS() {
    }

    private Observable aeT() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeU() {
    }

    private Observable aeV() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeW() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeX() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeY() {
    }

    private boolean aeZ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductKey.create("ModelName"), null) == Model.MATRICE_300_RTK;
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean aea() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public String aeb() {
        return ((RcModeChannel)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("RcModeChannel"), RcModeChannel.CHANNEL_UNKNOWN)).name();
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean aec() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aed() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aee() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.23 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.23(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightController flightController0) throws Exception {

                class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.23.1 implements ObservableOnSubscribe {
                    final FlightController cOq;
                    final com.dji.industry.pilot.data.repository.FlightControllerDataRepository.23 cOr;

                    com.dji.industry.pilot.data.repository.FlightControllerDataRepository.23.1(com.dji.industry.pilot.data.repository.FlightControllerDataRepository.23 flightControllerDataRepository$230, FlightController flightController0) {
                    }

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aef() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.24 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.24(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeg() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.25 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.25(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Uuuuuuuuuu(object0);
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeh() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.26 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.26(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return (Boolean)object0;
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aei() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aej() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.27 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.27(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return (Boolean)object0;
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aek() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.28 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.28(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private Observable ael() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.29 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.29(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aem() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.33 implements Function {
            final FlightControllerDataRepository cOn;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.33(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aen() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("AreMotorsOn")).map(-..Lambda.FlightControllerDataRepository.G-9swTpIWHH2fc4RXRIOnuZFfCY.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeo() {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.34 implements Predicate {
            final FlightControllerDataRepository cOn;
            private float cOs;
            private double mLat;
            private double mLng;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.34(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftLocationEvent aircraftLocationEvent0) throws Exception {
                boolean z = (aircraftLocationEvent0.Wwwwwwwwwwwwwwwwwwww(((double)this.cOs))) || (aircraftLocationEvent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLat, this.mLng, 0.0f));
                if(z) {
                    this.cOs = aircraftLocationEvent0.getHeading();
                    this.mLat = aircraftLocationEvent0.anI().getLatitude();
                    this.mLng = aircraftLocationEvent0.anI().getLongitude();
                }
                return z;
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.35 implements Function4 {
            final FlightControllerDataRepository cOn;
            private AircraftLocationEvent cOt;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.35(FlightControllerDataRepository flightControllerDataRepository0) {
            }

            public AircraftLocationEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0, Double double1, Float float0, GPSSignalLevel gPSSignalLevel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function4
            public Object apply(Object object0, Object object1, Object object2, Object object3) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aep() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeq() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aer() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aes() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aet() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aeu() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aev() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aew() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean aex() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aey() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable aez() {
    }

    private boolean afa() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bb(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bc(boolean z) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.create("SmartReturnToHomeEnabled"), Boolean.valueOf(z));
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bd(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable be(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bf(boolean z) {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.8 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;
            final boolean cOo;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.8(boolean z) {
                FlightControllerDataRepository.this = flightControllerDataRepository0;
                this.cOo = z;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                FlightController flightController0 = FlightControllerDataRepository.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightController0 != null) {
                    com.dji.industry.pilot.data.repository.FlightControllerDataRepository.8.1 flightControllerDataRepository$8$10 = new dji.common.util.CommonCallbacks.CompletionCallback(observableEmitter0) {
                        final ObservableEmitter cBN;
                        final com.dji.industry.pilot.data.repository.FlightControllerDataRepository.8 cOw;

                        @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                        public void onResult(DJIError dJIError0) {
                        }
                    };
                    flightController0.setPowerSupplyPortEnabled(this.cOo, flightControllerDataRepository$8$10);
                    return;
                }
                observableEmitter0.onError(new UnavailableException("FlightController is null"));
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bg(boolean z) {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.11 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;
            final boolean cOo;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.11(FlightControllerDataRepository flightControllerDataRepository0, boolean z) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bh(boolean z) {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.14 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;
            final boolean cOo;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.14(FlightControllerDataRepository flightControllerDataRepository0, boolean z) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bi(boolean z) {

        class com.dji.industry.pilot.data.repository.FlightControllerDataRepository.17 implements ObservableOnSubscribe {
            final FlightControllerDataRepository cOn;
            final boolean cOo;

            com.dji.industry.pilot.data.repository.FlightControllerDataRepository.17(FlightControllerDataRepository flightControllerDataRepository0, boolean z) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bj(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bk(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bl(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bm(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bn(boolean z) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(this.bo(z));
        arrayList0.add(this.bp(z));
        if(this.aeS().booleanValue()) {
            arrayList0.add(this.kP((z ? FillLightMode.OFF : FillLightMode.AUTO).value()));
        }
        if(this.aeQ().booleanValue()) {
            arrayList0.add(this.kO((z ? FillLightMode.OFF : FillLightMode.AUTO).value()));
        }
        if(this.aeZ()) {
            BatteryOverview[] arr_batteryOverview = this.aeP();
            for(int v = 0; v < arr_batteryOverview.length; ++v) {
                BatteryOverview batteryOverview0 = arr_batteryOverview[v];
                if(batteryOverview0.isConnected()) {
                    arrayList0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(z, batteryOverview0.getIndex()));
                }
            }
        }
        return Observable.combineLatest(arrayList0, -..Lambda.FlightControllerDataRepository.FKVrYk0ymZmG3XQvcHrERh_ApbU.INSTANCE).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    private Observable bo(boolean z) {
    }

    private Observable bp(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable bq(boolean z) {
    }

    public static FlightController getFlightController() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean isConnected() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean isRTKConnected() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean isRTKHealthy() {
        return FlightControllerDataRepository.getFlightController() != null && FlightControllerDataRepository.getFlightController().getRTK() != null && (FlightControllerDataRepository.getFlightController().getRTK().isRTKHealthy());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public boolean isRTKSupported() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kG(int v) {
        return Observable.create(new -..Lambda.FlightControllerDataRepository.anlb_8SBXaOf-4wYwvV-4sQ0FQI(this, v)).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kH(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kI(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kJ(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kK(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kL(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kM(int v) {
    }

    public Observable kN(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kO(int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightControllerRepository
    public Observable kP(int v) {
    }

    private Observable kQ(int v) {
        return this.aeZ() ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryKey.create("BatteryLEDsEnabled", v), true, true).map(-..Lambda.FlightControllerDataRepository.ZV59nbnrxll07UWTAI_PYObLrW0.INSTANCE).onErrorReturnItem(Boolean.valueOf(false)) : Observable.just(Boolean.valueOf(true));
    }

    public static Boolean lambda$0xbQ96FINX6jHoo0CX-60M2hUgg(Object object0) {
    }

    public static void lambda$1iwkRFxOWa_dR6mYR-RWqjA1kLo(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$21gl0jK_h36eoL9RhxkePyVbjL4(FlightControllerDataRepository flightControllerDataRepository0, Location2D location2D0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$27MYeQeuLgAxmAt_HL5YQdwOCSw(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$2D2AuGFuS6smWyxsZExRfVPM2yw(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Float lambda$3Zf67rSXg5Mk7dxjedgcGRZKCR8(FlightControllerDataRepository flightControllerDataRepository0, DJIKey dJIKey0, DJIKey dJIKey1, DJIKey dJIKey2, Float float0) {
        return flightControllerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, dJIKey1, dJIKey2, float0);
    }

    public static Float lambda$3zNvzzAkh47hrStf6RwOP4JuA5Y(Float float0, Float float1) {
        return FlightControllerDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float0, float1);
    }

    public static Integer lambda$4GN9w9bjEFKahhUWrz-N4QaobQc(Object object0) {
        return (Integer)object0;
    }

    public static Integer lambda$5sIZV99oToPhUI02yM_2iYv6myc(Object object0) {
    }

    public static Integer lambda$6ALHyj2iV4Fc05SWz8xy0XkE-wQ(Object object0) {
    }

    public static Integer lambda$6TS-s22KVKlznP_0ai-BlSNEzMA(Object object0) {
    }

    public static Boolean lambda$7NZ9ASTvaoQxE1KqC7_KZn6qe74(Object object0) {
    }

    public static Boolean lambda$9pTNRqANJjDWPZEiE7xBMwM9skY(Object object0) {
        return FlightControllerDataRepository.Xxxxxxxxxx(object0);
    }

    public static Boolean lambda$AIB-5J6uc5qScKHYhq7GoA5aDEw(Boolean boolean0, Boolean boolean1) {
    }

    public static void lambda$BGphwOdq3TGjnbGnUlWsYOeRcbA(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$BuMWAlLuqkno61VrJlI0kb_jz54(Object object0) {
    }

    public static void lambda$CJVji3WIsBJgeYtmoFZBvIbD1Ng(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
        flightControllerDataRepository0.Wwwwwwwww(observableEmitter0);
    }

    public static void lambda$FK4IzAtleXjzLOssrknuhD63yRU(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$FKVrYk0ymZmG3XQvcHrERh_ApbU(Object[] arr_object) {
    }

    public static CompassCalibrationStatus lambda$FlZpADy0yrR5Rz7SwARvwhbs784(CompassCalibrationState compassCalibrationState0) {
    }

    public static RTKState lambda$FqzbEqm1rvQQfXqcfFWqyagoyHc(Object object0) {
        return (RTKState)object0;
    }

    public static Boolean lambda$G-9swTpIWHH2fc4RXRIOnuZFfCY(Object object0) {
    }

    public static Integer lambda$H8zjAhEpzGYL5cTL4_qreQIv0-Q(Object object0) {
    }

    public static Boolean lambda$HQkxQnZ5jqvvep1qtmUf0F223cs(Object object0) {
    }

    public static Boolean lambda$Hir_RSFXsUpkV78ATxqkLJWDCSU(Object[] arr_object) {
    }

    public static void lambda$J-EY0WAs1KiYvWZFsOGUAJryQes(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$JGQG-KiiDcw0gfCmXl5HDKu4IkA(Object object0) {
    }

    public static Byte lambda$K4TEjjmGs6UXJEwWitPnRhp7bOY(Object object0) {
        return (Byte)object0;
    }

    public static ObservableSource lambda$KFETt9QOmBrbQrIGJ6-0Oq8NXiQ(FlightControllerDataRepository flightControllerDataRepository0, FlightController flightController0) {
    }

    public static Integer lambda$LpfJM21gpDOaN9-BLt-2Fl4sWxU(Object object0) {
    }

    public static Integer lambda$Lv3eg96uUJQACZhnTK9u62cnA4Q(Object object0) {
    }

    public static void lambda$MwEs3_a6BEM3XUpZpZHxU7cG738(Compass compass0) {
        FlightControllerDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compass0);
    }

    public static void lambda$PZoiNFBl5_hgKvMx9vpXvAaqg28(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Integer lambda$S1caEMyEF6KqpiP3N9TcRRCeHjc(Object object0) {
    }

    public static void lambda$V1S3ug-7iWfZgjkZXMnQiW67utc(Compass compass0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$V4xwaHyt-nHQTzbdTnK1Y2NJolw(FlightControllerDataRepository flightControllerDataRepository0, IOStatesOnBoard iOStatesOnBoard0, IOStateOnBoard iOStateOnBoard0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$VAkZ1mGrTlwx-ohuSfkBA0zRrRQ(FlightControllerDataRepository flightControllerDataRepository0, int v, ObservableEmitter observableEmitter0) {
        flightControllerDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, observableEmitter0);
    }

    public static Integer lambda$VjF1nD-87VBibO4Ot74A7ipfeXs(Object object0) {
    }

    public static void lambda$WFvL0dEfKcPfTa7P5Lm6NzbIaJo(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Integer lambda$XYeUWmIYNhCKV2yjl3xM8zx3VxY(Object object0) {
    }

    public static Boolean lambda$ZV59nbnrxll07UWTAI_PYObLrW0(Object object0) {
    }

    public static Integer lambda$a7KoEv7oSzrr1kgmvRX69Xd7Sa4(Object object0) {
    }

    public static Integer lambda$aX6b1xN3zNUAZxaj_khYUoHx4Sk(Object object0) {
    }

    public static void lambda$anlb_8SBXaOf-4wYwvV-4sQ0FQI(FlightControllerDataRepository flightControllerDataRepository0, int v, ObservableEmitter observableEmitter0) {
    }

    public static CameraIndex lambda$bNXKDzSaZuzAUSzYHAOl1oTkc4I(Object object0) {
    }

    public static Float lambda$cTdDE4k9GmEmVRzafmb8AQLZ9uI(Location2D location2D0, Location2D location2D1) {
    }

    public static void lambda$cwtBdsJn8Tq-eXtaNtaqgq7dEGQ(FlightControllerDataRepository flightControllerDataRepository0, FlightController flightController0, ObservableEmitter observableEmitter0) {
    }

    public static String lambda$dKaN3zKtbyXT4nPl-9Qfqt-XPO4(Object object0) {
    }

    public static Boolean lambda$dfivVrDawl0qLqBGT85uL5DivXE(Object object0) {
        return (Boolean)object0;
    }

    public static void lambda$di2LB91BXnmAaHeNA7aZDmGz-xA(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$frut6ecLb0Tv-duoqW7OH7jT8fs(ObservableEmitter observableEmitter0, FlightController flightController0, FlightControllerState flightControllerState0) {
    }

    public static Boolean lambda$gFtg4amlHQcNwk2Np4fju6bTU0s(Object object0) {
    }

    public static void lambda$gpgIRy0UReaXQm5Chw9zvJLWNLM(FlightControllerDataRepository flightControllerDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static ObservableSource lambda$hAL99tBYjGKpnd1lT4ENRTfe8R4(FlightControllerDataRepository flightControllerDataRepository0, DJIKey dJIKey0, DJIKey dJIKey1, DJILatLng dJILatLng0, Object object0) {
    }

    public static void lambda$idNrRcfQXSq4eATMDthwjlJM0WY(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
        flightControllerDataRepository0.Wwwwwwwwwww(observableEmitter0);
    }

    public static Integer lambda$imLSsiX0mwIUqGpfgEt5LmFCBmU(Object object0) {
    }

    public static Integer lambda$j9rl9w1tOci5Y4WmY2EQHXljYcc(Object object0) {
    }

    public static GPSSignalLevel lambda$jTy3hp9upBuDpz0InSj4Wpmb2mw(Object object0) {
        return (GPSSignalLevel)object0;
    }

    public static void lambda$nAJPGrCiMKkMTrvlN0C8pZiOj-E(FlightControllerDataRepository flightControllerDataRepository0, CameraIndex cameraIndex0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$nj3y0iuYV3DvVTPTKdSmW_Fx6Bs(FlightControllerDataRepository flightControllerDataRepository0, IOStatesOnBoard iOStatesOnBoard0, IOStateOnBoard iOStateOnBoard0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$owLpvrO0SI2Yr_MPmOGfIu6l_Cg(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static RTKState lambda$pMydnfzN7nuZ3RQ2RBJFChgrZWo(Object object0) {
    }

    public static Integer lambda$p_HeXmHMnf71BxHl8y4Mc85IJN4(Object object0) {
    }

    public static void lambda$qtJo_ngdZbAU-TRi55Nw-VDW2I0(ObservableEmitter observableEmitter0, CompassCalibrationState compassCalibrationState0) {
    }

    public static Boolean lambda$r_mvNJZUjKNi91dwMyinm9RtGxM(DJILatLng dJILatLng0, Object object0, Object object1) {
    }

    public static Integer lambda$s9qIBJfVjLocbVXNUTzoaLElIPM(Object object0) {
    }

    public static void lambda$upyxgnxa_DBlnNnpHtCMs9LV1S0(FlightControllerDataRepository flightControllerDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$vAahvfpjXJURBuDWvRDtzfr4St8(Object object0) {
    }

    public static Boolean lambda$xLW6ijOHqIDvvDEgFBNueu9r5-8(Object object0) {
        return FlightControllerDataRepository.Uuuu(object0);
    }

    public static void lambda$zgUBEkfq_bO3pXQcECN8lT2XonU(FlightControllerDataRepository flightControllerDataRepository0, int v, ObservableEmitter observableEmitter0) {
    }
}

