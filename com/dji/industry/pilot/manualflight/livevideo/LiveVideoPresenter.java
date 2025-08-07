package com.dji.industry.pilot.manualflight.livevideo;

import android.content.Context;
import android.graphics.Rect;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.event.GimbalControlEvent;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureMode;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraMeteringMode;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalMeasurementMode;
import com.dji.industry.pilot.domain.model.MasterSlaverVersion;
import com.dji.industry.pilot.domain.model.PointF;
import com.dji.industry.pilot.domain.model.RectF;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter;
import com.dji.industry.pilot.manualflight.livevideo.widgets.LeftActionBar.TrackingMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.gimbal.Axis;
import dji.common.gimbal.BothControlGimbals;
import dji.common.gimbal.ResetDirection;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import dji.sdk.mission.activetrack.ActiveTrackMissionOperatorListener;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;

public class LiveVideoPresenter extends BaseLiveVideoPresenter implements Presenter {
    private static final String TAG;
    private boolean cSh;
    FlightControllerInteractor csP;
    AirLinkInteractor dYJ;
    GimbalInteractor dsR;
    MissionInteractor dyU;
    KeyManagerDataRepository dzC;
    GimbalRepository eSE;
    private ActiveTrackMissionOperatorListener eTh;
    private boolean fae;
    private boolean fag;
    View fap;
    private TrackingMode fbq;
    RemoteControllerInteractor fcc;
    private boolean fcd;
    private CameraMeteringMode fce;
    private GimbalControlEvent fcf;
    private Disposable fcg;
    private Disposable fch;
    protected CompositeDisposable mCompositeDisposable;

