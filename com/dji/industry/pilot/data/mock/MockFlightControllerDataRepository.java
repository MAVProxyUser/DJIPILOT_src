package com.dji.industry.pilot.data.mock;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.domain.event.OSDEvent;
import com.hwangjr.rxbus.RxBus;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.RTKState.Builder;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.common.flightcontroller.adsb.AirSenseWarningLevel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;

public class MockFlightControllerDataRepository extends FlightControllerDataRepository {
    boolean cKS;
    AirSenseAirplaneState[] cKT;
    boolean cKU;

    public MockFlightControllerDataRepository(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, CameraStreamRepository cameraStreamRepository0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightControllerDataRepository
    public Observable UW() {

        class com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.2 implements ObservableOnSubscribe {
            private int cBU;
            private int cBV;
            final MockFlightControllerDataRepository cKV;
            private float heading;

            com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.2() {
                MockFlightControllerDataRepository.this = mockFlightControllerDataRepository0;
                super();
                this.cBU = 10000;
                this.heading = 180.0f;
                this.cBV = 1;
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightControllerDataRepository
    public Observable Zj() {

        class com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.1 implements ObservableOnSubscribe {
            final MockFlightControllerDataRepository cKV;

            com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.1() {
                MockFlightControllerDataRepository.this = mockFlightControllerDataRepository0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightControllerDataRepository
    public Observable Zk() {

        class com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.3 implements ObservableOnSubscribe {
            final MockFlightControllerDataRepository cKV;
            final AirSenseWarningLevel[] cKW;

            com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.3(AirSenseWarningLevel[] arr_airSenseWarningLevel) {
                MockFlightControllerDataRepository.this = mockFlightControllerDataRepository0;
                this.cKW = arr_airSenseWarningLevel;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.3.1 implements Consumer {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.3 cKX;
                    int index;

                    com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.3.1(com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.3 mockFlightControllerDataRepository$30, ObservableEmitter observableEmitter0) {
                    }

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightControllerDataRepository
    public Observable Zl() {

        class com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.4 implements ObservableOnSubscribe {
            final MockFlightControllerDataRepository cKV;
            OSDEvent cKY;
            float distance;
            float height;
            float speed;

            com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.4(MockFlightControllerDataRepository mockFlightControllerDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                while(!observableEmitter0.isDisposed()) {
                    this.cKY.setDistance(this.distance);
                    this.cKY.setAltitude(this.height);
                    this.cKY.setVelocityY(this.speed);
                    ++this.distance;
                    ++this.height;
                    this.speed += 2.0f;
                    RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("drone_osd_changed", this.cKY);
                    LogUtil.d(("getUpdateSystemStateCallback " + this.cKY), new Object[0]);
                    Thread.sleep(100L);
                }
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightControllerDataRepository
    public Observable Zm() {

        class com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.5 implements ObservableOnSubscribe {
            final MockFlightControllerDataRepository cKV;

            com.dji.industry.pilot.data.mock.MockFlightControllerDataRepository.5() {
                MockFlightControllerDataRepository.this = mockFlightControllerDataRepository0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Thread.sleep(2000L);
                Builder rTKState$Builder0 = new Builder();
                rTKState$Builder0.error(DJIFlightControllerError.RTK_CANNOT_START);
                observableEmitter0.onNext(rTKState$Builder0.build());
                Thread.sleep(4000L);
                rTKState$Builder0.error(DJIFlightControllerError.RTK_CONNECTION_BROKEN);
                observableEmitter0.onNext(rTKState$Builder0.build());
                Thread.sleep(4000L);
                rTKState$Builder0.error(null);
                MockFlightControllerDataRepository.this.cKU = true;
                observableEmitter0.onNext(rTKState$Builder0.build());
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightControllerDataRepository
    public boolean isRTKConnected() {
    }
}

