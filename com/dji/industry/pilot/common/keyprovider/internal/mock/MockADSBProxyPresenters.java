package com.dji.industry.pilot.common.keyprovider.internal.mock;

import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.internal.ProxyPresenters;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.common.flightcontroller.adsb.AirSenseDirection;
import dji.common.flightcontroller.adsb.AirSenseWarningLevel;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;

public class MockADSBProxyPresenters extends ProxyPresenters {
    private DJIKey cBR;
    private DJIKey cBS;
    Builder cBT;
    CompositeDisposable mCompositeDisposable;

    public MockADSBProxyPresenters(Builder keyModel$Builder0) {
        super(keyModel$Builder0);
        this.cBT = keyModel$Builder0;
    }

    public Observable UW() {

        class com.dji.industry.pilot.common.keyprovider.internal.mock.MockADSBProxyPresenters.1 implements ObservableOnSubscribe {
            private int cBU;
            private int cBV;
            final MockADSBProxyPresenters cBW;
            private float heading;

            com.dji.industry.pilot.common.keyprovider.internal.mock.MockADSBProxyPresenters.1(MockADSBProxyPresenters mockADSBProxyPresenters0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                while(!observableEmitter0.isDisposed()) {
                    Thread.sleep(500L);
                    this.cBU += -20;
                    this.heading = (this.heading + 10.0f) % 360.0f;
                    this.cBV = (this.cBV + 1) % (AirSenseWarningLevel.values().length - 1);
                    dji.common.flightcontroller.adsb.AirSenseAirplaneState.Builder airSenseAirplaneState$Builder0 = new dji.common.flightcontroller.adsb.AirSenseAirplaneState.Builder();
                    dji.common.flightcontroller.adsb.AirSenseAirplaneState.Builder airSenseAirplaneState$Builder1 = airSenseAirplaneState$Builder0.distance(this.cBU).code("test1");
                    AirSenseWarningLevel[] arr_airSenseWarningLevel = AirSenseWarningLevel.values();
                    AirSenseAirplaneState airSenseAirplaneState0 = airSenseAirplaneState$Builder1.warningLevel(arr_airSenseWarningLevel[this.cBV]).relativeDirection(AirSenseDirection.NORTH).heading(this.heading).build();
                    AirSenseAirplaneState airSenseAirplaneState1 = airSenseAirplaneState$Builder0.distance(this.cBU).code("test2").warningLevel(AirSenseWarningLevel.LEVEL_2).relativeDirection(AirSenseDirection.NORTH_WEST).heading(90.0f).build();
                    AirSenseAirplaneState airSenseAirplaneState2 = airSenseAirplaneState$Builder0.distance(this.cBU).code("test3").warningLevel(AirSenseWarningLevel.LEVEL_3).relativeDirection(AirSenseDirection.WEST).build();
                    AirSenseAirplaneState airSenseAirplaneState3 = airSenseAirplaneState$Builder0.distance(this.cBU).code("test4").warningLevel(AirSenseWarningLevel.LEVEL_4).relativeDirection(AirSenseDirection.SOUTH_WEST).build();
                    AirSenseAirplaneState airSenseAirplaneState4 = airSenseAirplaneState$Builder0.distance(26000).code("test5").warningLevel(AirSenseWarningLevel.LEVEL_1).relativeDirection(AirSenseDirection.SOUTH).build();
                    AirSenseAirplaneState airSenseAirplaneState5 = airSenseAirplaneState$Builder0.distance(26000).code("test6").warningLevel(AirSenseWarningLevel.LEVEL_2).relativeDirection(AirSenseDirection.SOUTH_EAST).build();
                    AirSenseAirplaneState airSenseAirplaneState6 = airSenseAirplaneState$Builder0.distance(111000).code("test7").warningLevel(AirSenseWarningLevel.LEVEL_3).relativeDirection(AirSenseDirection.EAST).build();
                    AirSenseAirplaneState airSenseAirplaneState7 = airSenseAirplaneState$Builder0.distance(26000).code("test8").warningLevel(AirSenseWarningLevel.LEVEL_4).relativeDirection(AirSenseDirection.NORTH_EAST).build();
                    if(observableEmitter0.isDisposed()) {
                        continue;
                    }
                    if((this.heading > 180.0f)) {
                        observableEmitter0.onNext(new AirSenseAirplaneState[]{airSenseAirplaneState0, airSenseAirplaneState1, airSenseAirplaneState2, airSenseAirplaneState3});
                        continue;
                    }
                    observableEmitter0.onNext(new AirSenseAirplaneState[]{airSenseAirplaneState0, airSenseAirplaneState1, airSenseAirplaneState2, airSenseAirplaneState3, airSenseAirplaneState4, airSenseAirplaneState5, airSenseAirplaneState6, airSenseAirplaneState7});
                }
            }
        }

    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private AirSenseAirplaneState[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState[] arr_airSenseAirplaneState) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState[] arr_airSenseAirplaneState) throws Exception {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.internal.ProxyPresenters
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    public static AirSenseAirplaneState[] lambda$B82yum-1dEZCgcSzt1FK7xnIu8k(MockADSBProxyPresenters mockADSBProxyPresenters0, AirSenseAirplaneState[] arr_airSenseAirplaneState) {
    }

    public static Boolean lambda$Ltc9Ocm29tZRp-9meLRg4lqe-oI(MockADSBProxyPresenters mockADSBProxyPresenters0, Boolean boolean0) {
        return mockADSBProxyPresenters0.Wwwwwwwwwwwwwwwwwwwwwwwww(boolean0);
    }

    public static void lambda$XOEnR-b3XTIvJrwi5Qs8Bh2SygI(MockADSBProxyPresenters mockADSBProxyPresenters0, AirSenseAirplaneState[] arr_airSenseAirplaneState) {
    }

    public static void lambda$zxB0ZaJNqOMj9WJqqnrdGiH7g3U(MockADSBProxyPresenters mockADSBProxyPresenters0, Boolean boolean0) {
        mockADSBProxyPresenters0.Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean0);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.internal.ProxyPresenters
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.internal.ProxyPresenters
    public void onStop() {
    }
}

