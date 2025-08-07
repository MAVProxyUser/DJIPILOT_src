package com.dji.industry.pilot.missionflight.mapping;

import android.util.SparseArray;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.missionflight.common.MissionInternalException;
import com.dji.industry.pilot.missionflight.common.operator.ExecutionProgress;
import com.dji.industry.pilot.missionflight.common.operator.MissionDownloadEvent;
import com.dji.industry.pilot.missionflight.common.operator.MissionUploadParameter.Builder;
import com.dji.industry.pilot.missionflight.common.operator.PilotMissionResumeType;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.common.operator.UploadProgress;
import com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener;
import com.dji.industry.pilot.missionflight.common.operator.WaypointMissionV1Impl;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingParameter;
import dji.common.error.DJIError;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSpecialLockRcControl1860.ButtonType;
import dji.midware.data.model.P3.DataSpecialLockRcControl1860;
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

public class MappingMissionOperator implements PilotWaypointMissionControl, WaypointMissionProgressListener {
    interface MappingProgressListener extends WaypointMissionProgressListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress arg1);

        void boo();

        void bop();

        void jL(String arg1);

        void jM(String arg1);

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        void onExecutionStart();

        void st(int arg1);
    }

    static class SetValueCallback implements SetCallback {
        private final CompletableEmitter fDa;
        private final String fDb;

        private SetValueCallback(CompletableEmitter completableEmitter0, String s) {
        }

        SetValueCallback(CompletableEmitter completableEmitter0, String s, com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.1 mappingMissionOperator$10) {
        }

        @Override  // dji.keysdk.callback.SetCallback
        public void onFailure(DJIError dJIError0) {
        }

        @Override  // dji.keysdk.callback.SetCallback
        public void onSuccess() {
        }
    }

    private static final String TAG;
    private final CompositeDisposable cCd;
    private static MappingMissionOperator fCP;
    private final PilotWaypointMissionOperator fCQ;
    private MappingProgressListener fCR;
    private MappingParameter fCS;
    private int fCT;
    private SparseArray fCU;
    private Builder fCV;
    private boolean fCW;
    private CompositeDisposable fCX;

    private MappingMissionOperator() {
        this.fCX = new CompositeDisposable();
        this.cCd = new CompositeDisposable();
        this.fCQ = PilotWaypointMissionOperator.getInstance();
        this.fCQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void Illlllllllllllllll(Long long0) throws Exception {
        DataSpecialLockRcControl1860.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonType.SHUTTER);
        DataSpecialLockRcControl1860.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonType.RECORD);
        DataSpecialLockRcControl1860.getInstance().uf(true).start(new DJIDataCallBack() {
            final MappingMissionOperator fCY;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private int K(int v, int v1) {
    }

    private void Kkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.6 implements ActionCallback {
            final CompletableEmitter cQv;
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.6(MappingMissionOperator mappingMissionOperator0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
                LogUtil.saveLog("MappingMissionOperator", "stop record failed: " + dJIError0.getDescription());
                RuntimeException runtimeException0 = new RuntimeException(dJIError0.getDescription());
                this.cQv.onError(runtimeException0);
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
                this.cQv.onComplete();
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.5 implements ActionCallback {
            final CompletableEmitter cQv;
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.5(MappingMissionOperator mappingMissionOperator0, CompletableEmitter completableEmitter0) {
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

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.7 implements SetCallback {
            final CompletableEmitter cQv;
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.7(MappingMissionOperator mappingMissionOperator0, CompletableEmitter completableEmitter0) {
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

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.3 implements DJIDataCallBack {
            final ObservableEmitter cBN;
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.3(ObservableEmitter observableEmitter0) {
                MappingMissionOperator.this = mappingMissionOperator0;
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
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
    }

    static MappingProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionOperator mappingMissionOperator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0, SparseArray sparseArray0) throws Exception {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
    }

    private SparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0, boolean z, Boolean boolean0) throws Exception {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0, boolean z) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionOperator mappingMissionOperator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Waypoint waypoint0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0, int v, SparseArray sparseArray0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0, SparseArray sparseArray0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.8 implements SetCallback {
            final CompletableEmitter cQv;
            final MappingMissionOperator fCY;
            final Object fCZ;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.8(MappingMissionOperator mappingMissionOperator0, Object object0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                LogUtil.saveLog("MappingMissionOperator", "245 zoom camera set focus ring success " + this.fCZ);
                this.cQv.onComplete();
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, SingleEmitter singleEmitter0) throws Exception {
        if(z) {
            this.fCT = this.fCS.fGV ? this.K(this.fCS.cMK, this.fCS.cIy) : 0;
        }
        else {
            ++this.fCT;
        }
        if(this.fCT == this.fCU.size()) {
            singleEmitter0.onError(MissionInternalException.MAPPING_MISSION_FINISHED);
            return;
        }
        this.fCV.rE(this.fCU.keyAt(this.fCT)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new WaypointMissionV1Impl(((WaypointMission)this.fCU.valueAt(this.fCT))));
        if(!z) {
            this.fCV.Ooooooooooo(0L).rF(0);
        }
        singleEmitter0.onSuccess(this.fCV.bkJ());
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
        return this.fCQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pilotMissionResumeType0);
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingParameter0, false).Wwwwwwwwwwwwwwwwww(new -..Lambda.MappingMissionOperator.cI7nwI9ZNqj_HLpbAsvXTJjU3bk(this, mappingParameter0)).flatMapCompletable(new -..Lambda.MappingMissionOperator.qtFW70u3p63Yee4GfOBE_ZOIZXg(this));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingProgressListener mappingMissionOperator$MappingProgressListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingParameter mappingParameter0, int v) {
    }

    private static ObservableSource Zzzzzz(Throwable throwable0) throws Exception {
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
        this.fCW = true;
        return this.fCQ.bkU();
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public boolean bkY() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blB() {
        MappingProgressListener mappingMissionOperator$MappingProgressListener0 = this.fCR;
        if(mappingMissionOperator$MappingProgressListener0 != null) {
            mappingMissionOperator$MappingProgressListener0.blB();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blC() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blD() {
        MappingProgressListener mappingMissionOperator$MappingProgressListener0 = this.fCR;
        if(mappingMissionOperator$MappingProgressListener0 != null) {
            mappingMissionOperator$MappingProgressListener0.blD();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blE() {
        MappingProgressListener mappingMissionOperator$MappingProgressListener0 = this.fCR;
        if(mappingMissionOperator$MappingProgressListener0 != null) {
            mappingMissionOperator$MappingProgressListener0.blE();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void blF() {
    }

    WaypointMission blH() {
    }

    private boolean bog() {
        MappingParameter mappingParameter0 = this.fCS;
        if(mappingParameter0 == null) {
            return false;
        }
        return mappingParameter0.fGV ? this.fCU.keyAt(this.fCT) == this.fCS.cMK : this.fCT == 0;
    }

    private void boh() {

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.1 implements CompletableObserver {
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.1() {
                MappingMissionOperator.this = mappingMissionOperator0;
                super();
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                LogUtil.saveLog("MappingMissionOperator", "onComplete: loadNextWayline");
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
        if(this.fCU == null) {
            LogUtil.saveLog("MappingMissionOperator", "allWaylineFinished mMissionCursor null");
            return this.fCU != null && this.fCT >= this.fCU.size() - 1 || (this.fCW);
        }
        LogUtil.saveLog("MappingMissionOperator", "allWaylineFinished mMissionCursor " + this.fCT + " ,mMissionSparseArray " + this.fCU.size());
        return this.fCU != null && this.fCT >= this.fCU.size() - 1 || (this.fCW);
    }

    private void boj() {
    }

    private void bok() {
    }

    private void bol() {

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.9 implements SetCallback {
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.9(MappingMissionOperator mappingMissionOperator0) {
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

        class com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.10 implements SetCallback {
            final MappingMissionOperator fCY;

            com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator.10(MappingMissionOperator mappingMissionOperator0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private static Boolean bon() throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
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

    public static MappingMissionOperator getInstance() {
    }

    long getMissionId() {
    }

    private Completable iV(boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void ix(boolean z) {
        this.bom();
        this.bok();
        MappingProgressListener mappingMissionOperator$MappingProgressListener0 = this.fCR;
        if(mappingMissionOperator$MappingProgressListener0 != null) {
            mappingMissionOperator$MappingProgressListener0.ix(z);
        }
        if((z) && (this.fCU != null && this.fCT < this.fCU.size() - 1 && !this.fCW)) {
            this.iV(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
                final MappingMissionOperator fCY;

                @Override  // io.reactivex.CompletableObserver
                public void onComplete() {
                }

                @Override  // io.reactivex.CompletableObserver
                public void onError(Throwable throwable0) {
                }

                @Override  // io.reactivex.CompletableObserver
                public void onSubscribe(Disposable disposable0) {
                }
            });
            return;
        }
        LogUtil.saveLog("MappingMissionOperator", "onExecutionFinish, finish " + z + ", mMissionCursor " + this.fCT + " ,mUserStopped " + this.fCW);
    }

    public static void lambda$2-hHKe-8Lzx981_sNTAvGdJqLNo(MappingMissionOperator mappingMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$9bJ-F_uNU6MsmPYnI1h-f-aGY6M(MappingMissionOperator mappingMissionOperator0, MappingParameter mappingParameter0, SparseArray sparseArray0) {
    }

    public static CompletableSource lambda$A1QsFRjQ8HGY-KGABQ4dhT--G-k(MappingMissionOperator mappingMissionOperator0, Object object0) {
    }

    public static void lambda$AL3xkQKnAFGjFh0r1Q8m2m6hgTE(MappingMissionOperator mappingMissionOperator0, boolean z, SingleEmitter singleEmitter0) {
        mappingMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, singleEmitter0);
    }

    public static ObservableSource lambda$AsEDAEOahgaS5EwnXflD_lKngWQ(Observable observable0) {
    }

    public static ObservableSource lambda$I62ZVbHiEWx8yMCc3rbsU8RpPJo(Throwable throwable0) {
        return MappingMissionOperator.Zzzzzz(throwable0);
    }

    public static void lambda$ILYgSwc5etw-2XjIHAHeRKx0qW0(SingleEmitter singleEmitter0) {
    }

    public static void lambda$LCkM2nIGk-PUhqHi-IFeq1LkLEg(MappingMissionOperator mappingMissionOperator0, MappingParameter mappingParameter0, int v, SparseArray sparseArray0) {
    }

    public static void lambda$Ro0Ql_2-q3wnGtm-4Nzaya87iNM(MappingMissionOperator mappingMissionOperator0, Object object0, CompletableEmitter completableEmitter0) {
        mappingMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, completableEmitter0);
    }

    public static Boolean lambda$SmVy7eiOyKoz4W4KKs5is9iKPN4() {
    }

    public static void lambda$WRl8d6GiXg_LyM5J1RmT2m7T1Vo(MappingMissionOperator mappingMissionOperator0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$XIyPLgP-TycoYSDEBSAJPBjpMIM(MappingMissionOperator mappingMissionOperator0, Long long0) {
    }

    public static void lambda$_zFnR6Vc9KUWtoHvwHXdrOpGMoY(MappingMissionOperator mappingMissionOperator0, ObservableEmitter observableEmitter0) {
        mappingMissionOperator0.OO0000(observableEmitter0);
    }

    public static void lambda$aw6XpITrqHP7jLWKbBN9Xllcg_E(MappingMissionOperator mappingMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$cI7nwI9ZNqj_HLpbAsvXTJjU3bk(MappingMissionOperator mappingMissionOperator0, MappingParameter mappingParameter0, SparseArray sparseArray0) {
        mappingMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingParameter0, sparseArray0);
    }

    public static SparseArray lambda$lI23Rzp9Kyw4wqXf3WZZAuATt3c(MappingMissionOperator mappingMissionOperator0, MappingParameter mappingParameter0, boolean z, Boolean boolean0) {
        return mappingMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingParameter0, z, boolean0);
    }

    public static void lambda$p19MC96ufKMklzl2PDwoL260qD0(MappingMissionOperator mappingMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$qtFW70u3p63Yee4GfOBE_ZOIZXg(MappingMissionOperator mappingMissionOperator0, SparseArray sparseArray0) {
    }

    public static CompletableSource lambda$rdzJhq79oXbsB1d5XmrgvW2wFb8(MappingMissionOperator mappingMissionOperator0, SparseArray sparseArray0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void onDisconnect() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void onExecutionStart() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
    public void onUploadStart() {
        if(this.fCR != null) {
            if(this.bog()) {
                this.fCR.onUploadStart();
                return;
            }
            this.fCR.boo();
        }
    }

    void rH(int v) {
    }

    private void setCameraMode() {
    }
}

