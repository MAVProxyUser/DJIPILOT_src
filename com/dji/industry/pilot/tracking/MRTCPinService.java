package com.dji.industry.pilot.tracking;

import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.airlink.PhysicalSource;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import djimrtc.natives.model.MRTCRealTimeTargetPointInfos.Builder;
import djimrtc.natives.model.MRTCRealTimeTargetPointInfos;
import djimrtc.natives.model.UtcTime;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MRTCPinService {
    private static final String TAG;
    private CompositeDisposable cCd;
    private TrackingLiveStreamModel gon;
    private Float goo;
    private static final MRTCPinService gop;
    private KeyListener goq;

    static {
    }

    private MRTCPinService() {
        this.cCd = new CompositeDisposable();
        this.gon = new TrackingLiveStreamModel();
        this.goq = new -..Lambda.MRTCPinService.cG-0Y2HPhJUyKYLZlQ2Vj0NAZks(this);
    }

    private void Illlllll(Long long0) throws Exception {
    }

    private PhysicalSource Oooooooo(CameraIndex cameraIndex0) {
    }

    private void Wwwwwwwwwww(Object object0, Object object1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void bDi() {
        Disposable disposable0 = Observable.interval(500L, TimeUnit.MILLISECONDS).observeOn(Schedulers.ekL()).subscribe(new -..Lambda.MRTCPinService.-TrZmJERkpIlhiVbHJDTq080vSc(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private List bDj() {
    }

    private float bDk() {
    }

    private MRTCRealTimeTargetPointInfos cp(List list0) {
        Builder mRTCRealTimeTargetPointInfos$Builder0 = new Builder();
        mRTCRealTimeTargetPointInfos$Builder0.setTargetPoints(this.cq(list0));
        mRTCRealTimeTargetPointInfos$Builder0.setUtcTime(new UtcTime(System.currentTimeMillis()));
        mRTCRealTimeTargetPointInfos$Builder0.setSource("DJI Pilot APP");
        return mRTCRealTimeTargetPointInfos$Builder0.build();
    }

    private List cq(List list0) {
        List list1 = new ArrayList();
        int v = 0;
        for(Object object0: list0) {
            djimrtc.natives.model.RealTimeTargetPoint.Builder realTimeTargetPoint$Builder0 = new djimrtc.natives.model.RealTimeTargetPoint.Builder();
            realTimeTargetPoint$Builder0.setIndex(v);
            realTimeTargetPoint$Builder0.setType(((MRTCPoint)object0).getType());
            realTimeTargetPoint$Builder0.setLatitude(((MRTCPoint)object0).getLatitude());
            realTimeTargetPoint$Builder0.setLongitude(((MRTCPoint)object0).getLongitude());
            realTimeTargetPoint$Builder0.setEllipsoidAltitude(((MRTCPoint)object0).bvm());
            realTimeTargetPoint$Builder0.setRelativeAltitude(((MRTCPoint)object0).getAltitude());
            realTimeTargetPoint$Builder0.setVideoStreamWindowX(((MRTCPoint)object0).bDl());
            realTimeTargetPoint$Builder0.setVideoStreamWindowY(((MRTCPoint)object0).bDm());
            list1.add(realTimeTargetPoint$Builder0.build());
            ++v;
        }
        return list1;
    }

    public static MRTCPinService getInstance() {
        return MRTCPinService.gop;
    }

    public static void lambda$-TrZmJERkpIlhiVbHJDTq080vSc(MRTCPinService mRTCPinService0, Long long0) {
    }

    public static void lambda$cG-0Y2HPhJUyKYLZlQ2Vj0NAZks(MRTCPinService mRTCPinService0, Object object0, Object object1) {
    }

    public void start() {
    }

    public void stop() {
        this.cCd.dispose();
        this.gon.onStop();
        KeyManager.getInstance().removeListener(this.goq);
    }
}

