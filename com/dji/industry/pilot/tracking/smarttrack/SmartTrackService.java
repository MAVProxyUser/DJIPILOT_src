package com.dji.industry.pilot.tracking.smarttrack;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Location3D;
import dji.common.flightcontroller.flightassistant.SmartTrackInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.flightcontroller.flightassistant.SmartTrackTrackInfo;
import dji.keysdk.DJIKey;
import dji.sdk.mission.smarttrack.SmartTrackOperator;
import dji.sdk.mission.smarttrack.SmartTrackOperatorListener;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collections;
import java.util.List;

public class SmartTrackService {
    static final class LazyHolder {
        private static final SmartTrackService grg;

        static {
        }
    }

    private static final String TAG;
    private KeyPresenter drg;
    private Location3D gpK;
    private Float gpR;
    private SmartTrackOperator gqV;
    private BehaviorSubject gqW;
    private BehaviorSubject gqX;
    private BehaviorSubject gqY;
    private BehaviorSubject gqZ;
    private BehaviorSubject gra;
    private SmartTrackInfo grb;
    private SmartTrackTrackInfo grc;
    private SmartTrackReporter grd;

    public SmartTrackService() {
        this.grd = new SmartTrackReporter();
        this.gpK = new Location3D(NaN, NaN);
        this.gqW = BehaviorSubject.ekQ();
        this.gqX = BehaviorSubject.ekQ();
        this.gqY = BehaviorSubject.ekQ();
        this.gqZ = BehaviorSubject.ekQ();
        this.gra = BehaviorSubject.ekQ();
        this.gqV = new SmartTrackOperator();
        this.gqV.addListener(new SmartTrackOperatorListener() {
            List gre;
            final SmartTrackService grf;

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) {
            }

            private void cA(List list0) {
            }

            public static void lambda$u3egwwtR3Y7XD2AJiNIZwcRoTlw(com.dji.industry.pilot.tracking.smarttrack.SmartTrackService.1 smartTrackService$10, SmartTrackInfo smartTrackInfo0) {
                smartTrackService$10.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackInfo0);
            }

            public static void lambda$wZWlYBKR7fa2NNSVBxg-q7F9fAk(com.dji.industry.pilot.tracking.smarttrack.SmartTrackService.1 smartTrackService$10, List list0) {
            }

            @Override  // dji.sdk.mission.smarttrack.SmartTrackOperatorListener
            public void onInfoUpdate(SmartTrackInfo smartTrackInfo0) {
                Schedulers.ekL().Wwwwwwwwwwwwww(new -..Lambda.SmartTrackService.1.u3egwwtR3Y7XD2AJiNIZwcRoTlw(this, smartTrackInfo0));
            }

            @Override  // dji.sdk.mission.smarttrack.SmartTrackOperatorListener
            public void onTargetInfoUpdate(List list0) {
            }
        });
        this.bEP();
    }

    private CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) {
        LogUtil.d("SmartTrack", "SmartTrackInfo{state=null, mode=null, isHandlingCommand=false, isControllingDrone=false, isControllingPayload0=false, isControllingPayload1=false, isControllingPayload2=false, maxEquivalentFocalLength=0, minEquivalentFocalLength=0, desiredCircleRadius=0, maxCircleRadius=0, minCircleRadius=0, desiredCircleVelocity=0, maxCircleVelocity=0}");
        this.grb = smartTrackInfo0;
        this.gqZ.onNext(this.grb);
        this.gra.onNext(this.grb.getState());
        if(this.grb.getState() == SmartTrackState.SPOTLIGHT && !this.bEO()) {
            CameraIndex cameraIndex0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackInfo0);
            this.grd.ab(cameraIndex0);
        }
        if(this.grb.getState() == SmartTrackState.STAND_BY || this.grb.getState() == SmartTrackState.UNKNOWN) {
            LogUtil.saveLog("SmartTrack", "abnormal state, add empty list, state: " + this.grb.getState());
            this.cz(Collections.emptyList());
            this.grd.bEE();
        }
    }

    static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackService smartTrackService0, Float float0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackService smartTrackService0, SmartTrackInfo smartTrackInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackService smartTrackService0, List list0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackCommand smartTrackCommand0) {
    }

    public boolean ac(CameraIndex cameraIndex0) {
    }

    public float bDk() {
    }

    public Observable bEG() {
    }

    public Observable bEH() {
        return this.gqX.hide();
    }

    public SmartTrackTrackInfo bEI() {
    }

    public Observable bEJ() {
    }

    public Observable bEK() {
    }

    public Observable bEL() {
        return this.gra.hide();
    }

    public boolean bEM() {
    }

    public boolean bEN() {
        return this.grb != null && (this.grb.getState() == SmartTrackState.WAIT_TO_CONFIRM || this.grb.getState() == SmartTrackState.SPOTLIGHT) && !this.bEO();
    }

    public boolean bEO() {
    }

    private void bEP() {

        class com.dji.industry.pilot.tracking.smarttrack.SmartTrackService.2 implements KeyView {
            final SmartTrackService grf;

            com.dji.industry.pilot.tracking.smarttrack.SmartTrackService.2() {
                SmartTrackService.this = smartTrackService0;
                super();
            }

            @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
            public void transformValue(DJIKey dJIKey0, Object object0) {
            }

            @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
            public void updateWidget(DJIKey dJIKey0, Object object0) {
            }
        }

    }

    private void cz(List list0) {
    }

    public SmartTrackState getCurrentState() {
    }

    public static SmartTrackService getInstance() {
        return LazyHolder.grg;
    }
}

