package com.dji.industry.pilot.manualflight.livevideo;

import android.graphics.Rect;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureMode;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraMeteringMode;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.PointF;
import com.dji.industry.pilot.domain.model.RectF;
import com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.TrackingMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.gimbal.Axis;
import dji.common.gimbal.ResetDirection;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import io.reactivex.Observable;
import java.util.List;

public interface LiveVideoContract {
    public interface Presenter extends com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract.Presenter {
        float Cccc(float arg1);

        float Ccccc(float arg1);

        Observable Kkkkkkkkkkkk(float arg1, float arg2);

        void Kkkkkkkkkkkkk(float arg1, float arg2);

        Observable Wwwwwwwwwwww(boolean arg1, boolean arg2);

        Rect Wwwwwwwwwwwwwwwwwwww(Rect arg1);

        RectF Wwwwwwwwwwwwwwwwwwww(RectF arg1);

        Observable Wwwwwwwwwwwwwwwwwwwww(RectF arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwww(RectF arg1);

        void Wwwwwwwwwwwwwwwwwwwwwww(RectF arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, float arg2, TapMode arg3);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMeteringMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis arg1, ResetDirection arg2);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode arg1);

        Observable Zn();

        boolean Zo();

        Observable aDI();

        Observable aEu();

        boolean aFV();

        Observable aIN();

        List acA();

        boolean acq();

        boolean act();

        boolean adU();

        Observable afL();

        boolean aot();

        @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
        boolean avQ();

        boolean bdA();

        void bdB();

        boolean bdC();

        boolean bdD();

        boolean bdE();

        boolean bdF();

        boolean bdG();

        Observable bdH();

        Observable bdI();

        Observable bdJ();

        Observable bdK();

        Observable bdL();

        Observable bdM();

        boolean bdN();

        boolean bdO();

        Observable bdP();

        Observable bdQ();

        Observable bdR();

        Observable bdS();

        Observable bdT();

        void bdU();

        void bdV();

        Observable bdW();

        Observable bdX();

        Observable bdY();

        Observable bdZ();

        boolean bdb();

        TrackingMode bds();

        boolean bdt();

        boolean bdu();

        Observable bdv();

        boolean bdw();

        boolean bdx();

        Observable bdy();

        Observable bdz();

        boolean beA();

        Observable beB();

        Observable beC();

        boolean beD();

        Observable bea();

        Observable beb();

        Observable bec();

        Observable bed();

        Observable bee();

        Observable bef();

        Observable beg();

        Observable beh();

        Observable bei();

        boolean bej();

        Observable bek();

        Observable bel();

        Observable bem();

        Observable ben();

        Observable beo();

        Observable bep();

        Observable beq();

        int ber();

        int bes();

        boolean bet();

        boolean beu();

        boolean bev();

        Observable bew();

        boolean bex();

        Observable bey();

        Observable bez();

        Observable fq(boolean arg1);

        Size getTextureSize();

        void hG(boolean arg1);

        Observable hH(boolean arg1);

        Observable hI(boolean arg1);

        Observable hJ(boolean arg1);

        Observable hK(boolean arg1);

        Observable hL(boolean arg1);

        Observable hM(boolean arg1);

        void hN(boolean arg1);

        Observable hO(boolean arg1);

        Observable hP(boolean arg1);

        boolean isDigitalZoomSupported();

        boolean isMeteringSupported();

        boolean isThermalCamera();

        boolean isTracking();

        void ok(int arg1);

        Observable qH(int arg1);

        Observable qI(int arg1);

        Observable qJ(int arg1);

        Observable qK(int arg1);

        Observable qL(int arg1);

        Observable qM(int arg1);

        Observable qN(int arg1);

        Observable qu(int arg1);

        void t(int arg1, int arg2);
    }

    public interface View {
        float Cccc(float arg1);

        float Ccccc(float arg1);

        Rect Wwwwwwwwwwwwwwwwwwww(Rect arg1);

        RectF Wwwwwwwwwwwwwwwwwwww(RectF arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType arg1, String arg2);

        boolean avT();

        void beE();

        void beF();

        void beG();

        Size getTextureSize();

        void hQ(boolean arg1);
    }

}

