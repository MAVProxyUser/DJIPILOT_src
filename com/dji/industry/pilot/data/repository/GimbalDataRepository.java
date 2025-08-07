package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.repository.mapper.AircraftDataMapper;
import com.dji.industry.pilot.domain.model.Axis;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.GimbalAdjustState;
import com.dji.industry.pilot.domain.model.GimbalAutoCalibrationState;
import com.dji.industry.pilot.domain.model.GimbalStateModel;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import dji.common.gimbal.CapabilityKey;
import dji.common.gimbal.GimbalMode;
import dji.common.gimbal.GimbalState.Callback;
import dji.common.gimbal.GimbalState;
import dji.common.gimbal.Rotation.Builder;
import dji.common.gimbal.RotationMode;
import dji.common.gimbal.XPortState.GimbalBalanceDetectionState;
import dji.common.gimbal.XPortState.GimbalCoaxialityDetectionState;
import dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState;
import dji.keysdk.DJIKey;
import dji.keysdk.GimbalKey;
import dji.sdk.gimbal.Gimbal;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.util.List;

public class GimbalDataRepository extends ComponentDataRepository implements GimbalRepository {
    private CameraRepository cNe;

    public GimbalDataRepository(CameraRepository cameraRepository0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Illlllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.13 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.13(GimbalDataRepository gimbalDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.13.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.13 cOR;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.13.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.13 gimbalDataRepository$130, Gimbal gimbal0) {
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

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Illllllllllllllllllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.12 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.12(GimbalDataRepository gimbalDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.12.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.12 cOQ;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.12.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.12 gimbalDataRepository$120, Gimbal gimbal0) {
                    }

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                        CompletionCallbackWith componentDataRepository$CompletionCallbackWith0 = new CompletionCallbackWith(this.cOQ.cON, observableEmitter0);
                        this.cOM.getSerialNumber(componentDataRepository$CompletionCallbackWith0);
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Ll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.17 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.17(GimbalDataRepository gimbalDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.17.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.17 cOV;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.17.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.17 gimbalDataRepository$170, Gimbal gimbal0) {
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

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Lll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.16 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.16(GimbalDataRepository gimbalDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.16.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.16 cOU;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.16.1(Gimbal gimbal0) {
                        com.dji.industry.pilot.data.repository.GimbalDataRepository.16.this = gimbalDataRepository$160;
                        this.cOM = gimbal0;
                        super();
                    }

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Gimbal)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Llll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.15 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.15() {
                GimbalDataRepository.this = gimbalDataRepository0;
                super();
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.15.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.15 cOT;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.15.1(Gimbal gimbal0) {
                        com.dji.industry.pilot.data.repository.GimbalDataRepository.15.this = gimbalDataRepository$150;
                        this.cOM = gimbal0;
                        super();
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

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Lllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.14 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.14() {
                GimbalDataRepository.this = gimbalDataRepository0;
                super();
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {
                return Observable.create(new ObservableOnSubscribe(gimbal0) {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.14 cOS;

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                    }
                });
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Llllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.10 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.10(GimbalDataRepository gimbalDataRepository0) {
            }

            public GimbalStateModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalState gimbalState0) throws Exception {
                return AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gimbalState0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.GimbalDataRepository.11 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.11(GimbalDataRepository gimbalDataRepository0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.11.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.11 cOO;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.11.1(Gimbal gimbal0) {
                        com.dji.industry.pilot.data.repository.GimbalDataRepository.11.this = gimbalDataRepository$110;
                        this.cOM = gimbal0;
                        super();
                    }

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                        class com.dji.industry.pilot.data.repository.GimbalDataRepository.11.1.1 implements Callback {
                            final ObservableEmitter cBN;
                            final com.dji.industry.pilot.data.repository.GimbalDataRepository.11.1 cOP;

                            com.dji.industry.pilot.data.repository.GimbalDataRepository.11.1.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.11.1 gimbalDataRepository$11$10, ObservableEmitter observableEmitter0) {
                            }

                            @Override  // dji.common.gimbal.GimbalState$Callback
                            public void onUpdate(GimbalState gimbalState0) {
                                if(!this.cBN.isDisposed()) {
                                    this.cBN.onNext(gimbalState0);
                                    return;
                                }
                                this.cOP.cOM.setStateCallback(null);
                            }
                        }

                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Lllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.5 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.5(GimbalDataRepository gimbalDataRepository0) {
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Llllllll(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.4 implements Function {
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.4() {
                GimbalDataRepository.this = gimbalDataRepository0;
                super();
            }

            public Integer Uuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Lllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Llllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public boolean Lllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public boolean Llllllllllll(CameraIndex cameraIndex0) {
        Gimbal gimbal0 = this.Xxxxxxxx(cameraIndex0);
        return gimbal0 != null && (gimbal0.isConnected());
    }

    private static Integer Mmmmm(Object object0) throws Exception {
    }

    private static GimbalControlParametersAutoTuningState Mmmmmm(Object object0) throws Exception {
    }

    private static GimbalBalanceDetectionState Mmmmmmm(Object object0) throws Exception {
    }

    private static GimbalCoaxialityDetectionState Mmmmmmmm(Object object0) throws Exception {
    }

    private static Boolean Mmmmmmmmm(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public boolean Uuuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuuuuu(CameraIndex cameraIndex0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalKey.create("IsGimbalOnTopPosition", this.Xxxxxxxxxxx(cameraIndex0))).map(new Function() {
            final GimbalDataRepository cON;

            {
                GimbalDataRepository.this = gimbalDataRepository0;
                super();
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    private boolean Uuuuuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuuuuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuuuuuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuuuuuuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Uuuuuuuuuuuu(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
        Gimbal[] arr_gimbal = this.Xxxxxxxxx(cameraIndex0);
        return arr_gimbal == null || arr_gimbal.length == 0 ? Observable.just(Boolean.valueOf(false)) : Observable.fromArray(arr_gimbal).flatMap(new Function(v, cameraIndex0) {
            final CameraIndex cNx;
            final GimbalDataRepository cON;
            final int cPb;

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.3.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.3 cPc;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.3.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.3 gimbalDataRepository$30, Gimbal gimbal0) {
                    }

                    @Override  // io.reactivex.ObservableOnSubscribe
                    public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                        GimbalMode gimbalMode0 = GimbalMode.find(this.cPc.cPb);
                        if((GimbalDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cPc.cON, this.cPc.cNx)) && gimbalMode0 != GimbalMode.UNKNOWN) {
                            CompletionCallback componentDataRepository$CompletionCallback0 = new CompletionCallback(this.cPc.cON, observableEmitter0);
                            this.cOM.setMode(gimbalMode0, componentDataRepository$CompletionCallback0);
                            return;
                        }
                        observableEmitter0.onNext(Boolean.valueOf(false));
                        observableEmitter0.onComplete();
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.19 implements Function {
            final GimbalDataRepository cON;
            final boolean val$enabled;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.19(GimbalDataRepository gimbalDataRepository0, boolean z) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.19.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.19 cOW;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.19.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.19 gimbalDataRepository$190, Gimbal gimbal0) {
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

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.9 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final GimbalDataRepository cON;
            final Axis cPd;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.9(CameraIndex cameraIndex0, Axis axis0) {
                GimbalDataRepository.this = gimbalDataRepository0;
                this.cNx = cameraIndex0;
                this.cPd = axis0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.7 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final GimbalDataRepository cON;
            final Axis cPd;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.7(GimbalDataRepository gimbalDataRepository0, CameraIndex cameraIndex0, Axis axis0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Gimbal gimbal0 = GimbalDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cON, this.cNx);
                if(gimbal0 != null && (gimbal0.isConnected())) {
                    dji.common.gimbal.Axis axis0 = dji.common.gimbal.Axis.find(this.cPd.value());
                    GimbalKey gimbalKey0 = null;
                    int v = GimbalDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cON, this.cNx);
                    if(axis0 == dji.common.gimbal.Axis.PITCH) {
                        gimbalKey0 = GimbalKey.create("PitchControllerSmoothingFactor", v);
                    }
                    else if(axis0 == dji.common.gimbal.Axis.YAW) {
                        gimbalKey0 = GimbalKey.create("YawControllerSmoothingFactor", v);
                    }
                    GimbalDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cON, gimbalKey0);
                    gimbal0.getControllerSmoothingFactor(axis0, new CompletionCallbackWith(this.cON, observableEmitter0));
                    return;
                }
                observableEmitter0.onError(new UnavailableException(Gimbal.class));
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalDataRepository gimbalDataRepository0, CameraIndex cameraIndex0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0, int v) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, float f, float f1) {
        if(!this.Uuuuuuuu(cameraIndex0)) {
            return;
        }
        Gimbal gimbal0 = this.Xxxxxxxx(cameraIndex0);
        if(gimbal0 != null) {
            gimbal0.rotate(new Builder().mode(RotationMode.SPEED).yaw(f).pitch(f1).roll(3.402823E+38f).build(), null);
        }
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0) {
        if(axis0 == Axis.YAW) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, CapabilityKey.YAW_MOTOR_CONTROL_STIFFNESS);
        }
        if(axis0 == Axis.PITCH) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, CapabilityKey.PITCH_MOTOR_CONTROL_STIFFNESS);
        }
        return axis0 == Axis.ROLL ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, CapabilityKey.PITCH_MOTOR_CONTROL_STIFFNESS) : false;
    }

    static Gimbal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalDataRepository gimbalDataRepository0, CameraIndex cameraIndex0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, float f, float f1) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.2 implements Function {
            final GimbalDataRepository cON;
            final float cOX;
            final float cOY;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.2(GimbalDataRepository gimbalDataRepository0, float f, float f1) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) throws Exception {

                class com.dji.industry.pilot.data.repository.GimbalDataRepository.2.1 implements ObservableOnSubscribe {
                    final Gimbal cOM;
                    final com.dji.industry.pilot.data.repository.GimbalDataRepository.2 cOZ;

                    com.dji.industry.pilot.data.repository.GimbalDataRepository.2.1(com.dji.industry.pilot.data.repository.GimbalDataRepository.2 gimbalDataRepository$20, Gimbal gimbal0) {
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

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0, int v) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.8 implements ObservableOnSubscribe {
            final Gimbal cOM;
            final GimbalDataRepository cON;
            final Axis cPd;
            final int cPf;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.8(GimbalDataRepository gimbalDataRepository0, Axis axis0, Gimbal gimbal0, int v) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0) {
    }

    private static GimbalAdjustState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAdjustState gimbalAdjustState0, GimbalBalanceDetectionState gimbalBalanceDetectionState0) throws Exception {
    }

    private static GimbalAdjustState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAdjustState gimbalAdjustState0, GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0) throws Exception {
    }

    private static GimbalAdjustState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAdjustState gimbalAdjustState0, GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0) throws Exception {
    }

    private static GimbalAutoCalibrationState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAutoCalibrationState gimbalAutoCalibrationState0, Integer integer0, Boolean boolean0, Boolean boolean1) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.1 implements ObservableOnSubscribe {
            final Gimbal cOM;
            final GimbalDataRepository cON;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.1(Gimbal gimbal0) {
                GimbalDataRepository.this = gimbalDataRepository0;
                this.cOM = gimbal0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Gimbal gimbal0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalDataRepository gimbalDataRepository0, DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0, int v, int v1, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Gimbal gimbal0, ObservableEmitter observableEmitter0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalDataRepository gimbalDataRepository0, CameraIndex cameraIndex0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CapabilityKey capabilityKey0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0, int v) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.6 implements ObservableOnSubscribe {
            final Gimbal cOM;
            final GimbalDataRepository cON;
            final Axis cPd;
            final int cPe;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.6(Axis axis0, Gimbal gimbal0, int v) {
                GimbalDataRepository.this = gimbalDataRepository0;
                this.cPd = axis0;
                this.cOM = gimbal0;
                this.cPe = v;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Axis axis0) {
    }

    private Gimbal Xxxxxxxx(CameraIndex cameraIndex0) {
    }

    private Gimbal[] Xxxxxxxxx(CameraIndex cameraIndex0) {
    }

    private Observable Xxxxxxxxxx(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.GimbalDataRepository.20 implements ObservableOnSubscribe {
            final GimbalDataRepository cON;
            final CameraIndex cPa;

            com.dji.industry.pilot.data.repository.GimbalDataRepository.20(GimbalDataRepository gimbalDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Gimbal gimbal0 = GimbalDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cON, this.cPa);
                if(gimbal0 != null && (gimbal0.isConnected())) {
                    observableEmitter0.onNext(gimbal0);
                    return;
                }
                observableEmitter0.onError(new UnavailableException(Gimbal.class));
            }
        }

    }

    private int Xxxxxxxxxxx(CameraIndex cameraIndex0) {
        return cameraIndex0 == null ? CameraIndex.CAMERA_1.gimbalIndex() : cameraIndex0.gimbalIndex();
    }

    @Override  // com.dji.industry.pilot.domain.repository.GimbalRepository
    public List afH() {
    }

    public static Gimbal getGimbal() {
    }

    public static List getGimbals() {
    }

    private CameraIndex kS(int v) {
    }

    public static Boolean lambda$-ArQC4kI8Lwaqwqdg4vaMr1TMJk(Object object0) {
    }

    public static void lambda$03cvFzShQrPQjCiWbMQIOsoY3xI(GimbalDataRepository gimbalDataRepository0, Gimbal gimbal0, int v, int v1, ObservableEmitter observableEmitter0) {
    }

    public static GimbalCoaxialityDetectionState lambda$0r0S9zD3rZU9_8ogOJPEQQVnP78(Object object0) {
    }

    public static ObservableSource lambda$3oFEORaGVickUYEVwNMROGyiMB0(GimbalDataRepository gimbalDataRepository0, Gimbal gimbal0) {
    }

    public static void lambda$6zyCNMA3DdkjsNbjiTZoT3YH4sM(GimbalDataRepository gimbalDataRepository0, Gimbal gimbal0, ObservableEmitter observableEmitter0) {
    }

    public static Integer lambda$8dva61YNlWpOge8LAai4iHrhLSU(Object object0) {
    }

    public static GimbalBalanceDetectionState lambda$F60hBjM6NxEGPDnqpWEFic03T9o(Object object0) {
    }

    public static GimbalAdjustState lambda$HAKQ5IKIAJXY6W4tnFulNh_49t4(GimbalAdjustState gimbalAdjustState0, GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0) {
    }

    public static void lambda$IIS1fiUsHysu288jISMBrkkxZdE(GimbalDataRepository gimbalDataRepository0, Gimbal gimbal0, ObservableEmitter observableEmitter0) {
        gimbalDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gimbal0, observableEmitter0);
    }

    public static GimbalControlParametersAutoTuningState lambda$KdQfxiZoCgCN2UAMUFxrTZVSXcA(Object object0) {
        return (GimbalControlParametersAutoTuningState)object0;
    }

    public static GimbalAdjustState lambda$O7JqT4myq0YnN0PYNohw6yKJnJo(GimbalAdjustState gimbalAdjustState0, GimbalBalanceDetectionState gimbalBalanceDetectionState0) {
        return GimbalDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gimbalAdjustState0, gimbalBalanceDetectionState0);
    }

    public static Boolean lambda$gTwHqim6mnU-ln9aDGawHynIqkY(Object object0, Object object1, Object object2) {
    }

    public static GimbalAutoCalibrationState lambda$m2LqvzL5_zm5Le-DaQNyJq-JWlA(GimbalAutoCalibrationState gimbalAutoCalibrationState0, Integer integer0, Boolean boolean0, Boolean boolean1) {
    }

    public static ObservableSource lambda$uik93Udk40qwIdRyHHX3bGjksEo(GimbalDataRepository gimbalDataRepository0, int v, int v1, Gimbal gimbal0) {
    }

    private void removeKey(DJIKey dJIKey0) {
    }
}

