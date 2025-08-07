package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.data.repository.mapper.AircraftDataMapper;
import com.dji.industry.pilot.data.service.AircraftService;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.LogicMessage;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import dji.internal.logics.CompassLogic.CompassEvent;
import dji.internal.logics.IMULogic.IMUEvent;
import dji.internal.logics.Message;
import dji.sdk.base.DJIDiagnostics.DiagnosticsInformationCallback;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;

public class AircraftDataRepository extends ComponentDataRepository implements AircraftRepository, DiagnosticsInformationCallback {
    private List cNg;

    private static AircraftModel OO0(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public boolean acg() {
        return AircraftService.aiR();
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public Observable ach() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public String aci() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public AircraftModel acj() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public Observable ack() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public Observable acl() {

        class com.dji.industry.pilot.data.repository.AircraftDataRepository.1 implements Function {
            final AircraftDataRepository cNh;

            com.dji.industry.pilot.data.repository.AircraftDataRepository.1() {
                AircraftDataRepository.this = aircraftDataRepository0;
                super();
            }

            public LogicMessage Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) throws Exception {
                return AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.AircraftDataRepository.2 implements ObservableOnSubscribe {
            final AircraftDataRepository cNh;

            com.dji.industry.pilot.data.repository.AircraftDataRepository.2() {
                AircraftDataRepository.this = aircraftDataRepository0;
                super();
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscription subscription0) throws Exception {
            }

            public static void lambda$-JZuNA9Zp9V0AJNRf9YW6Bp0kCo(Subscription subscription0) {
                com.dji.industry.pilot.data.repository.AircraftDataRepository.2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscription0);
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.AircraftDataRepository.2.1 implements Action1 {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.AircraftDataRepository.2 cNi;

                    com.dji.industry.pilot.data.repository.AircraftDataRepository.2.1(com.dji.industry.pilot.data.repository.AircraftDataRepository.2 aircraftDataRepository$20, ObservableEmitter observableEmitter0) {
                    }

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUEvent iMULogic$IMUEvent0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public Observable acm() {

        class com.dji.industry.pilot.data.repository.AircraftDataRepository.3 implements Function {
            final AircraftDataRepository cNh;

            com.dji.industry.pilot.data.repository.AircraftDataRepository.3(AircraftDataRepository aircraftDataRepository0) {
            }

            public LogicMessage Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) throws Exception {
                return AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.AircraftDataRepository.4 implements ObservableOnSubscribe {
            final AircraftDataRepository cNh;

            com.dji.industry.pilot.data.repository.AircraftDataRepository.4(AircraftDataRepository aircraftDataRepository0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscription subscription0) throws Exception {
            }

            public static void lambda$-rgwDCS8gNSnu7rev6lH4o0EO9o(Subscription subscription0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.AircraftDataRepository.4.1 implements Action1 {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.AircraftDataRepository.4 cNj;

                    com.dji.industry.pilot.data.repository.AircraftDataRepository.4.1(com.dji.industry.pilot.data.repository.AircraftDataRepository.4 aircraftDataRepository$40, ObservableEmitter observableEmitter0) {
                    }

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassEvent compassLogic$CompassEvent0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public void acn() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public Observable aco() {

        class com.dji.industry.pilot.data.repository.AircraftDataRepository.5 implements Function {
            final AircraftDataRepository cNh;

            com.dji.industry.pilot.data.repository.AircraftDataRepository.5(AircraftDataRepository aircraftDataRepository0) {
            }

            public ObservableSource apply(Observable observable0) throws Exception {

                class com.dji.industry.pilot.data.repository.AircraftDataRepository.5.1 implements Function {
                    final com.dji.industry.pilot.data.repository.AircraftDataRepository.5 cNk;

                    com.dji.industry.pilot.data.repository.AircraftDataRepository.5.1(com.dji.industry.pilot.data.repository.AircraftDataRepository.5 aircraftDataRepository$50) {
                    }

                    public ObservableSource Kkkkkk(Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                        return this.Kkkkkk(((Integer)object0));
                    }
                }


                class com.dji.industry.pilot.data.repository.AircraftDataRepository.5.2 implements BiFunction {
                    final com.dji.industry.pilot.data.repository.AircraftDataRepository.5 cNk;

                    com.dji.industry.pilot.data.repository.AircraftDataRepository.5.2(com.dji.industry.pilot.data.repository.AircraftDataRepository.5 aircraftDataRepository$50) {
                    }

                    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.BiFunction
                    public Object apply(Object object0, Object object1) throws Exception {
                    }
                }


                class com.dji.industry.pilot.data.repository.AircraftDataRepository.5.3 implements Predicate {
                    final com.dji.industry.pilot.data.repository.AircraftDataRepository.5 cNk;

                    com.dji.industry.pilot.data.repository.AircraftDataRepository.5.3(com.dji.industry.pilot.data.repository.AircraftDataRepository.5 aircraftDataRepository$50) {
                    }

                    public boolean Wwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Predicate
                    public boolean test(Object object0) throws Exception {
                        return this.Wwwwwwwwwwwwwwwwwww(((Throwable)object0));
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.AircraftDataRepository.6 implements ObservableOnSubscribe {
            final AircraftDataRepository cNh;

            com.dji.industry.pilot.data.repository.AircraftDataRepository.6(AircraftDataRepository aircraftDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public boolean acp() {
    }

    private boolean acq() {
        AircraftModel aircraftModel0 = this.acj();
        return aircraftModel0 != AircraftModel.UNKNOWN_AIRCRAFT && aircraftModel0 != AircraftModel.UNKNOWN_HANDHELD && (aircraftModel0 == AircraftModel.M200 || aircraftModel0 == AircraftModel.M210 || aircraftModel0 == AircraftModel.M210RTK);
    }

    private boolean acr() {
    }

    private boolean acs() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.AircraftRepository
    public boolean act() {
    }

    public boolean acu() {
    }

    private String getVersion() {
    }

    public static AircraftModel lambda$NWVb-Hj0cPjwx160DSpKAdoJJV0(Object object0) {
    }

    @Override  // dji.sdk.base.DJIDiagnostics$DiagnosticsInformationCallback
    public void onUpdate(List list0) {
    }
}