    public LiveVideoPresenter(Context context0, View liveVideoContract$View0, CameraInteractor cameraInteractor0, GimbalInteractor gimbalInteractor0, MissionInteractor missionInteractor0, FlightControllerInteractor flightControllerInteractor0, AircraftInteractor aircraftInteractor0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public float Cccc(float f) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public float Ccccc(float f) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Kkkkkkkkkkkk(float f, float f1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void Kkkkkkkkkkkkk(float f, float f1) {
    }

    private void OO000(Integer integer0) throws Exception {
    }

    private static FocusMode OO0000(Integer integer0) throws Exception {
    }

    private Boolean Uuuuuuu(Throwable throwable0) throws Exception {
    }

    private static Boolean Uuuuuuuu(Throwable throwable0) throws Exception {
        DJILog.saveLog(("startHotSpotTrackMission: " + throwable0.getMessage()));
        return Boolean.valueOf(false);
    }

    private void Vb() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwww(boolean z, boolean z1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Rect Wwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public RectF Wwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.25 implements Function {
            final boolean cPN;
            final CameraIndex cPa;
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.25(LiveVideoPresenter liveVideoPresenter0, CameraIndex cameraIndex0, boolean z) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e((this.cPa + " setVisionStabilizationEnabled " + this.cPN + " error: " + throwable0.getMessage()), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
        return this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, rectF0).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter liveVideoPresenter0) {
    }

    static CameraInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter liveVideoPresenter0) {
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter liveVideoPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureMode cameraSetting$CameraExposureMode0) {
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter liveVideoPresenter0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSlaverVersion masterSlaverVersion0) throws Exception {
        return masterSlaverVersion0 == MasterSlaverVersion.V1 || masterSlaverVersion0 == MasterSlaverVersion.V2 ? Boolean.valueOf(true) : Boolean.valueOf(false);
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter liveVideoPresenter0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMeteringMode cameraSetting$CameraMeteringMode0) throws Exception {
        if(cameraSetting$CameraMeteringMode0 == null) {
            return;
        }
        if(this.fce != cameraSetting$CameraMeteringMode0) {
            this.fce = cameraSetting$CameraMeteringMode0;
            if(this.fce == CameraMeteringMode.Center) {
                this.fap.beE();
                return;
            }
            if(this.fce == CameraMeteringMode.Average && (CommonUtil.isWM247Camera(this.duJ.value()))) {
                this.fap.beF();
            }
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode cameraSetting$ThermalMeasurementMode0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.14 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.14(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0) {
    }

    static CameraMeteringMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter liveVideoPresenter0, CameraMeteringMode cameraSetting$CameraMeteringMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, TapMode liveVideoMediator$TapMode0) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.12 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.12(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMeteringMode cameraSetting$CameraMeteringMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, ResetDirection resetDirection0) {
        GimbalInteractor gimbalInteractor0 = this.dsR;
        return !this.adU() || (CommonUtil.isPM430Platform()) ? gimbalInteractor0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, axis0.value(), resetDirection0.value()).onErrorReturn(new Function() {
            final LiveVideoPresenter fci;

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e("multiControl", this.fci.duJ.name() + " gimbalReset err: " + throwable0.getMessage());
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }) : gimbalInteractor0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex.ALL, axis0.value(), resetDirection0.value()).onErrorReturn(new Function() {
            final LiveVideoPresenter fci;

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e("multiControl", this.fci.duJ.name() + " gimbalReset err: " + throwable0.getMessage());
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode leftActionBar$TrackingMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable Zn() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.8 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.8(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwww(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean Zo() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable aDI() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable aEu() {
        return this.dsR.Lllllllll(this.duJ).onErrorReturn(new Function() {
            final LiveVideoPresenter fci;

            {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e("multiControl", LiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter.this).name() + " gimbalReset err:" + throwable0.getMessage());
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean aFV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable aIN() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.23 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.23() {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwww(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public List acA() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean acq() {
        return this.mAircraftInteractor.acq();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean act() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean adU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable afL() {
        return this.dyU.afL().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean aot() {
        return (this.mAircraftInteractor.aot()) && !this.mAircraftInteractor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean avQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void avS() {
    }

    private CompletableSource bA(Boolean boolean0) throws Exception {
    }

    private static void bB(Boolean boolean0) throws Exception {
    }

    private static void bC(Boolean boolean0) throws Exception {
    }

    private static BothControlGimbals bX(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdA() {
        return this.dzs.Wwwwwwwwwwwwww(this.duJ);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void bdB() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdC() {
        return this.dzs.Kkkkkkkkkkkkk(this.duJ);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdD() {
        return this.dzs.Kkkkkkkkkk(this.duJ);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdE() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdF() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdG() {
        return this.dzs.Wwwwwwwwwwwww(this.duJ);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdH() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdI() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdJ() {
        return this.dzs.Illllllllllllllllllllllllllll(this.duJ).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Float.valueOf(-275.0f));
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdK() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdL() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdM() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdN() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdO() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdQ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdR() {
        return this.dzs.Kkkkkkkkkkkkkkkkkkkkkkk(this.duJ).onErrorReturn(new Function() {
            final LiveVideoPresenter fci;

            {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
                LogUtil.e(throwable0.getMessage(), new Object[0]);
                return (int)0;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Illlllllllll(((Throwable)object0));
            }
        }).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdS() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.6 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.6(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Illlllllllll(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdT() {
        return this.dzs.Kkkkkkkkkkkkkkkkkkkkk(this.duJ).onErrorReturnItem(Integer.valueOf(0)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void bdU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void bdV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdW() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdX() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdY() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdZ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdb() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public TrackingMode bds() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdt() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdu() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdv() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.9 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.9() {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwww(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdw() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bdx() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdy() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bdz() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean beA() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beB() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beC() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean beD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bea() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beb() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bec() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bed() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bee() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.16 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.16(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Float Uuuuuu(Throwable throwable0) throws Exception {
                LogUtil.e(throwable0.getMessage(), new Object[0]);
                return (float)1.0f;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bef() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beg() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.20 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.20(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beh() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.21 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.21(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Integer Illlllllllll(Throwable throwable0) throws Exception {
                LogUtil.e(("getGimbalWorkModeListener: " + throwable0.getMessage()), new Object[0]);
                return (int)2;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bei() {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.22 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.22() {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bej() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bek() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bel() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bem() {
        return this.dzs.IIllll(this.duJ).onErrorReturnItem(Integer.valueOf(0)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable ben() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beo() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bep() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable beq() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public int ber() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public int bes() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bet() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean beu() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bev() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bew() {
        return this.dzs.Illllllllllll(this.duJ).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean bex() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bey() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable bez() {
    }

    private void bgs() {
    }

    private void bgt() {
    }

    protected boolean bgu() {
        return this.mAircraftInteractor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    private Observable bgv() {
        return this.bei().startWith(this.Zn());
    }

    private Observable bgw() {
    }

    private void bgx() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable fq(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.24 implements Function {
            final boolean cPN;
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.24(LiveVideoPresenter liveVideoPresenter0, boolean z) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e((LiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.fci) + " setVisionStabilizationEnabled " + this.cPN + " error: " + throwable0.getMessage()), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwww(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Size getTextureSize() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void hG(boolean z) {
        this.fcd = z;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hH(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.1 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.1(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e(("cameraSetTapZoomEnabled " + throwable0.getMessage()), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hI(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.2 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.2() {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hJ(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.4 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.4(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hK(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hL(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.13 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.13() {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e(throwable0.getMessage(), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hM(boolean z) {
        return this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, z).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void hN(boolean z) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.17 implements Action {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.17() {
                LiveVideoPresenter.this = liveVideoPresenter0;
                super();
            }

            private static void Uuuuu(Throwable throwable0) throws Exception {
            }

            private static void bD(Boolean boolean0) throws Exception {
            }

            public static void lambda$2ri_wlp6w7jQxgjPagunReGQVME(Boolean boolean0) {
            }

            public static void lambda$YDGsrRKWCNJB7RMGhXFV_D1PBZg(Throwable throwable0) {
            }

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.18 implements Consumer {
            final LiveVideoPresenter fci;
            final boolean fcl;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.18(LiveVideoPresenter liveVideoPresenter0, boolean z) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hO(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable hP(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean isDigitalZoomSupported() {
    }

    private boolean isInPlaybackMode() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean isMeteringSupported() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean isThermalCamera() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public boolean isTracking() {
    }

    private static Boolean jr(String s) throws Exception {
    }

    public static BothControlGimbals lambda$-J7w36UR8ojUOWy20-4N-ppLHIA(CameraIndex cameraIndex0) {
    }

    public static BothControlGimbals lambda$0MwAOOBFezo35mGMYgx2XsDm8pM(Object object0) {
    }

    public static Boolean lambda$2KYFh03F3ItLsFD0jVGzBPBVqHo(Throwable throwable0) {
    }

    public static Boolean lambda$4N1-7AoCitPqnMl4a81CKWr2WdE(String s) {
        return LiveVideoPresenter.jr(s);
    }

    public static Boolean lambda$9vGPWGBG81KWIy1nDJe5ThSG-2A(LiveVideoPresenter liveVideoPresenter0, Throwable throwable0) {
    }

    public static FocusMode lambda$BUdPMNMG06WgQz-mUGTfjROlZWE(Integer integer0) {
    }

    public static Boolean lambda$MBqRgZAckXBw1n_y5OREv0IavUg(MasterSlaverVersion masterSlaverVersion0) {
    }

    public static void lambda$MQI9-XwqgIEAq5gt7hz4NEOXr0k(Boolean boolean0) {
    }

    public static void lambda$U79MzwGEYh6hLrdMv3wZ6IVeWV8(LiveVideoPresenter liveVideoPresenter0) {
        liveVideoPresenter0.bgx();
    }

    public static void lambda$WCPueOq6erM5YoLN8HIaRkPD3wM(LiveVideoPresenter liveVideoPresenter0, ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    public static void lambda$bDe4xjEEnR_C4Nbx3m5UyAwvY9I(LiveVideoPresenter liveVideoPresenter0, CameraMeteringMode cameraSetting$CameraMeteringMode0) {
    }

    public static CompletableSource lambda$e2uo65f3z4WWI6LRG04s-bOUcZc(LiveVideoPresenter liveVideoPresenter0, Boolean boolean0) {
        return liveVideoPresenter0.bA(boolean0);
    }

    public static void lambda$mDPBbRf4qi9C31KQN7TFxns6R-g(LiveVideoPresenter liveVideoPresenter0, Integer integer0) {
    }

    public static void lambda$naCE-iFERjT5mnO27ddgqUjEtew(Boolean boolean0) {
        LiveVideoPresenter.bB(boolean0);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void ok(int v) {
    }

    public void onEventGimbalControlChange(GimbalControlEvent gimbalControlEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$Presenter
    public void onResume() {
        super.onResume();
        if((this.dDQ) && !this.dDT) {
            this.awu();
        }
        if(this.fap.avT()) {
            this.avS();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter, com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qH(int v) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.3 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.3(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwww(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qI(int v) {
        return this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duJ, v).onErrorReturn(new Function() {
            final LiveVideoPresenter fci;

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qJ(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qK(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qL(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qM(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qN(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public Observable qu(int v) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.19 implements Function {
            final LiveVideoPresenter fci;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.19(LiveVideoPresenter liveVideoPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract$Presenter
    public void t(int v, int v1) {

        class com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.15 implements Function {
            final LiveVideoPresenter fci;
            final int fcj;
            final int fck;

            com.dji.industry.pilot.manualflight.livevideo.LiveVideoPresenter.15(LiveVideoPresenter liveVideoPresenter0, int v, int v1) {
            }

            public ObservableSource Kkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
                if(boolean0.booleanValue()) {
                    LiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fci, CameraMeteringMode.Spot);
                }
                return LiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fci).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fci), this.fcj, this.fck).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false));
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private static BothControlGimbals z(CameraIndex cameraIndex0) throws Exception {
    }
}

