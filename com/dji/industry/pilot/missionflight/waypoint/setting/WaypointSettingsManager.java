package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.cache.converter.PreciseShotInfo;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.model.DroneCameraModel;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.map.WaypointMapLayer.MapEventListener;
import com.dji.industry.pilot.missionflight.map.WaypointMapLayer;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader.DownloadListener;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionCamera;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionConfig;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionSettingModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Poi;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Point;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Route;
import com.dji.industry.pilot.missionflight.waypoint.utils.WaypointV2Utils;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView.OnPointValueChangeListener;
import com.dji.mapkit.core.models.DJILatLng;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.Action.ActionTypes.ActionActuatorType;
import dji.common.mission.waypointv2.Action.WaypointActuator;
import dji.common.mission.waypointv2.Action.WaypointV2Action;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayOperationData;
import dji.sdk.media.MediaFile;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class WaypointSettingsManager {
    @interface SourceType {
        public static final int NON_RC;
        public static final int RC;

    }

    private static final String TAG;
    private MissionWorkMode dro;
    private GoAroundStep drq;
    private boolean dzI;
    private DJILatLng fGz;
    private WaypointMapLayer fTN;
    private WaypointMissionModel fTO;
    private List fTP;
    private final Route fTQ;
    private final Point fTR;
    private List fTS;
    private ActionSettingModel fTT;
    private final Poi fTU;
    private final Overview fTV;
    private int fTW;
    private int fTX;
    private int fTY;
    private boolean fTZ;
    private WaypointSettingCallback fUa;
    private WaypointPointSettingCallback fUb;
    private WaypointRouteSettingCallback fUc;
    private List fUd;
    private final MapEventListener fUe;
    private final OnPointValueChangeListener fUf;
    private final EventListener fUg;
    private final com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder.EventListener fUh;
    private NormalPointRecorder fUi;
    private TrajectoryPointRecorder fUj;
    private PointRecorder fUk;
    private boolean mInitialized;

    public void B(float f) {
    }

    private void C(float f) {
    }

    private void Wwww(DJILatLng dJILatLng0) {
    }

    private void Wwwww(DJILatLng dJILatLng0) {
    }

    public void Wwwwww(DJILatLng dJILatLng0) {
    }

    static List Wwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static GoAroundStep Wwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    static WaypointRouteSettingCallback Wwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
        return waypointSettingsManager0.fUc;
    }

    static Route Wwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
        return waypointSettingsManager0.fTQ;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static Overview Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v) {
    }

    static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoModel droneInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        WaypointMapLayer waypointMapLayer0 = this.fTN;
        if(waypointMapLayer0 != null) {
            waypointMapLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0);
        }
        WaypointDroneType waypointDroneType0 = this.fTO.aaA().aan().VV();
        boolean z = false;
        point0.jN(waypointDroneType0 == WaypointDroneType.PM430 || waypointDroneType0 == WaypointDroneType.WM247);
        if(point0.bvv() == WaypointV2FlightPathMode.CURVATURE_CONTINUOUS_PASSED || point0.bvv() == WaypointV2FlightPathMode.COORDINATE_TURN) {
            z = true;
        }
        for(Object object0: this.fTT.bvf()) {
            ActionConfig actionConfig0 = (ActionConfig)object0;
            if(actionConfig0.buR() != PilotWaypointActionType.STAY) {
                continue;
            }
            actionConfig0.jA(z);
        }
        Iterator iterator1 = this.fTT.getCameras().iterator();
    label_16:
        while(iterator1.hasNext()) {
            Object object1 = iterator1.next();
            Iterator iterator2 = ((ActionCamera)object1).buV().iterator();
            while(true) {
            label_19:
                if(!iterator2.hasNext()) {
                    continue label_16;
                }
                Object object2 = iterator2.next();
                ActionConfig actionConfig1 = (ActionConfig)object2;
                if(actionConfig1.buR() != PilotWaypointActionType.START_DISTANCE_INTERVAL_SHOT) {
                    goto label_19;
                }
                actionConfig1.G(((float)Math.max(((int)(point0.getSpeed() * 1.0f + 0.5f)), 10)));
            }
        }
        this.fTT.aW(this.fTS);
        WaypointPointSettingCallback waypointPointSettingCallback0 = this.fUb;
        if(waypointPointSettingCallback0 != null) {
            waypointPointSettingCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0, this.fTT);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
        waypointSettingsManager0.buA();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
    }

    static WaypointMapLayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, WaypointMapLayer waypointMapLayer0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayer waypointMapLayer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v) {
        waypointSettingsManager0.tQ(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep goAroundStep0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Route route0) {
    }

    private DroneCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double f, double f1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, WaypointModel waypointModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PointModel normalPointRecorder$PointModel0) {
        if((this.mInitialized) && normalPointRecorder$PointModel0 != null) {
            if(normalPointRecorder$PointModel0.fTc.getAltitude() == 0.0f) {
                return;
            }
            Point point0 = SettingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTQ);
            point0.setIndex(v);
            point0.Wwwwwwwwwww(normalPointRecorder$PointModel0.fTc.getLatitude());
            point0.Wwwwwwwwww(normalPointRecorder$PointModel0.fTc.getLongitude());
            point0.tX(((int)normalPointRecorder$PointModel0.yaw));
            point0.setGimbalPitch(normalPointRecorder$PointModel0.gimbalPitch);
            point0.jF(false);
            point0.setHeight(normalPointRecorder$PointModel0.fTc.getAltitude());
            point0.jG(this.fTQ.bvC());
            point0.jI(true);
            point0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode.USING_WAYPOINT_HEADING);
            point0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode.AUTO);
            WaypointModel waypointModel0 = SettingUtils.btZ();
            SettingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0, point0);
            if(normalPointRecorder$PointModel0.type == 1) {
                List list0 = waypointModel0.getActions();
                WaypointActionModel waypointActionModel0 = new WaypointActionModel();
                waypointActionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType.GIMBAL_PITCH);
                waypointActionModel0.jR(((int)(normalPointRecorder$PointModel0.gimbalPitch * 10.0f)));
                waypointActionModel0.setAccuracy(1);
                list0.add(waypointActionModel0);
                if(normalPointRecorder$PointModel0.focalDistance > 0) {
                    WaypointActionModel waypointActionModel1 = new WaypointActionModel();
                    waypointActionModel1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType.CAMERA_ZOOM);
                    waypointActionModel1.jR(normalPointRecorder$PointModel0.focalDistance);
                    waypointActionModel1.setAccuracy(1);
                    list0.add(waypointActionModel1);
                }
                WaypointActionModel waypointActionModel2 = new WaypointActionModel();
                waypointActionModel2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType.START_TAKE_PHOTO);
                list0.add(waypointActionModel2);
            }
            point0.jJ(this.aU(waypointModel0.getActions()));
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0)) {
                switch(normalPointRecorder$PointModel0.type) {
                    case 0: {
                        ToastBox.iT(0x7F111391);  // string:mission_waypoint_points_too_close "The distance between the two waypoints 
                                                  // is too short, please move off the aircraft and try again"
                        return;
                    }
                    case 1: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0.bvo(), waypointModel0.getActions());
                return;
            }
            this.fTR.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(point0);
            WaypointMapLayer waypointMapLayer0 = this.fTN;
            if(waypointMapLayer0 != null) {
                waypointMapLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTR);
            }
            if(this.drq == GoAroundStep.WORKING) {
                this.fTW = this.fUd.size();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0);
            }
            else {
                this.fTW = v;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, waypointModel0);
            }
            ToastBox.dg(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111222, new Object[]{((int)(this.fTW + 1))}));  // string:mission_c1c2_tips_rec_waypoint_success "Waypoint %d Recorded"
            PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.WP_ADD_WAYPOINT_TING);
            PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.WP_ADD_WAYPOINT);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        if(trajectoryReplayOperationData0.getActions() != null) {
            List list0 = waypointModel0.getActions();
            if(list0 == null) {
                list0 = new ArrayList();
            }
            PreciseShotInfo preciseShotInfo0 = null;
            float f = (float)waypointModel0.getHeading();
            for(Object object0: trajectoryReplayOperationData0.getActions()) {
                WaypointV2Action waypointV2Action0 = (WaypointV2Action)object0;
                WaypointActuator waypointActuator0 = waypointV2Action0.getActuator();
                if(waypointActuator0.getActuatorType() == ActionActuatorType.NAVIGATION) {
                    if(mediaFile0 == null) {
                        continue;
                    }
                    preciseShotInfo0 = WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActuator0.getNavigationActionParam());
                    preciseShotInfo0.setMediaFileName(mediaFile0.getFileName());
                    preciseShotInfo0.setCameraIndex(waypointActuator0.getActuatorIndex());
                    List list1 = waypointModel0.XP();
                    if(list1 == null) {
                        list1 = new ArrayList();
                        waypointModel0.Illlllllllllllllllllllllll(list1);
                    }
                    list1.add(preciseShotInfo0);
                    waypointModel0.Illlllllllllllllllllllllll(list1);
                    continue;
                }
                WaypointActionModel waypointActionModel0 = WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2Action0);
                if(waypointActionModel0 != null) {
                    if(mediaFile0 != null) {
                        waypointActionModel0.eG(mediaFile0.getFileName());
                    }
                    if(waypointActionModel0.XE() == PilotWaypointActionType.ROTATE_AIRCRAFT) {
                        f = (float)waypointActionModel0.aav();
                        list0.add(waypointActionModel0);
                    }
                    else if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActionModel0.getCameraIndex(), waypointActionModel0)) {
                        list0.add(waypointActionModel0);
                    }
                }
                WaypointActionModel waypointActionModel1 = WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2Action0);
                if(waypointActionModel1 == null) {
                    continue;
                }
                if(mediaFile0 != null) {
                    waypointActionModel1.eG(mediaFile0.getFileName());
                }
                if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActionModel1.getCameraIndex(), waypointActionModel1)) {
                    continue;
                }
                list0.add(waypointActionModel1);
            }
            if(preciseShotInfo0 != null) {
                preciseShotInfo0.setDroneYaw(f);
            }
        }
        if(mediaFile0 != null && waypointModel0.XP() != null) {
            PreciseMediaDownloader.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile0, new DownloadListener(waypointModel0) {
                final WaypointSettingsManager fUl;
                final WaypointModel fUm;

                @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader$DownloadListener
                public void Wwwwwwwwwwwwwwwwww(DJIError dJIError0) {
                }

                @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader$DownloadListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseShotInfo preciseShotInfo0) {
                    for(Object object0: this.fUm.XP()) {
                        PreciseShotInfo preciseShotInfo1 = (PreciseShotInfo)object0;
                        if(!Objects.equals(preciseShotInfo1.getMediaFileName(), preciseShotInfo0.getMediaFileName())) {
                            continue;
                        }
                        preciseShotInfo1.setImageWidth(preciseShotInfo0.getImageWidth());
                        preciseShotInfo1.setImageHeight(preciseShotInfo0.getImageHeight());
                        preciseShotInfo1.setCacheFilePath(preciseShotInfo0.getCacheFilePath());
                        preciseShotInfo1.setCacheFileName(preciseShotInfo0.getCacheFileName());
                        preciseShotInfo1.setFileSize(preciseShotInfo0.getFileSize());
                        return;
                    }
                }
            });
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v, double f, double f1, boolean z) {
        waypointSettingsManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, f, f1, z);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, int v, PointModel normalPointRecorder$PointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, WaypointModel waypointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, WaypointModel waypointModel0, TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        waypointSettingsManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0, trajectoryReplayOperationData0, mediaFile0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, WaypointMapLayer waypointMapLayer0) {
        waypointSettingsManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMapLayer0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, Overview overview0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, Point point0) {
        waypointSettingsManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, DJILatLng dJILatLng0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, WaypointActionModel waypointActionModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingsManager waypointSettingsManager0, List list0) {
        return waypointSettingsManager0.aU(list0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep goAroundStep0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPointSettingCallback waypointPointSettingCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointRouteSettingCallback waypointRouteSettingCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointSettingCallback waypointSettingCallback0) {
    }

    public void aS(List list0) {
    }

    public void aT(List list0) {
    }

    private boolean aU(List list0) {
    }

    public CameraIndex btd() {
    }

    private void buA() {
    }

    private void buB() {
    }

    public void buC() {
    }

    public LocationCoordinate3D buD() {
    }

    public int buE() {
    }

    public int buF() {
    }

    public List buG() {
        List list0 = new ArrayList();
        for(Object object0: this.fTP) {
            WaypointModel waypointModel0 = (WaypointModel)object0;
            Point point0 = new Point();
            point0.tX(waypointModel0.getHeading());
            point0.Wwwwwwwwwww(waypointModel0.getLatitude());
            point0.Wwwwwwwwww(waypointModel0.getLongitude());
            if(waypointModel0.aaH()) {
                point0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTO.aaA().getHeadingMode());
            }
            else {
                point0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0.getHeadingMode());
            }
            for(Object object1: waypointModel0.getActions()) {
                WaypointActionModel waypointActionModel0 = (WaypointActionModel)object1;
                if(waypointActionModel0.XE() != PilotWaypointActionType.START_TAKE_PHOTO && waypointActionModel0.XE() != PilotWaypointActionType.PRECISE_SHOT) {
                    continue;
                }
                point0.jJ(true);
                break;
            }
            list0.add(point0);
        }
        return list0;
    }

    private void buH() {
    }

    public boolean bub() {
    }

    private void bul() {
    }

    public MapEventListener bum() {
        return this.fUe;
    }

    public OnPointValueChangeListener bun() {
    }

    private boolean buo() {
    }

    private boolean bup() {
    }

    public WaypointMissionModel buq() {
        return this.fTO;
    }

    public WaypointModel bur() {
    }

    public void bus() {
    }

    public void but() {
    }

    private void buu() {
    }

    private void buv() {
    }

    public boolean buw() {
    }

    private void bux() {
    }

    public void buy() {
    }

    private float buz() {
    }

    public void destroy() {
        this.mInitialized = false;
        this.fTO = null;
        this.fTP = null;
        if(this.dzI) {
            RxBus.aWN().unregister(this);
            this.dzI = false;
        }
        if(this.fUk != null && (this.fUk.hasStart())) {
            this.fUk.stop();
            this.fUk = null;
        }
        PreciseMediaDownloader.getInstance().clear();
    }

    private List getConnectCamera() {
    }

    public void jy(boolean z) {
    }

    public void jz(boolean z) {
        List list0 = this.fTO.Yg();
        if((z) && list0 != null) {
            for(Object object0: list0) {
                WaypointModel waypointModel0 = (WaypointModel)object0;
                if(!waypointModel0.aaD()) {
                    continue;
                }
                waypointModel0.setAltitude(this.fTQ.bvm());
            }
        }
    }

    public static void lambda$Uu75OlXT1DNDIPgcNzUR8J8z730(WaypointSettingsManager waypointSettingsManager0) {
        waypointSettingsManager0.buH();
    }

    public void onAddPointByView(Boolean boolean0) {
    }

    public MissionInfoModel produceMissionInfo() {
    }

    public Overview produceOverview() {
    }

    public Boolean produceWaypointEditOnFly() {
    }

    private void tN(int v) {
    }

    private void tO(int v) {
    }

    private void tP(int v) {
    }

    private void tQ(int v) {
    }

    public void tR(int v) {
    }

    private void tS(int v) {
    }

    private void tT(int v) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.1 implements MapEventListener {
        final WaypointSettingsManager fUl;

        com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.1(WaypointSettingsManager waypointSettingsManager0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
            WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, v, dJILatLng0.getLatitude(), dJILatLng0.getLongitude(), true);
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
            this.fUl.Wwwwwwwwwwwwwwwwwwwwww(v, dJILatLng0);
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayer waypointMapLayer0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void bnd() {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void bne() {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void bnk() {
            WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, null);
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void se(int v) {
            WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, v);
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void sg(int v) {
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void sl(int v) {
            this.fUl.tT(v);
        }

        @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer$MapEventListener
        public void sm(int v) {
        }
    }


    class com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.6 {
        static final int[] fRj;

        static {
        }
    }


    class com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.2 implements OnPointValueChangeListener {
        final WaypointSettingsManager fUl;

        com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.2(WaypointSettingsManager waypointSettingsManager0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView$OnPointValueChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView$OnPointValueChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView$OnPointValueChangeListener
        public void buI() {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView$OnPointValueChangeListener
        public void tU(int v) {
        }
    }


    class com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.3 implements EventListener {
        final WaypointSettingsManager fUl;

        com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.3(WaypointSettingsManager waypointSettingsManager0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.NormalPointRecorder$EventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointModel normalPointRecorder$PointModel0) {
            if(WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwww(this.fUl) == GoAroundStep.WORKING) {
                WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwww(this.fUl).size(), normalPointRecorder$PointModel0);
                return;
            }
            WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl).size(), normalPointRecorder$PointModel0);
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.NormalPointRecorder$EventListener
        public void btV() {
            if(WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwww(this.fUl) == GoAroundStep.WORKING) {
                WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, 1);
                return;
            }
            WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl, 1);
        }
    }


    class com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.4 implements com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder.EventListener {
        final WaypointSettingsManager fUl;

        com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.4(WaypointSettingsManager waypointSettingsManager0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void S(int v, int v1) {
            if(WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl)) {
                ToastBox.dg(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111221, new Object[]{((int)(WaypointSettingsManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fUl) + 1))}));  // string:mission_c1c2_tips_rec_waypoint_error "Recording Waypoint %d Failed"
            }
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void T(int v, int v1) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void Wwwwwwwwwww(DJIError dJIError0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Mission waypointV2Mission0, List list0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void bnh() {
            AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.WaypointSettingsManager.4.9zafH8OFzP0yV4o81puyCkZQQMs(this));
        }

        private void buJ() {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void buj() {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void buk() {
        }

        public static void lambda$9zafH8OFzP0yV4o81puyCkZQQMs(com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.4 waypointSettingsManager$40) {
        }

        public static void lambda$Ti4QmWmLO-AqsXVFyeX2CrV9xMU(com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.4 waypointSettingsManager$40, TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        }

        public static void lambda$zrtJcrK7dIIiYQrYS3WulBjd48s(com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager.4 waypointSettingsManager$40, TrajectoryReplayOperationData trajectoryReplayOperationData0, MediaFile mediaFile0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder$EventListener
        public void tM(int v) {
        }
    }

}

