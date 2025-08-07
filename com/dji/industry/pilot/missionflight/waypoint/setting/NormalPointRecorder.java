package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.mapkit.core.utils.DJIGpsUtils;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.gimbal.Attitude;
import dji.common.remotecontroller.HardwareState.Button;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;

public class NormalPointRecorder implements KeyView, PointRecorder {
    public interface EventListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointModel arg1);

        void btV();
    }

    public static class PointModel {
        public @interface PointType {
            public static final int LOCATION;
            public static final int RECORDING;
            public static final int SHOT;

        }

        LocationCoordinate3D fTc;
        boolean fTd;
        int focalDistance;
        int gimbalIndex;
        float gimbalPitch;
        boolean isRecording;
        int type;
        float yaw;

        public PointModel(int v, LocationCoordinate3D locationCoordinate3D0) {
            this.type = v;
            this.fTc = locationCoordinate3D0;
        }
    }

    private static final String TAG;
    RemoteControllerRepository cNd;
    private DJIKey dIk;
    private DJIKey dIl;
    private boolean dIp;
    private KeyPresenter drg;
    private DJIKey dsT;
    private DJIKey dwh;
    private DJIKey dyZ;
    private LocationCoordinate3D fAN;
    private DJIKey fSR;
    private DJIKey fSS;
    private DJIKey fST;
    private DJIKey fSU;
    private DJIKey fSV;
    private LocationCoordinate3D fSW;
    private float fSX;
    private float fSY;
    private int fSZ;
    private EventListener fTa;
    private boolean fTb;
    private DJIKey fdG;
    private boolean mIsConnected;

    public NormalPointRecorder(EventListener normalPointRecorder$EventListener0) {
    }

    private void atQ() {
    }

    private void ayo() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void btQ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void btR() {
        EventListener normalPointRecorder$EventListener0 = this.fTa;
        if(normalPointRecorder$EventListener0 != null) {
            normalPointRecorder$EventListener0.btV();
        }
    }

    private void btS() {
    }

    private void btT() {
    }

    private PointModel btU() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public boolean hasStart() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void start() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PointRecorder
    public void stop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(this.dsT.equals(dJIKey0)) {
            this.mIsConnected = ((Boolean)object0).booleanValue();
            if((this.fTb) && (this.mIsConnected)) {
                this.btS();
                return;
            }
        }
        else {
            if(this.dyZ.equals(dJIKey0)) {
                this.fAN = (LocationCoordinate3D)object0;
                return;
            }
            if(this.fST.equals(dJIKey0)) {
                this.fSX = (float)(((Float)object0));
                return;
            }
            if(this.fSU.equals(dJIKey0)) {
                this.fSY = ((Attitude)object0).getPitch();
                return;
            }
            boolean z = false;
            if(this.dIk.equals(dJIKey0)) {
                Boolean boolean0 = (Boolean)KeyManager.getInstance().getValue(this.dwh);
                if(((Boolean)object0) != null && (((Boolean)object0).booleanValue()) && boolean0 != null && (boolean0.booleanValue())) {
                    z = true;
                }
                this.dIp = z;
                LogUtil.d("NormalPointRecorder", "mIsRtkAvailable  " + this.dIp);
                return;
            }
            if(this.dIl.equals(dJIKey0)) {
                if(((LocationCoordinate3D)object0) != null && (DJIGpsUtils.Wwwwwwwwwwwwwwwwww(((LocationCoordinate3D)object0).getLatitude(), ((LocationCoordinate3D)object0).getLongitude()))) {
                    this.fSW = (LocationCoordinate3D)object0;
                    return;
                }
            }
            else if(this.dwh.equals(dJIKey0)) {
                LogUtil.d("NormalPointRecorder", "IsRtkSupported  " + ((Boolean)object0));
                if(((Boolean)object0) == null || !((Boolean)object0).booleanValue()) {
                    this.dIp = false;
                    return;
                }
            }
            else if(this.fdG.equals(dJIKey0)) {
                this.fSZ = (int)(((Integer)object0));
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if((this.fTb) && (this.mIsConnected) && this.fTa != null) {
            if(this.fSR.equals(dJIKey0)) {
                if(((Button)object0).isClicked()) {
                    PointModel normalPointRecorder$PointModel0 = this.btU();
                    if(normalPointRecorder$PointModel0 != null) {
                        this.fTa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(normalPointRecorder$PointModel0);
                        return;
                    }
                }
            }
            else if(this.fSS.equals(dJIKey0)) {
                if(((Button)object0).isClicked()) {
                    this.fTa.btV();
                    return;
                }
            }
            else if((this.fSV.equals(dJIKey0)) && (((Boolean)object0).booleanValue())) {
                PointModel normalPointRecorder$PointModel1 = this.btU();
                if(normalPointRecorder$PointModel1 != null) {
                    normalPointRecorder$PointModel1.type = 1;
                    if(CommonUtil.isWM247Camera(CameraIndex.CAMERA_1.value())) {
                        normalPointRecorder$PointModel1.focalDistance = this.fSZ;
                    }
                    this.fTa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(normalPointRecorder$PointModel1);
                }
            }
        }
    }
}

