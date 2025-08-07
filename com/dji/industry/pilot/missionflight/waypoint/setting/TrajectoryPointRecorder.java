package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.CameraDataRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayOperationData;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayTeachMode;
import dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayTeachPointType;
import dji.keysdk.DJIKey;
import dji.sdk.camera.Camera;
import dji.sdk.media.MediaFile;
import dji.sdk.mission.waypoint.WaypointV2MissionOperator;
import dji.sdk.mission.waypoint.WaypointV2TrajectoryReplayStateListener;
import java.util.List;

public class TrajectoryPointRecorder implements KeyView, PointRecorder {
    class CameraModel {
        Camera camera;
        CameraIndex fTJ;
        boolean fTK;
        final TrajectoryPointRecorder fTL;
        MediaFile mediaFile;

        public CameraModel(TrajectoryPointRecorder trajectoryPointRecorder0, Camera camera0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
        }

        public boolean bug() {
        }

        public boolean buh() {
        }

        public MediaFile bui() {
            MediaFile mediaFile0 = this.mediaFile;
            this.mediaFile = null;
            return mediaFile0;
        }

        public void destroy() {
        }

        public static void lambda$vaj4zc-a_zbamPNHzKhtep4HfI8(CameraModel trajectoryPointRecorder$CameraModel0, MediaFile mediaFile0) {
        }
    }

    public interface EventListener {
        void S(int arg1, int arg2);

        void T(int arg1, int arg2);

        void Wwwwwwwwwww(DJIError arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData arg1, MediaFile arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2Mission arg1, List arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData arg1, MediaFile arg2);

        void bnh();

        void buj();

        void buk();

        void tM(int arg1);
    }

    private static final String TAG;
    RemoteControllerRepository dkn;
    private KeyPresenter drg;
    private DJIKey dsT;
    private DJIKey dyZ;
    private List fIb;
    private DJIKey fSR;
    private DJIKey fSS;
    private DJIKey fTA;
    private EventListener fTB;
    private TrajectoryReplayOperationData fTC;
    private LocationCoordinate3D fTD;
    private boolean fTE;
    private boolean fTF;
    private WaypointV2TrajectoryReplayStateListener fTG;
    private boolean fTb;
    private DJIKey fTx;
    private DJIKey fTy;
    private DJIKey fTz;
    private LocationCoordinate3D fhh;
    private WaypointV2MissionOperator fwv;
    private boolean mIsConnected;

    public TrajectoryPointRecorder(EventListener trajectoryPointRecorder$EventListener0) {
    }

    private void W(CameraIndex cameraIndex0) {
        for(Object object0: this.fIb) {
            CameraModel trajectoryPointRecorder$CameraModel0 = (CameraModel)object0;
            if(trajectoryPointRecorder$CameraModel0.fTJ != cameraIndex0 || (trajectoryPointRecorder$CameraModel0.bug())) {
                continue;
            }
            int v = cameraIndex0.gimbalIndex();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayTeachPointType.TakePhoto, v);
            return;
        }
    }

    private static void Wwwwwwwwwwww(DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwww(DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2) {
        this.fTD = new LocationCoordinate3D(f, f1, f2);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayTeachMode trajectoryReplayTeachMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryPointRecorder trajectoryPointRecorder0, TrajectoryReplayTeachPointType trajectoryReplayTeachPointType0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayStateChangeInformation trajectoryReplayStateChangeInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayTeachMode trajectoryReplayTeachMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayTeachPointType trajectoryReplayTeachPointType0, int v) {
    }

    private void atQ() {
    }

    private void ayo() {
    }

    private void bnh() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void btQ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void btR() {
    }

    private void btS() {
        this.dkn.bG(false);
    }

    private void btT() {
    }

    public CameraIndex btd() {
    }

    private void bua() {
    }

    public boolean bub() {
    }

    private void buc() {
    }

    private void bud() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayTeachPointType.Normal, 0);
    }

    private void bue() {
        WaypointV2MissionOperator waypointV2MissionOperator0 = this.fwv;
        if(waypointV2MissionOperator0 != null) {
            waypointV2MissionOperator0.cancelTrajectoryReplayTeachMode(-..Lambda.TrajectoryPointRecorder.3QS2sDYWl1uVthBFo-v3JGwzW78.INSTANCE);
        }
    }

    private boolean buf() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public boolean hasStart() {
    }

    public static void lambda$-xzmjicco6Q2DddDFa_3P9mgX6s(DJIError dJIError0) {
    }

    public static void lambda$3QS2sDYWl1uVthBFo-v3JGwzW78(DJIError dJIError0) {
    }

    public static void lambda$DO3KQ821nnvee9aAOhJBPyMZZwk(DJIError dJIError0) {
    }

    public static void lambda$Rs94zmpGX3Xz4KNo_ObqOQaZVcc(DJIError dJIError0) {
    }

    public static void lambda$aLCyc55Q1AwejM5yAV8eJxmEA7w(DJIError dJIError0) {
    }

    public static void lambda$eUFcwju2zMi_lAnMPGEifnk-4yk(DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void start() {
        if(!this.fTb) {
            this.fTb = true;
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsT);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fSR);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fSS);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTx);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTy);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTz);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dyZ);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTA);
            this.drg.onStart();
            List list0 = CameraDataRepository.getCameras();
            if(list0 != null) {
                for(Object object0: list0) {
                    this.fIb.add(new CameraModel(this, ((Camera)object0)));
                }
            }
            this.btS();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void stop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.setting.TrajectoryPointRecorder.1 {
        static final int[] fTH;
        static final int[] fTI;

        static {
        }
    }

}

