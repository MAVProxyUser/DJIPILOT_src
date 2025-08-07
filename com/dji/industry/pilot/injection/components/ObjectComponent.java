package com.dji.industry.pilot.injection.components;

import com.dji.industry.pilot.diagnostic.hms.HealthManagerService;
import com.dji.industry.pilot.flightbase.avoidance.ActiveBrakeShakeAlert;
import com.dji.industry.pilot.flightbase.flyzone.FlyForbidController;
import com.dji.industry.pilot.flightbase.flyzone.FlyZoneController;
import com.dji.industry.pilot.flightbase.landing.LandingProtectionController;
import com.dji.industry.pilot.flightbase.landing.TwoStageLandingController;
import com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager;
import com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager;
import com.dji.industry.pilot.flightbase.livevideo.M200V3LvProxyManager;
import com.dji.industry.pilot.flightbase.map.layer.impl.FlyZoneLayerImpl;
import com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.LbSignalStrengthCollector;
import com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager;
import com.dji.industry.pilot.manualflight.ThumbnailLoader;
import com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateHelper;
import com.dji.industry.pilot.missionflight.waypoint.WaypointExecuteManager;
import com.dji.industry.pilot.missionflight.waypoint.setting.NormalPointRecorder;
import com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder;
import com.dji.industry.pilot.upgrade.FirmwareForceUpgradeLogic;
import com.dji.industry.pilot.utils.CameraHelper;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.VisionStateWidget;
import com.dji.industry.pilot.view.diagnostics.DiagnosticsRecyclerView;
import com.dji.industry.pilot.view.diagnostics.MessageBoxAdapter;

public interface ObjectComponent {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LandingProtectionController arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200LvProxyManager arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwoStageLandingController arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HealthManagerService arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyForbidController arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneController arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V2LvProxyManager arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneLayerImpl arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LbSignalStrengthCollector arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveBrakeShakeAlert arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(M200V3LvProxyManager arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MFDemarcateHelper arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteManager arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NormalPointRecorder arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryPointRecorder arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareForceUpgradeLogic arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraHelper arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionStateWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsRecyclerView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxAdapter arg1);
}

