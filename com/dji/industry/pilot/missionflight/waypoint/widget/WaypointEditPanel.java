package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.transition.ChangeBounds;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.model.DroneCameraModel;
import com.dji.industry.pilot.data.model.DroneHeightModel;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.PayloadInfoModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.data.repository.CameraDataRepository;
import com.dji.industry.pilot.data.service.AircraftService;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.map.WaypointMapLayer;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView.GoAroundStepListener;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.utils.CameraUtils;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraType;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WaypointEditPanel extends ConstraintLayout {
    public interface OnInteractionListener {
        void onCancelGoAround();
    }

    private static final String TAG;
    private CompositeDisposable csJ;
    private MissionWorkMode dro;
    WaypointSettingsManager fCn;
    public static final int fFX;
    private GestureDetector fFZ;
    private ChangeBounds fGb;
    private ConstraintSet fGc;
    private ConstraintSet fGd;
    private Runnable fGe;
    private WaypointMapLayer fZn;
    private boolean fZo;
    private OnInteractionListener fZp;
    GoAroundControlView goAroundControlView;
    Button mAddPointBtn;
    Button mClearBtn;
    Button mDeleteBtn;
    View mMissionInfoPanel;
    ConstraintLayout mMissionPanelContainer;
    View mMissionToolbar;
    ToggleButton mPanelExpandBtn;
    ToggleButton mPoiBtn;
    Button mReverseBtn;
    MissionSettingTab mSettingTab;
    View mShowPanelGestureView;
    MissionRouteSettingView missionRouteSettingView;
    MissionSettingHomeView missionSettingHomeView;
    MissionWaypointSettingView missionWaypointSettingView;

    public WaypointEditPanel(Context context0) {
        super(context0);
        this.csJ = new CompositeDisposable();
        this.fGc = new ConstraintSet();
        this.fGd = new ConstraintSet();
        this.fGe = new Runnable() {
            final WaypointEditPanel fZq;

            @Override
            public void run() {
            }
        };
        this.initialize();
    }

    public WaypointEditPanel(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.csJ = new CompositeDisposable();
        this.fGc = new ConstraintSet();
        this.fGd = new ConstraintSet();
        this.fGe = new Runnable() {
            final WaypointEditPanel fZq;

            @Override
            public void run() {
            }
        };
        this.initialize();
    }

    public WaypointEditPanel(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.csJ = new CompositeDisposable();
        this.fGc = new ConstraintSet();
        this.fGd = new ConstraintSet();
        this.fGe = new Runnable() {
            final WaypointEditPanel fZq;

            @Override
            public void run() {
            }
        };
        this.initialize();
    }

    private void Wwwww(int v, Boolean boolean0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        singleEmitter0.onSuccess(Boolean.valueOf(false));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEditPanel waypointEditPanel0) {
    }

    static OnInteractionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEditPanel waypointEditPanel0) {
        return waypointEditPanel0.fZp;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDroneType waypointDroneType0) {
    }

    static WaypointMapLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEditPanel waypointEditPanel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CameraType settingsDefinitions$CameraType0) {
        ArrayList arrayList0 = new ArrayList();
        WaypointMissionModel waypointMissionModel0 = this.fCn.buq();
        Iterator iterator0 = waypointMissionModel0.Yg().iterator();
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Iterator iterator1 = ((WaypointModel)object0).getActions().iterator();
            while(true) {
            label_6:
                if(!iterator1.hasNext()) {
                    continue label_3;
                }
                Object object1 = iterator1.next();
                WaypointActionModel waypointActionModel0 = (WaypointActionModel)object1;
                if(waypointActionModel0.getCameraIndex() != v) {
                    goto label_6;
                }
                arrayList0.add(waypointActionModel0);
            }
        }
        if(!arrayList0.isEmpty()) {
            Disposable disposable0 = this.kA(this.getContext().getString(0x7F112102, new Object[]{waypointMissionModel0.aaA().aan().jA(v).getCameraName(), CameraUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType0)})).subscribe(new -..Lambda.WaypointEditPanel.NGQjrHNpGU2r0xDLrIbiOO6Is0k(this, v, settingsDefinitions$CameraType0));  // string:waypoint_change_camera_hint "Switch payload from %1$s to %2$s? Actions for 
                                                                                                                                                                                                                                                                                                                                                           // original device can still be executed after switching"
            this.csJ.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            return;
        }
        this.fCn.buq().aaA().aan().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType0, v));
        this.missionSettingHomeView.Wwwwwwwwwwwww(this.fCn.buq());
        this.fCn.buy();
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEditPanel waypointEditPanel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep goAroundStep0, int v, int v1) {
    }

    private DroneCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CameraType settingsDefinitions$CameraType0, Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneHeightModel droneHeightModel0, boolean z, WaypointMissionModel waypointMissionModel0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoModel droneInfoModel0, WaypointDroneType waypointDroneType0, boolean z, boolean z1, boolean z2, WaypointMissionModel waypointMissionModel0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadInfoModel payloadInfoModel0, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, boolean z, Boolean boolean0) throws Exception {
        DroneInfoModel droneInfoModel0 = waypointMissionModel0.aaA().aan();
        if(boolean0.booleanValue()) {
            droneInfoModel0.aJ(z);
            for(Object object0: waypointMissionModel0.Yg()) {
                WaypointModel waypointModel0 = (WaypointModel)object0;
                if(waypointModel0.getActions() == null) {
                    continue;
                }
                waypointModel0.getActions().clear();
            }
            this.fCn.buC();
        }
        this.missionSettingHomeView.Wwwwwwwwwwwww(waypointMissionModel0);
        this.fCn.buy();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoChangeEvent missionSettingHomeView$DroneInfoChangeEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEditPanel waypointEditPanel0, boolean z) {
    }

    private void ac(int v, int v1) {
        List list0 = this.fCn.buq().Yg();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        Iterator iterator0 = list0.iterator();
    label_4:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Iterator iterator1 = ((WaypointModel)object0).getActions().iterator();
            while(true) {
            label_7:
                if(!iterator1.hasNext()) {
                    continue label_4;
                }
                Object object1 = iterator1.next();
                WaypointActionModel waypointActionModel0 = (WaypointActionModel)object1;
                if(waypointActionModel0.getCameraIndex() == v) {
                    arrayList0.add(waypointActionModel0);
                    goto label_7;
                }
                if(waypointActionModel0.getCameraIndex() != v1) {
                    goto label_7;
                }
                arrayList1.add(waypointActionModel0);
            }
        }
        for(Object object2: arrayList0) {
            ((WaypointActionModel)object2).setCameraIndex(v1);
        }
        for(Object object3: arrayList1) {
            ((WaypointActionModel)object3).setCameraIndex(v);
        }
        this.fCn.buC();
        this.fCn.buq().aaA().aan().Zzzzzzzzz(v, v1);
        this.missionSettingHomeView.Wwwwwwwwwwwww(this.fCn.buq());
        this.fCn.buy();
    }

    private static List bk(List list0) throws Exception {
    }

    private void bwO() {
    }

    private void bwP() {
        this.mPoiBtn.setVisibility(0);
        this.mClearBtn.setVisibility(0);
        this.mDeleteBtn.setVisibility(0);
        this.mReverseBtn.setVisibility(0);
        this.mAddPointBtn.setVisibility(8);
    }

    private void bwQ() {
    }

    private void bwR() {
    }

    private void bwS() {
    }

    private void bwT() {
    }

    private boolean bwU() {
    }

    private void bwV() {
    }

    private void bwW() {
    }

    private List getConnectCamera() {
        List list0 = new ArrayList();
        if((AircraftService.aiR()) && (AircraftService.isPM430Platform())) {
            CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_1);
            if(settingsDefinitions$CameraType0 != null) {
                list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType0, 0));
            }
            CameraType settingsDefinitions$CameraType1 = CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_2);
            if(settingsDefinitions$CameraType1 != null) {
                list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType1, 1));
            }
            CameraType settingsDefinitions$CameraType2 = CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_3);
            if(settingsDefinitions$CameraType2 != null) {
                list0.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType2, 2));
            }
        }
        return list0;
    }

    private void initialize() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditPanel.1 extends GestureDetector.SimpleOnGestureListener {
            final WaypointEditPanel fZq;

            com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditPanel.1(WaypointEditPanel waypointEditPanel0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }
        }

    }

    private void jZ(boolean z) {
        this.mPanelExpandBtn.setChecked(z);
    }

    private void jc(boolean z) {
    }

    private Single kA(String s) {
    }

    private static ObservableSource kB(String s) throws Exception {
    }

    private void ka(boolean z) {
    }

    private void kb(boolean z) {
    }

    public static void lambda$-kfaMxUGHarvD6bUy9-m_pIxc50(WaypointEditPanel waypointEditPanel0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$4qp-yeZhOy1lAUi8k3CaHGrzKK0(WaypointEditPanel waypointEditPanel0, DroneInfoModel droneInfoModel0, WaypointDroneType waypointDroneType0, boolean z, boolean z1, boolean z2, WaypointMissionModel waypointMissionModel0, Boolean boolean0) {
    }

    public static void lambda$6lOA-nxMmwBcvu6waZd1aNpG_es(WaypointEditPanel waypointEditPanel0) {
    }

    public static void lambda$6mHTx2nTL9Vsgjbsdz9oWb1fCtw(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$8u6Vh7-FGdOfLBURv8txo3r5qFg(WaypointEditPanel waypointEditPanel0, DroneHeightModel droneHeightModel0, boolean z, WaypointMissionModel waypointMissionModel0, Boolean boolean0) {
        waypointEditPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(droneHeightModel0, z, waypointMissionModel0, boolean0);
    }

    public static void lambda$917w6R9y1kaay2ny3rRkfe7Dd4o(WaypointEditPanel waypointEditPanel0) {
        waypointEditPanel0.bwV();
    }

    public static void lambda$MeK29v_5Kf1zN3elz2onuM0xK88(WaypointEditPanel waypointEditPanel0, int v, Boolean boolean0) {
    }

    public static void lambda$NGQjrHNpGU2r0xDLrIbiOO6Is0k(WaypointEditPanel waypointEditPanel0, int v, CameraType settingsDefinitions$CameraType0, Boolean boolean0) {
        waypointEditPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, settingsDefinitions$CameraType0, boolean0);
    }

    public static void lambda$OVpiYwtiBnnGmIirjzO0y22QDGU(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$P5lLYV0jiNTziHZgvsn8EAtQWHA(WaypointEditPanel waypointEditPanel0, PayloadInfoModel payloadInfoModel0, List list0) {
    }

    public static void lambda$R2nJVE-CAcBAc5aRUH2vJsBHg70(WaypointEditPanel waypointEditPanel0, int v) {
        waypointEditPanel0.uB(v);
    }

    public static List lambda$WHW56Xy9nRr_XM1pUhRsi9Pkrhk(List list0) {
    }

    public static void lambda$YcqfC-yvQ1UeMl2m5WS1lkFWUz8(WaypointEditPanel waypointEditPanel0, WaypointMissionModel waypointMissionModel0, boolean z, Boolean boolean0) {
        waypointEditPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0, z, boolean0);
    }

    public static void lambda$dDTeNaJKv4wuoGsQJeub_KJg07E(WaypointEditPanel waypointEditPanel0, DroneInfoChangeEvent missionSettingHomeView$DroneInfoChangeEvent0) {
    }

    public static ObservableSource lambda$jT6TmyNMLJ2snCbnJt1dn9jAAXQ(String s) {
        return WaypointEditPanel.kB(s);
    }

    public static boolean lambda$kZ9g0jAA4KNhTOPBdYqaMofN1vE(WaypointEditPanel waypointEditPanel0, View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$p_50j-sUgYGpMiJkhIAmzF2OBYY(Context context0, String s, SingleEmitter singleEmitter0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        RxBus.aWN().unregister(this);
        this.csJ.dispose();
        this.fZp = null;
        super.onDetachedFromWindow();
    }

    @Subscribe(tags = {@Tag("tag_wpm_mission_name_change")}, thread = EventThread.MAIN_THREAD)
    public void onMissionInfoChange(MissionInfoModel missionInfoModel0) {
        WaypointMissionModel waypointMissionModel0 = this.fCn.buq();
        if(waypointMissionModel0 != null) {
            this.missionSettingHomeView.Wwwwwwwwwwwww(waypointMissionModel0);
            if(this.dro == MissionWorkMode.EDIT || this.dro == MissionWorkMode.EDIT_ON_FLY) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoChangeEvent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0.aaA().aan().VV()));
            }
        }
    }

    @Subscribe(tags = {@Tag("tag_wpm_overview_change")}, thread = EventThread.MAIN_THREAD)
    public void onOverviewChange(Overview overview0) {
        if(overview0 != null) {
            this.mClearBtn.setEnabled(overview0.isClearable());
            this.mDeleteBtn.setEnabled(overview0.isRemovable());
            this.mReverseBtn.setEnabled(overview0.bvk());
            if(overview0.bqE() > 0) {
                this.mSettingTab.Kkkkkkkkkkkkkkkkkkkkk(2, true);
                return;
            }
            this.mSettingTab.Kkkkkkkkkkkkkkkkkkkkk(2, false);
            if(this.mSettingTab.getCurrentTab() == 2) {
                this.mSettingTab.ux(1);
            }
        }
    }

    void onToolbarButtonClick(View view0) {
    }

    private boolean ry(int v) {
        Iterator iterator0 = this.fCn.buq().Yg().iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Iterator iterator1 = ((WaypointModel)object0).getActions().iterator();
            while(true) {
            label_4:
                if(!iterator1.hasNext()) {
                    continue label_1;
                }
                Object object1 = iterator1.next();
                if(((WaypointActionModel)object1).getCameraIndex() != v) {
                    goto label_4;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public void setMissionMap(WaypointMapLayer waypointMapLayer0) {
    }

    public void setOnInteractionListener(OnInteractionListener waypointEditPanel$OnInteractionListener0) {
    }

    public void setWorkMode(MissionWorkMode missionWorkMode0) {
        switch(com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditPanel.4.drs[missionWorkMode0.ordinal()]) {
            case 1: {
                if(this.dro != MissionWorkMode.EDIT) {
                    this.post(new -..Lambda.WaypointEditPanel.6lOA-nxMmwBcvu6waZd1aNpG_es(this));
                }
                this.mPanelExpandBtn.setVisibility(0);
                this.mMissionToolbar.setVisibility(0);
                this.mMissionInfoPanel.setVisibility(0);
                this.bwS();
                this.bwP();
                this.bwO();
                this.dro = missionWorkMode0;
                return;
            }
            case 2: {
                this.mMissionToolbar.setVisibility(0);
                this.mPanelExpandBtn.setChecked(false);
                this.mPanelExpandBtn.setVisibility(8);
                this.mMissionInfoPanel.setVisibility(8);
                this.bwR();
                this.bwQ();
                this.bwO();
                this.dro = missionWorkMode0;
                return;
            }
            case 3: {
                this.mMissionToolbar.setVisibility(8);
                this.mPanelExpandBtn.setChecked(false);
                this.mPanelExpandBtn.setVisibility(8);
                this.mMissionInfoPanel.setVisibility(8);
                this.goAroundControlView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep.WAIT_SELECT_START_POINT, -1, this.fCn.buF());
                this.goAroundControlView.setListener(new GoAroundStepListener() {
                    final WaypointEditPanel fZq;

                    @Override  // com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView$GoAroundStepListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep goAroundStep0, boolean z) {
                        this.fZq.fCn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(goAroundStep0, z);
                    }

                    @Override  // com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView$GoAroundStepListener
                    public void onCancelGoAround() {
                    }
                });
                this.bwO();
                this.dro = missionWorkMode0;
                return;
            }
            case 4: {
                if(this.dro == MissionWorkMode.EDIT) {
                    this.mPanelExpandBtn.setChecked(false);
                    this.missionSettingHomeView.bwv();
                }
                if(this.dro != MissionWorkMode.PREVIEW) {
                    if(this.dro != MissionWorkMode.RUNNING && this.dro != MissionWorkMode.PAUSED) {
                        this.mMissionInfoPanel.setVisibility(0);
                        this.bwT();
                    }
                    else {
                        this.postDelayed(this.fGe, 1500L);
                    }
                }
                this.mPanelExpandBtn.setVisibility(8);
                this.mMissionToolbar.setVisibility(8);
                this.dro = missionWorkMode0;
                return;
            }
            case 5: 
            case 6: 
            case 7: {
                if(this.dro == MissionWorkMode.EDIT) {
                    this.mPanelExpandBtn.setChecked(false);
                }
                this.removeCallbacks(this.fGe);
                this.mMissionInfoPanel.setVisibility(8);
                this.mPanelExpandBtn.setVisibility(8);
                this.mMissionToolbar.setVisibility(8);
                this.dro = missionWorkMode0;
                return;
            }
            default: {
                this.dro = missionWorkMode0;
                return;
            }
        }
    }

    private void uB(int v) {
    }

    private void uC(int v) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditPanel.4 {
        static final int[] drs;

        static {
        }
    }

}

