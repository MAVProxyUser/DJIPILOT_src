package com.dji.industry.pilot.missionflight.mapping.checklist;

import android.util.SparseArray;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.model.DroneHeightModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.domain.model.LogicMessage;
import com.dji.industry.pilot.missionflight.common.RTKLocationSetting;
import com.dji.industry.pilot.missionflight.common.checklist.MissionCheckListItemModel;
import com.dji.industry.pilot.utils.MultiRcManager;
import dji.common.error.DJIError;
import dji.common.flightcontroller.ConnectionFailSafeBehavior;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.RemoteControllerFlightMode;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

public class MappingCheckListPresenter implements KeyView, Presenter {
    public static final String TAG;
    private CompositeDisposable cCd;
    private DJIKey dIk;
    private boolean dYi;
    private KeyPresenter drg;
    private DJIKey drh;
    private DJIKey dri;
    private DJIKey drk;
    private boolean drl;
    private boolean drm;
    private DJIKey dsT;
    private boolean dtA;
    private boolean dwp;
    private DJIKey eSO;
    private DJIKey eYp;
    private static final int fDJ;
    private static final int fDK;
    private static final int fDL;
    private static final int fDM;
    private static final int fDN;
    private static final int fDO;
    private static final int fDP;
    private static final int fDQ;
    private static final int fDR;
    private static final int fDS;
    private static final int fDT;
    private static final int fDU;
    private static final int fDV;
    private static final int fDW;
    private static final int fDX;
    private static final int fDY;
    private static final int fDZ;
    private int fEA;
    private int fEB;
    private int fEC;
    private int fED;
    private int fEE;
    private long fEF;
    private int fEG;
    private int fEH;
    private int fEI;
    private boolean fEJ;
    private boolean fEK;
    private int fEL;
    private int fEM;
    private boolean fEN;
    private boolean fEO;
    private int fEP;
    private boolean fEQ;
    private ReferenceStationSource fER;
    private ReferenceStationSource fES;
    private DroneHeightModel fET;
    private List fEU;
    private FlightControllerInteractor fEV;
    private View fEW;
    private SparseArray fEX;
    private MappingCheckStatusModel fEY;
    private boolean fEZ;
    private static final int fEa;
    private static final int fEb;
    private static final int fEc;
    private static final int fEd;
    private static final int fEe;
    private boolean fEf;
    private DJIKey fEg;
    private DJIKey fEh;
    private DJIKey fEi;
    private DJIKey fEj;
    private DJIKey fEk;
    private DJIKey fEl;
    private DJIKey fEm;
    private DJIKey fEn;
    private DJIKey fEo;
    private DJIKey fEp;
    private DJIKey fEq;
    private DJIKey fEr;
    private DJIKey fEs;
    private RTKLocationSetting fEt;
    private final Location3D fEu;
    private LocationCoordinate3D fEv;
    private GPSSignalLevel fEw;
    private LogicMessage fEx;
    private RemoteControllerFlightMode fEy;
    private String fEz;
    private boolean fFa;
    private CameraIndex fFb;
    private DJIKey fvM;
    private DJIKey fxK;
    private AircraftInteractor mAircraftInteractor;
    private int mFlag;

    static {
    }

    public MappingCheckListPresenter(AircraftInteractor aircraftInteractor0, FlightControllerInteractor flightControllerInteractor0) {
    }

    private static Boolean Ccccccccccc(Throwable throwable0) throws Exception {
    }

