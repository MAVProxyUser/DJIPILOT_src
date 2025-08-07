package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import dji.common.flightcontroller.VisionControlState;
import dji.keysdk.FlightControllerKey;
import dji.sdk.flightcontroller.FlightAssistant;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

public class PerceptionDataRepository extends ComponentDataRepository implements PerceptionRepository {
    private static void Wwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private FlightAssistant Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, FlightAssistant flightAssistant0, VisionControlState visionControlState0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable afU() {
        return Observable.create(new ObservableOnSubscribe() {
            final PerceptionDataRepository cPM;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                FlightAssistant flightAssistant0 = this.cPM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightAssistant0 != null) {
                    flightAssistant0.getCollisionAvoidanceEnabled(new CompletionCallbackWith(this.cPM, observableEmitter0));
                }
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable afV() {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.2 implements Function {
            final PerceptionDataRepository cPM;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.2(PerceptionDataRepository perceptionDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
                return (Boolean)object0;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable afW() {
        return Observable.create(new ObservableOnSubscribe() {
            final PerceptionDataRepository cPM;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable afX() {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.6 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.6() {
                PerceptionDataRepository.this = perceptionDataRepository0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable afY() {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.8 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.8(PerceptionDataRepository perceptionDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                FlightAssistant flightAssistant0 = this.cPM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightAssistant0 != null) {
                    flightAssistant0.getVisionAssistedPositioningEnabled(new CompletionCallbackWith(this.cPM, observableEmitter0));
                }
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable afZ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerKey.createFlightAssistantKey("VisionPositioningEnabled")).map(new Function() {
            final PerceptionDataRepository cPM;

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable aga() {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.11 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.11(PerceptionDataRepository perceptionDataRepository0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable agb() {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.12 implements Function {
            final PerceptionDataRepository cPM;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.12(PerceptionDataRepository perceptionDataRepository0) {
            }

            public Boolean Uuuuuuuuuu(Object object0) throws Exception {
                return (Boolean)object0;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable agc() {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.14 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.14() {
                PerceptionDataRepository.this = perceptionDataRepository0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                FlightAssistant flightAssistant0 = PerceptionDataRepository.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightAssistant0 != null) {
                    flightAssistant0.getUpwardVisionObstacleAvoidanceEnabled(new CompletionCallbackWith(PerceptionDataRepository.this, observableEmitter0));
                }
            }
        }

    }

    public Observable agd() {
    }

    public Observable age() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable bA(boolean z) {
        return Observable.create(new ObservableOnSubscribe(z) {
            final PerceptionDataRepository cPM;
            final boolean cPN;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable bB(boolean z) {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.15 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;
            final boolean cPN;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.15(boolean z) {
                PerceptionDataRepository.this = perceptionDataRepository0;
                this.cPN = z;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable bw(boolean z) {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.3 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;
            final boolean cPN;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.3(PerceptionDataRepository perceptionDataRepository0, boolean z) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable bx(boolean z) {
        return Observable.create(new ObservableOnSubscribe(z) {
            final PerceptionDataRepository cPM;
            final boolean cPN;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable by(boolean z) {

        class com.dji.industry.pilot.data.repository.PerceptionDataRepository.7 implements ObservableOnSubscribe {
            final PerceptionDataRepository cPM;
            final boolean cPN;

            com.dji.industry.pilot.data.repository.PerceptionDataRepository.7(PerceptionDataRepository perceptionDataRepository0, boolean z) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.PerceptionRepository
    public Observable bz(boolean z) {
        return Observable.create(new ObservableOnSubscribe(z) {
            final PerceptionDataRepository cPM;
            final boolean cPN;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                FlightAssistant flightAssistant0 = this.cPM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
                if(flightAssistant0 != null) {
                    CompletionCallback componentDataRepository$CompletionCallback0 = new CompletionCallback(this.cPM, observableEmitter0);
                    flightAssistant0.setVisionAssistedPositioningEnabled(this.cPN, componentDataRepository$CompletionCallback0);
                }
            }
        }).subscribeOn(Schedulers.ekL());
    }

    public static void lambda$-MhWkwg1DBsv0u7WsMmHvN83UUs(ObservableEmitter observableEmitter0, FlightAssistant flightAssistant0, VisionControlState visionControlState0) {
    }

    public static void lambda$bY7y6Omdn3GBRGrtfdsxbzYrUIU(ObservableEmitter observableEmitter0) {
    }
}

