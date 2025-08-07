package com.dji.industry.pilot.missionflight.mapping;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.flightbase.ControlButtonContainer;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.manualflight.BaseFpvActivity.BaseSwapBehavior;
import com.dji.industry.pilot.manualflight.BaseFpvActivity;
import com.dji.industry.pilot.missionflight.common.MissionInternalException;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.widget.MissionExecutionProgressPanel;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView.EventListener;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.mapping.map.MappingMapPanel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingWaylineSelectView;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionCheckListDialog;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil.DialogCompletionCallback;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionUploadToastDialog;
import com.dji.industry.pilot.upgrade.FirmwareForceUpgradeLogic;
import com.dji.industry.pilot.view.SwappableLayout.Behavior;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import io.reactivex.CompletableObserver;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class MappingActivity extends BaseFpvActivity implements View.OnClickListener, View {
    private static final String TAG;
    private Disposable dMB;
    private SimpleDialog dUG;
    private MissionWorkMode dro;
    private MappingMapPanel fCA;
    private MappingWaylineSelectView fCB;
    private MissionExecutionProgressPanel fCC;
    Presenter fCD;
    private MappingComponent fCE;
    private MissionCheckListDialog fCF;
    private MappingCheckListView fCG;
    private boolean fCH;
    private MissionUploadToastDialog fCI;
    private boolean fCJ;
    public static final String fCv;
    public static final String fCw;
    private ControlButtonContainer fCx;
    private RelativeLayout fCy;
    private Button fCz;
    private Handler mHandler;

    private void Illllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwww(SingleEmitter singleEmitter0) {
        singleEmitter0.onError(MissionInternalException.USER_CANCEL);
    }

    private void Wwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void Wwwwwwwwww(Bundle bundle0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static ControlButtonContainer Wwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static MappingMapPanel Wwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static MissionExecutionProgressPanel Wwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
        return mappingActivity0.mCompositeDisposable;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static MissionCheckListDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
        return mappingActivity0.fCF;
    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0, boolean z) {
        mappingActivity0.iS(z);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogCompletionCallback missionDialogUtil$DialogCompletionCallback0, DialogCompletionCallback missionDialogUtil$DialogCompletionCallback1) {
        MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, missionDialogUtil$DialogCompletionCallback0, missionDialogUtil$DialogCompletionCallback1);
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MissionType missionType0, long v) {
        MappingActivity.eQz = System.currentTimeMillis();
        Intent intent0 = new Intent(context0, MappingActivity.class);
        intent0.putExtra("mission_type", missionType0);
        intent0.putExtra("mission_id", v);
        return intent0;
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0, SimpleDialog simpleDialog0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0, Disposable disposable0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0, Throwable throwable0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingActivity mappingActivity0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecuteState executeState0) {
        if(this.fCC != null) {
            switch(executeState0.getState()) {
                case 0: {
                    if(this.fCF != null && (this.fCF.isShowing())) {
                        this.fCF.dismiss();
                    }
                    MissionExecutionProgressPanel missionExecutionProgressPanel0 = this.fCC;
                    if(missionExecutionProgressPanel0 == null) {
                        this.bnT();
                    }
                    else {
                        missionExecutionProgressPanel0.setVisibility(0);
                    }
                    this.fCJ = false;
                    return;
                }
                case 1: {
                    this.fCC.rL(executeState0.boZ());
                    this.fCC.rK(executeState0.bkw());
                    int v = executeState0.getProgress();
                    this.fCC.rJ(v);
                    this.fCJ = false;
                    return;
                }
                case 2: {
                    this.fCC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", true, false);
                    if(!this.fCJ) {
                        this.aZo();
                        this.fCJ = true;
                        return;
                    }
                    return;
                }
                case 3: {
                    this.fCJ = false;
                    this.fCC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", true, true);
                    return;
                }
                case 4: {
                    this.fCJ = false;
                    this.Wwwwwwwwwwwww(false, true);
                    return;
                }
                case 5: {
                    this.fCC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", true, true);
                    this.fCJ = false;
                    return;
                }
                case 6: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.fCC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Aircraft disconnected", false, false);
            return;
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.1 implements EventListener {
            final MappingActivity fCK;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.1(MappingActivity mappingActivity0) {
            }

            private void Illlllllllllllllllllllllllll(Throwable throwable0) throws Exception {
                this.fCK.fCG.bpI();
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void Pg() {
            }

            private void Vb() throws Exception {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void bnZ() {
                MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK);
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void boa() {
            }

            private void bob() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void cancel() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void i(float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void iT(boolean z) {
            }

            public static void lambda$bctA-V1IlxbWtdy-nOhh84G7AKE(com.dji.industry.pilot.missionflight.mapping.MappingActivity.1 mappingActivity$10, Throwable throwable0) {
                mappingActivity$10.Illlllllllllllllllllllllllll(throwable0);
            }

            public static void lambda$p3kWjrQWbk2PJk6vFF5euXTjBOs(com.dji.industry.pilot.missionflight.mapping.MappingActivity.1 mappingActivity$10) {
            }

            public static void lambda$yq4i6J2TjRTf_nf_1GIIPKS0PpI(com.dji.industry.pilot.missionflight.mapping.MappingActivity.1 mappingActivity$10) {
                mappingActivity$10.Vb();
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void retry() {
                if(MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK) != null && !MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK).isDisposed()) {
                    MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK).dispose();
                }
                this.fCK.fCD.bkQ().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
                    final com.dji.industry.pilot.missionflight.mapping.MappingActivity.1 fCL;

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
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void start() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrepareState prepareState0) {
        LogUtil.d("MappingActivity", "updatePrepareState: " + prepareState0.getState());
        MappingCheckListView mappingCheckListView0 = this.fCG;
        if(mappingCheckListView0 != null) {
            mappingCheckListView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(prepareState0);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public int aXU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public boolean aXV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void aXW() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public Behavior aYF() {
        return new BaseSwapBehavior() {
            final MappingActivity fCK;

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean aM(android.view.View view0) {
            }
        };
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void aYP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void aYe() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public boolean aZn() {
    }

    public MappingComponent bnC() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public Single bnD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void bnE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void bnF() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void bnG() {
        this.eQJ.bda();
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public Single bnH() {
        return MissionDialogUtil.Uuuuu(this);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public Single bnI() {
        return MissionDialogUtil.Uuuuuu(this);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void bnJ() {
        if(this.fCI != null && (this.fCI.isShowing())) {
            AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingActivity.plUsX5XMxmIwub5wGxiJES3AfdE(this), 1L, TimeUnit.SECONDS);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void bnK() {
    }

    private void bnL() {
        if(FirmwareForceUpgradeLogic.getInstance().bFq()) {
            FirmwareForceUpgradeLogic.getInstance().aWY();
            return;
        }
        this.fCD.bod().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final MappingActivity fCK;

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
                MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK).setEnabled(true);
                MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK, throwable0);
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        });
    }

    private void bnM() {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.3 implements CompletableObserver {
            final MappingActivity fCK;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.3(MappingActivity mappingActivity0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
                MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK, throwable0);
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private void bnN() {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.5 implements CompletableObserver {
            final MappingActivity fCK;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.5(MappingActivity mappingActivity0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                LogUtil.d("MappingActivity", "onComplete: loadMission");
                MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCK).setEnabled(true);
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private void bnO() {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.6 implements CompletableObserver {
            final MappingActivity fCK;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.6() {
                MappingActivity.this = mappingActivity0;
                super();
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

    private void bnP() {
        this.fCD.bkT().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final MappingActivity fCK;

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                MappingActivity.Wwwwwwwwwwwwwwwwwww(this.fCK).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        });
    }

    private void bnQ() {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.8 implements CompletableObserver {
            final MappingActivity fCK;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.8() {
                MappingActivity.this = mappingActivity0;
                super();
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
                MappingActivity.Wwwwwwwwwwwwwwwwww(MappingActivity.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(throwable0.getMessage(), false, true);
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private void bnR() {
    }

    private void bnS() {
    }

    private void bnT() {
        this.fCC = new MissionExecutionProgressPanel(this);
        int v = (int)(((float)AndUtil.OO00000(this)) - AndUtil.getDimension(0x7F0705D8) * 2.0f);  // dimen:manual_map_width
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(Math.min(((int)AndUtil.getDimension(0x7F07071D)), v), ((int)AndUtil.getDimension(0x7F07070C)));  // dimen:mission_execution_flight_info_width
        relativeLayout$LayoutParams0.addRule(14);
        relativeLayout$LayoutParams0.addRule(12);
        this.fCC.setGravity(17);
        this.fCy.addView(this.fCC, relativeLayout$LayoutParams0);
        this.fCC.setVisibility(8);
    }

    private void bnU() {
    }

    private void bnV() {
    }

    private void bnW() {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.9 implements CompletableObserver {
            final MappingActivity fCK;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.9(MappingActivity mappingActivity0) {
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

    private void bnX() {
        this.fCI.dismiss();
    }

    private void bnY() {
    }

    private void handleError(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void iQ(boolean z) {
    }

    private void iR(boolean z) {

        class com.dji.industry.pilot.missionflight.mapping.MappingActivity.4 implements CompletableObserver {
            final MappingActivity fCK;
            final boolean fCN;

            com.dji.industry.pilot.missionflight.mapping.MappingActivity.4(boolean z) {
                MappingActivity.this = mappingActivity0;
                this.fCN = z;
                super();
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

    private void iS(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void jI(String s) {
    }

    public void jJ(String s) {
    }

    public void jK(String s) {
    }

    public static void lambda$-ISUk3u7KwljRzoGCcYQuZockKc(MappingActivity mappingActivity0) {
    }

    public static void lambda$2t5F0bxNLErclKiUYCMKVRyDj6E(MappingActivity mappingActivity0) {
    }

    public static void lambda$DY5lEliFXhgFnoHEGzbAPlCEBew(MappingActivity mappingActivity0) {
        mappingActivity0.bnY();
    }

    public static void lambda$OyKvI6IpDuqC5NWFiGTzLpQeang(MappingActivity mappingActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$fdLLq7GdLQALzO7JW7BKP0UwilQ(MappingActivity mappingActivity0) {
        mappingActivity0.bnV();
    }

    public static void lambda$plUsX5XMxmIwub5wGxiJES3AfdE(MappingActivity mappingActivity0) {
    }

    public static void lambda$u_Fwei75wQuqrTas2pcq4I127xA(SingleEmitter singleEmitter0) {
        MappingActivity.Wwww(singleEmitter0);
    }

    public static void lambda$xPq42bGyDbnrehKUYa3qXRVuuOI(MappingActivity mappingActivity0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onBackPressed() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onMultiRcControlFlightStateChanged(MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void sq(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void sr(int v) {
        LogUtil.saveLog("MappingActivity", "hideExecutionPanel, delay = " + v);
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.postDelayed(new -..Lambda.MappingActivity.DY5lEliFXhgFnoHEGzbAPlCEBew(this), ((long)v));
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$View
    public void ss(int v) {
    }

    class com.dji.industry.pilot.missionflight.mapping.MappingActivity.11 {
        static final int[] fCM;

        static {
        }
    }

}

