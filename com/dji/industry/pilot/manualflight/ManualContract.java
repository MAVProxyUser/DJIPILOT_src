package com.dji.industry.pilot.manualflight;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.RcResponseForGimbalControl;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.flightbase.setting.rc.Rc5DButtonView.Rc5dCustomizationAction;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.gimbal.Axis;
import dji.common.gimbal.ResetDirection;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import io.reactivex.Observable;
import java.util.List;

public interface ManualContract {
    public interface Presenter extends BasePresenter {
        int QQOOOOO(CameraIndex arg1);

        Observable Wwwwwwwwwwwwwww(IOStatesOnBoard arg1);

        Observable Wwwwwwwwwwwwwwww(IOStatesOnBoard arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAxis arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis arg1, ResetDirection arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event arg1, int arg2);

        Observable Zr();

        void aCH();

        void aCI();

        boolean aDt();

        Observable aEu();

        Observable aIZ();

        Observable aJd();

        boolean aRS();

        boolean aRT();

        void aRU();

        boolean aSb();

        boolean aZG();

        Observable aZH();

        Observable aZI();

        Observable aZJ();

        int aZK();

        boolean aZL();

        boolean aZM();

        Observable aZN();

        Observable aZO();

        boolean aZP();

        boolean aZQ();

        boolean aZR();

        void aZS();

        void aZT();

        boolean aZU();

        Observable aZV();

        Observable aZW();

        void aZX();

        void aZY();

        void aZZ();

        List acL();

        boolean adU();

        Observable adj();

        Observable adl();

        Observable aeO();

        boolean aec();

        Observable aee();

        Observable aer();

        Observable aet();

        Observable afU();

        Observable afY();

        Observable agL();

        Observable agP();

        Observable agW();

        Observable agq();

        Observable aiL();

        boolean aow();

        boolean aqj();

        void baa();

        void bab();

        void bac();

        void bad();

        void bae();

        void baf();

        boolean bag();

        String bah();

        boolean bai();

        CameraMode baj();

        boolean bak();

        boolean bal();

        RcModeChannel bam();

        void ban();

        boolean bao();

        void bap();

        void baq();

        void bar();

        Observable bw(boolean arg1);

        Observable bz(boolean arg1);

        boolean gO(boolean arg1);

        void gP(boolean arg1);

        ShootPhotoMode getShootPhotoMode();

        void hk(boolean arg1);

        void hl(boolean arg1);

        void hm(boolean arg1);

        Observable hn(boolean arg1);

        void ho(boolean arg1);

        void hp(boolean arg1);

        void hq(boolean arg1);

        void hr(boolean arg1);

        boolean isRTKHealthy();

        void onCreate();

        void onDestroy();

        Observable qu(int arg1);

        Observable qv(int arg1);

        Observable qw(int arg1);

        void setCameraIndex(CameraIndex arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, int arg3, int arg4, boolean arg5, boolean arg6, boolean arg7);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, Rc5dCustomizationAction arg2);

        void aRA();

        void aRD();

        void aYR();

        void aYS();

        void aYT();

        void aYV();

        void aYW();

        void aYY();

        void aYZ();

        boolean aYa();

        boolean aYb();

        void aZa();

        void showLiveVideo(LiveVideoStream arg1, LiveVideoStream arg2);
    }

}