    private void Illllllllllllll(Long long0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void L(int v, int v1) {
    }

    public void R(CameraIndex cameraIndex0) {
    }

    private void S(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListPresenter.2 implements ActionCallback {
            final MappingCheckListPresenter fFd;

            com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListPresenter.2(MappingCheckListPresenter mappingCheckListPresenter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0) {
        if(referenceStationSource0 == null) {
            return 4;
        }
        switch(referenceStationSource0) {
            case NONE: {
                return 4;
            }
            case BASE_STATION: {
                return 2;
            }
            case NETWORK_RTK: 
            case CUSTOM_NETWORK_SERVICE: {
                return 1;
            }
            default: {
                return 3;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogicMessage logicMessage0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionFailSafeBehavior connectionFailSafeBehavior0) {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionModel waypointActionModel0) throws Exception {
        this.fEU.add(waypointActionModel0);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListPresenter mappingCheckListPresenter0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0, WaypointActionModel waypointActionModel0) throws Exception {
        return waypointActionModel0.XE() == PilotWaypointActionType.START_DISTANCE_INTERVAL_SHOT && ((mappingCheckListModel0.getSpeed() > ((float)waypointActionModel0.aav())));
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View mappingCheckListContract$View0) {
    }

    private boolean acg() {
    }

    private void ayo() {
    }

    private void bpA() {
    }

    private int bpB() {
    }

    private void bpC() {
        this.dwp = false;
        int v = AndUtil.jb(0x7F060268);  // color:mission_check_item_warning
        this.fEW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MissionCheckListItemModel("", v));
        this.fEW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MissionCheckListItemModel("", v));
        this.fEW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MissionCheckListItemModel("", v));
        this.fEW.iX(false);
    }

    public void bpD() {
    }

    private void bpn() {
    }

    private void bpo() {
        if(!this.acg()) {
            ToastBox.iU(0x7F1100E1);  // string:app_check_aircraft_connection "Please check if the aircraft is connected."
            return;
        }
        if(!MultiRcManager.getInstance().Gz()) {
            ToastBox.dh(AndUtil.iY(0x7F111A1D));  // string:setting_multi_rc_can_not_calibrate_imu "Current RC does not have aircraft 
                                                  // flight control. Unable to calibrate IMU"
            return;
        }
        if(this.dYi) {
            ToastBox.iU(0x7F111B3C);  // string:setting_ui_imu_tip "Motors Spinning. Cannot Calibrate IMU."
            return;
        }
        this.fEW.bpa();
    }

    private void bpp() {
    }

    private void bpq() {
        Disposable disposable0 = this.mAircraftInteractor.acl().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.MappingCheckListPresenter.sz8gs13xYpQ2aTIuAEJ4XWO1Hl4(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void bpr() {
    }

    private void bps() {
    }

    private void bpt() {
    }

    private void bpu() {
    }

    private void bpv() {
    }

    private void bpw() {
    }

    private void bpx() {
    }

    private void bpy() {
    }

    private void bpz() {
        int v1;
        String s;
        MappingCheckStatusModel mappingCheckStatusModel0 = this.sE(2);
        int v = this.fEI;
        if(v == -1) {
            this.mFlag &= -3;
            s = AndUtil.iY(0x7F1112A8);  // string:mission_execution_cannot_locate_aircraft "Cannot Locate Aircraft"
            mappingCheckStatusModel0.setStatus(2);
            mappingCheckStatusModel0.setStatusText(AndUtil.iY(0x7F1112A8));  // string:mission_execution_cannot_locate_aircraft "Cannot Locate Aircraft"
            v1 = 0x7F060268;  // color:mission_check_item_warning
        }
        else {
            this.mFlag |= 2;
            s = this.dtA ? AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1112D8, new Object[]{((float)(((float)v) * 3.2808f))}) : AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1112D6, new Object[]{v});  // string:mission_execution_meters_ft "%.0f ft"
            v1 = 0x7F060267;  // color:mission_check_item_normal
            mappingCheckStatusModel0.setStatus(0);
            mappingCheckStatusModel0.setStatusText("");
        }
        this.fEW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MissionCheckListItemModel(s, AndUtil.jb(v1)));
        this.checkState();
    }

    private void checkState() {
    }

    public void iZ(boolean z) {
    }

    public void jP(String s) {

        class com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListPresenter.1 implements SetCallback {
            final String fFc;
            final MappingCheckListPresenter fFd;

            com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListPresenter.1(MappingCheckListPresenter mappingCheckListPresenter0, String s) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    public static void lambda$K3GZS_e6bOr5ne4ynCO8oRFvdQA(MappingCheckListPresenter mappingCheckListPresenter0, MappingCheckListModel mappingCheckListModel0) {
    }

    public static Boolean lambda$Lwskh10xYAvvHyox9Uu7V-vd-TY(Throwable throwable0) {
    }

    public static void lambda$MIInPwJsC26IK8Kito5ilwmBVVE(MappingCheckListPresenter mappingCheckListPresenter0, WaypointActionModel waypointActionModel0) {
    }

    public static Publisher lambda$Qi9T2h4lFpYWzLgjLjZXPa6JXOw(WaypointModel waypointModel0) {
    }

    public static void lambda$nn3FfqwtLw-NdSRUDu9-8M5WJW0(MappingCheckListPresenter mappingCheckListPresenter0, Long long0) {
        mappingCheckListPresenter0.Illllllllllllll(long0);
    }

    public static void lambda$sz8gs13xYpQ2aTIuAEJ4XWO1Hl4(MappingCheckListPresenter mappingCheckListPresenter0, LogicMessage logicMessage0) {
        mappingCheckListPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logicMessage0);
    }

    public static void lambda$tT1taThze8Rmxs9-kREhsBZc4Z8(MappingCheckListPresenter mappingCheckListPresenter0, int v, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void onStop() {
        this.drg.onStop();
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.clear();
        }
    }

    public void sD(int v) {
        this.fEQ = v == 1;
        if(v == 2) {
            this.bpv();
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.MappingCheckListPresenter.nn3FfqwtLw-NdSRUDu9-8M5WJW0(this)));
        }
    }

    private MappingCheckStatusModel sE(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void sy(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$Presenter
    public void sz(int v) {
    }

    public void tooSimple(float f) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateCompass() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

