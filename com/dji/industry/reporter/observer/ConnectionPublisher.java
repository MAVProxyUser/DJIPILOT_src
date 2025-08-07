package com.dji.industry.reporter.observer;

import com.dji.industry.reporter.model.PayloadIndex;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.sdksharedlib.extension.KeyHelper;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import org.reactivestreams.Publisher;

public class ConnectionPublisher {
    static final class Holder {
        private static final ConnectionPublisher gRK;

        static {
            Holder.gRK = new ConnectionPublisher();
        }

        static ConnectionPublisher bRp() {
        }
    }

    private CompositeDisposable cCd;
    private final BehaviorSubject gRF;
    private final BehaviorSubject gRG;
    private final BehaviorSubject gRH;
    private final BehaviorSubject gRI;
    private final BehaviorSubject gRJ;

    private static Publisher Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? KeyObserve.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getCameraKey(PayloadIndex.az(1, v), "CameraType")).fF(CameraType.OTHER).Kkkkkkk(-..Lambda.ConnectionPublisher.QY17MUjnceM8AH2Ulg1XAsZag7A.INSTANCE).ehz() : Flowable.fv(boolean0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorSubject behaviorSubject0, Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorSubject behaviorSubject0, Boolean boolean0) throws Exception {
        int v = 2;
        if(!boolean0.booleanValue() && ((int)(((Integer)behaviorSubject0.getValue()))) != 2) {
            return;
        }
        if(!boolean0.booleanValue()) {
            v = 0;
        }
        behaviorSubject0.onNext(Integer.valueOf(v));
    }

    public Observable bRn() {
    }

    public Observable bRo() {
        return this.gRJ.distinctUntilChanged();
    }

    private static Boolean dY(Object object0) throws Exception {
    }

    private static Boolean dZ(Object object0) throws Exception {
    }

    public void destroy() {
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
        }
    }

    private static Boolean ea(Object object0) throws Exception {
        return (Boolean)object0;
    }

    private static Boolean eb(Object object0) throws Exception {
    }

    private static Boolean ec(Object object0) throws Exception {
    }

    public static ConnectionPublisher getInstance() {
    }

    public void init() {
    }

    public static Boolean lambda$2srSEhMytNw2yobgZKMQ8Cazp30(Object object0) {
    }

    public static Boolean lambda$7IdfKldmXQWnkYIgr6HbDAH_E8k(Object object0) {
    }

    public static Boolean lambda$QY17MUjnceM8AH2Ulg1XAsZag7A(Object object0) {
    }

    public static Boolean lambda$ddq4G6SHSbZeTyffQSBDelZEL1Y(Object object0) {
    }

    public static void lambda$mvHPu6GCXEDOr59KM5Qrum7XwdQ(BehaviorSubject behaviorSubject0, Boolean boolean0) {
    }

    public static Boolean lambda$nv3DTXjgIlYTmqLb1fsX1TFX4p0(Object object0) {
    }

    public static void lambda$t6-9pfB7oq94uKPKdqOdcUAFvUk(BehaviorSubject behaviorSubject0, Boolean boolean0) {
        ConnectionPublisher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(behaviorSubject0, boolean0);
    }

    public static Publisher lambda$yjyds6GlHSD8q7kteikLQnQqqdA(int v, Boolean boolean0) {
    }

    private void xZ(int v) {
    }

    public Observable ya(int v) {
    }
}

