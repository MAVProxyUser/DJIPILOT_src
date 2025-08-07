package com.dji.industry.pilot.missionflight.strip;

import android.util.SparseArray;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.missionflight.common.operator.ExecutionProgress;
import com.dji.industry.pilot.missionflight.common.operator.MissionDownloadEvent;
import com.dji.industry.pilot.missionflight.common.operator.MissionUploadParameter.Builder;
import com.dji.industry.pilot.missionflight.common.operator.PilotMissionResumeType;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.common.operator.UploadProgress;
import com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripParameter;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.error.DJIError;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class StripMissionOperator implements PilotWaypointMissionControl, WaypointMissionProgressListener {
    static class SetValueCallback implements SetCallback {
        private final CompletableEmitter fDa;
        private final String fDb;

        private SetValueCallback(CompletableEmitter completableEmitter0, String s) {
        }

        SetValueCallback(CompletableEmitter completableEmitter0, String s, com.dji.industry.pilot.missionflight.strip.StripMissionOperator.1 stripMissionOperator$10) {
        }

        @Override  // dji.keysdk.callback.SetCallback
        public void onFailure(DJIError dJIError0) {
        }

        @Override  // dji.keysdk.callback.SetCallback
        public void onSuccess() {
        }
    }

    interface StripProgressListener extends WaypointMissionProgressListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress arg1);

        void boo();

        void bop();

        void jL(String arg1);

        void jM(String arg1);

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        void onExecutionStart();

        void st(int arg1);
    }

    private static final String TAG;
    private final CompositeDisposable cCd;
    private final PilotWaypointMissionOperator fCQ;
    private int fCT;
    private SparseArray fCU;
    private Builder fCV;
    private boolean fCW;
    private CompositeDisposable fCX;
    private StripParameter fJA;
    private static StripMissionOperator fJy;
    private StripProgressListener fJz;

    private void Illlllllllllllllll(Long long0) throws Exception {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.4 implements DJIDataCallBack {
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.4(StripMissionOperator stripMissionOperator0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                LogUtil.d("StripMissionOperator", "set Rc lock on X7 success");
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.6 implements ActionCallback {
            final CompletableEmitter cQv;
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.6(StripMissionOperator stripMissionOperator0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
                this.cQv.onComplete();
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.5 implements ActionCallback {
            final CompletableEmitter cQv;
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.5(CompletableEmitter completableEmitter0) {
                StripMissionOperator.this = stripMissionOperator0;
                this.cQv = completableEmitter0;
                super();
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private static void Kkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.7 implements SetCallback {
            final CompletableEmitter cQv;
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.7(StripMissionOperator stripMissionOperator0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private void OO0000(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.3 implements DJIDataCallBack {
            final ObservableEmitter cBN;
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.3(ObservableEmitter observableEmitter0) {
                StripMissionOperator.this = stripMissionOperator0;
                this.cBN = observableEmitter0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Ooooooooo(long v) {
        this.boj();
        StripProgressListener stripMissionOperator$StripProgressListener0 = this.fJz;
        if(stripMissionOperator$StripProgressListener0 != null) {
            stripMissionOperator$StripProgressListener0.Ooooooooo(v);
        }
    }

    private static void Www(SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
        PilotWaypointMissionOperator pilotWaypointMissionOperator0 = this.fCQ;
        if(pilotWaypointMissionOperator0 != null) {
            pilotWaypointMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1);
        }
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
        return observable0.flatMap(-..Lambda.StripMissionOperator.4J1EQbBaXm_ZpdFjgybZ05zUUHQ.INSTANCE);
    }

    static StripProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionOperator stripMissionOperator0) {
        return stripMissionOperator0.fJz;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0, SparseArray sparseArray0) throws Exception {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter0, true).Wwwwwwwwwwwwwwwwww(new -..Lambda.StripMissionOperator.QvWCZW1DNTjZotatsK-kZEasIwE(this, stripParameter0)).flatMapCompletable(new -..Lambda.StripMissionOperator.p-gfVuONSxdfXZdfwfuGM0F2TL0(this));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
    }

    private SparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0, boolean z, Boolean boolean0) throws Exception {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0, boolean z) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionOperator stripMissionOperator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Waypoint waypoint0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0, int v, SparseArray sparseArray0) throws Exception {
        this.fJA = stripParameter0;
        this.fCU = sparseArray0;
        this.fCT = v;
        this.fCV = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter0.fDG).jw(stripParameter0.fDI).Sss(stripParameter0.cIv).Ss(stripParameter0.cLS).rD(stripParameter0.cIy).Ooooooooooo(stripParameter0.cIz).jx(stripParameter0.cIJ).rF(stripParameter0.cIA);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0, SparseArray sparseArray0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.8 implements SetCallback {
            final CompletableEmitter cQv;
            final Object fCZ;
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.8(StripMissionOperator stripMissionOperator0, Object object0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                LogUtil.saveLog("StripMissionOperator", "245 zoom camera set focus ring fail: " + dJIError0.getDescription());
                RuntimeException runtimeException0 = new RuntimeException(dJIError0.getDescription());
                this.cQv.onError(runtimeException0);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0) {
        StripProgressListener stripMissionOperator$StripProgressListener0 = this.fJz;
        if(stripMissionOperator$StripProgressListener0 != null) {
            stripMissionOperator$StripProgressListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executionProgress0);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripProgressListener stripMissionOperator$StripProgressListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripParameter stripParameter0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter0, true).Wwwwwwwwwwwwwwwwww(new -..Lambda.StripMissionOperator.ykF029kDqGREd54pBmNqaN_pHaU(this, stripParameter0, v)).subscribe();
    }

    private static ObservableSource Zzzzzz(Throwable throwable0) throws Exception {
        return Observable.timer(3L, TimeUnit.SECONDS);
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkQ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkR() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkS() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkT() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkU() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public boolean bkY() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blB() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blC() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blF() {
    }

    WaypointMission blH() {
    }

    private boolean bog() {
    }

    private void boh() {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.1 implements CompletableObserver {
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.1(StripMissionOperator stripMissionOperator0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    public boolean boi() {
    }

    private void boj() {
    }

    private void bok() {
    }

    private void bol() {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.9 implements SetCallback {
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.9(StripMissionOperator stripMissionOperator0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void bom() {
        if((CommonUtil.isPM420Platform()) && (CommonUtil.isCameraMatch(0, CameraType.DJICameraTypeFC6540))) {
            CameraKey cameraKey0 = CameraKey.createLensKey("MeteringMode", 0, 0);
            KeyManager keyManager0 = KeyManager.getInstance();
            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.10 stripMissionOperator$100 = new SetCallback() {
                final StripMissionOperator fJB;

                {
                    StripMissionOperator.this = stripMissionOperator0;
                    super();
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                }
            };
            keyManager0.setValue(cameraKey0, MeteringMode.SPOT, stripMissionOperator$100);
        }
    }

    private static Boolean bon() throws Exception {
    }

    public int brp() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((StripParameter)object0));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable cb(Object object0) {
    }

    private CompletableSource cc(Object object0) throws Exception {
    }

    void destroy() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    public static StripMissionOperator getInstance() {
    }

    long getMissionId() {
    }

    private Completable iV(boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void ix(boolean z) {

        class com.dji.industry.pilot.missionflight.strip.StripMissionOperator.2 implements CompletableObserver {
            final StripMissionOperator fJB;

            com.dji.industry.pilot.missionflight.strip.StripMissionOperator.2(StripMissionOperator stripMissionOperator0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                StripMissionOperator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJB).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
                LogUtil.saveLog("StripMissionOperator", "onSubscribe: loadNextWayline");
            }
        }

    }

    public static void lambda$-1rzY5On5q9hvVyAQlbAbCAM_Fg(StripMissionOperator stripMissionOperator0, StripParameter stripParameter0, SparseArray sparseArray0) {
    }

    public static ObservableSource lambda$3aaPd_wpRqBAEwDv_xYeFIhFqP8(Observable observable0) {
    }

    public static ObservableSource lambda$4J1EQbBaXm_ZpdFjgybZ05zUUHQ(Throwable throwable0) {
        return StripMissionOperator.Zzzzzz(throwable0);
    }

    public static void lambda$5kAmSTY4SE2W5FwcywtgauCS0O4(StripMissionOperator stripMissionOperator0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$74PAYKhbsJ3UMybVcbKjLCN0KBk(SingleEmitter singleEmitter0) {
    }

    public static void lambda$7IG8IVLiYvNxq96ExkyOwpNc9AM(StripMissionOperator stripMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static SparseArray lambda$7MPL2g5smSEjJGFSy5r0aLJM88I(StripMissionOperator stripMissionOperator0, StripParameter stripParameter0, boolean z, Boolean boolean0) {
        return stripMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter0, z, boolean0);
    }

    public static void lambda$DScBE5SPOHAK01M79wXcJTKBo_M(StripMissionOperator stripMissionOperator0, Long long0) {
    }

    public static void lambda$FW1DlzBHVKG5AeIcLuF9nt50BDo(CompletableEmitter completableEmitter0) {
    }

    public static Boolean lambda$Gs-6P5MpGh1yrCwJt5HWceGf6u4() {
    }

    public static void lambda$J26pdrTzplOYNyGxc1u53Tubu6c(StripMissionOperator stripMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$J9yd2vNBZjb3EnUzIBUsy5FAFtY(StripMissionOperator stripMissionOperator0, boolean z, SingleEmitter singleEmitter0) {
    }

    public static void lambda$QvWCZW1DNTjZotatsK-kZEasIwE(StripMissionOperator stripMissionOperator0, StripParameter stripParameter0, SparseArray sparseArray0) {
    }

    public static void lambda$Rgav9szeouLDzsJhaD0LlLDMeRs(StripMissionOperator stripMissionOperator0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$lrH-PCyc-ttVZ7i18N0Ex8B1IBU(StripMissionOperator stripMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$p-gfVuONSxdfXZdfwfuGM0F2TL0(StripMissionOperator stripMissionOperator0, SparseArray sparseArray0) {
    }

    public static void lambda$pmjIEURpcNHutjdSk0TTsP4cdLY(StripMissionOperator stripMissionOperator0, Object object0, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$taGQGdEfsi0u2CWmPlNu4GXEkrs(StripMissionOperator stripMissionOperator0, SparseArray sparseArray0) {
    }

    public static void lambda$ykF029kDqGREd54pBmNqaN_pHaU(StripMissionOperator stripMissionOperator0, StripParameter stripParameter0, int v, SparseArray sparseArray0) {
    }

    public static CompletableSource lambda$z7Yx7VvY1LoitTQ2ZlwOkwX0w_g(StripMissionOperator stripMissionOperator0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void onDisconnect() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void onExecutionStart() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void onUploadStart() {
        if(this.fJz != null) {
            if(this.bog()) {
                this.fJz.onUploadStart();
                return;
            }
            this.fJz.boo();
        }
    }

    void rH(int v) {
    }

    private void setCameraMode() {
    }
}

