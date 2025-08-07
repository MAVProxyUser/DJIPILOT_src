package com.dji.industry.pilot.missionflight.waypoint;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.FrameLayout.LayoutParams;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.data.service.AircraftService;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.flightbase.ControlButtonContainer;
import com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.manualflight.BaseFpvActivity.BaseSwapBehavior;
import com.dji.industry.pilot.manualflight.BaseFpvActivity;
import com.dji.industry.pilot.missionflight.common.MissionInternalException;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.operator.PilotMissionResumeType;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.common.widget.MissionExecutionProgressPanel;
import com.dji.industry.pilot.missionflight.map.WaypointMapPanel;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView.EventListener;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog.ActionListener;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview.SelectItemListener;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreviewDialog;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionCheckListDialog;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.CheckListener;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.Model;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel.OnMissionControlListener;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel;
import com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditBtnHintDialog.EditType;
import com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditPanel;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.pilot.view.SwappableLayout.Behavior;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.google.gson.reflect.TypeToken;
import com.hwangjr.rxbus.RxBus;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableObserver;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class WaypointActivity extends BaseFpvActivity implements View.OnClickListener, View {
    private static final String TAG;
    private Disposable dMB;
    private SimpleDialog dUG;
    private MissionWorkMode dro;
    MissionExecutionProgressPanel fCC;
    private MissionCheckListDialog fCF;
    private MappingCheckListView fCG;
    private boolean fCH;
    private boolean fCJ;
    WaypointSettingsManager fCn;
    public static final String fCv;
    public static final String fCw;
    private ControlButtonContainer fCx;
    private RelativeLayout fCy;
    private Button fCz;
    public static final String fPU;
    public static final String fPV;
    public static final String fPW;
    private WaypointMapPanel fPX;
    private WaypointEditPanel fPY;
    private MissionSimpleInfoPanel fPZ;
    private GoAroundControlView fQa;
    Presenter fQb;
    private WaypointComponent fQc;
    private MissionDroneCheckDialog fQd;
    private PreciseMapPreviewDialog fQe;
    private SlidingDialog fQf;
    private android.view.View fQg;
    private OnMissionControlListener fQh;

    public WaypointActivity() {
        this.fCH = true;
        this.fQf = null;
        this.fCJ = false;
        this.fQh = new OnMissionControlListener() {
            final WaypointActivity fQi;

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel$OnMissionControlListener
            public void bsK() {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel$OnMissionControlListener
            public void onClickCancel() {
                WaypointActivity.Wwwwwwwwwwwwwwwwwwwww(this.fQi);
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel$OnMissionControlListener
            public void onClickSave() {
            }
        };
    }

    private void Cccccccc(Throwable throwable0) {
        if((throwable0 instanceof WaypointException)) {
            switch(com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.18.fCM[((WaypointException)throwable0).getWaypointMissionError().ordinal()]) {
                case 1: {
                    this.jJ(throwable0.getMessage());
                    return;
                }
                case 2: {
                    this.jK(throwable0.getMessage());
                    return;
                }
                case 3: 
                case 4: 
                case 5: {
                    break;
                }
                default: {
                    ToastBox.dh(throwable0.getMessage());
                    return;
                }
            }
            ToastBox.dh(throwable0.getMessage());
            return;
        }
        if(throwable0 != null && throwable0 != MissionInternalException.USER_CANCEL) {
            ToastBox.dh(throwable0.getMessage());
        }
    }

    private void Illl(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.16 implements OnEventListener {
            final CompletableEmitter cQv;
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.16(WaypointActivity waypointActivity0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    public static Intent Uuuuuuu(Context context0) {
        WaypointActivity.eQz = System.currentTimeMillis();
        return new Intent(context0, WaypointActivity.class).putExtra("waypoint_mission_recover", true);
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void Wwwwwwwwww(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void Wwwwwwwwww(String s, boolean z) {
    }

    static CompositeDisposable Wwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
        return waypointActivity0.mCompositeDisposable;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static WaypointEditPanel Wwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static MappingCheckListView Wwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.2 implements SelectItemListener {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.2(WaypointActivity waypointActivity0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview$SelectItemListener
            public void R(int v, int v1) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview$SelectItemListener
            public void onSelect(int v) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static MissionCheckListDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v, MissionType missionType0, boolean z) {
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0, SimpleDialog simpleDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0, Throwable throwable0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model missionDroneCheckDialog$Model0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.3 implements CheckListener {
            final CompletableEmitter cQv;
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.3(WaypointActivity waypointActivity0, CompletableEmitter completableEmitter0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog$CheckListener
            public void onCancel() {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog$CheckListener
            public void onConfirm() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditType waypointEditBtnHintDialog$EditType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, DialogInterface dialogInterface0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, android.view.View view0, int v, CharSequence charSequence0) {
        materialDialog0.dismiss();
        if(v == 1) {
            singleEmitter0.onSuccess(PilotMissionResumeType.NEXT_POINT);
            return;
        }
        if(v == 2) {
            singleEmitter0.onSuccess(PilotMissionResumeType.DOUBLE_NEXT_POINT);
            return;
        }
        singleEmitter0.onSuccess(PilotMissionResumeType.BREAK_POINT);
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model missionDroneCheckDialog$Model0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecuteState executeState0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) {
        if(this.fCF == null) {
            this.fCG = new MappingCheckListView(this);
            this.fCG.setMissionCheckListViewListener(new EventListener() {
                final WaypointActivity fQi;

                private void Illlllllllllllllllllllllllll(Throwable throwable0) throws Exception {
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
                }

                @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
                public void boa() {
                    if(WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi) != null) {
                        WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi).dismiss();
                        WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi, null);
                    }
                }

                private void bob() {
                    WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwww(this.fQi).Wwwwwwwwwwwwwwwwwwwwwwww(this.fQi.fQb.bkR().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointActivity.1.iU2GYkfBdZ-Cdne7ObO1HX0l7ek(this), new -..Lambda.WaypointActivity.1.VpeM6aWD31QcAryyKpUstN-cBrY(this)));
                }

                @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
                public void cancel() {
                    if(WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi) != null && !WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi).isDisposed()) {
                        LogUtil.saveLog("WaypointActivity", "mission check list cancel, dispose upload disposable");
                        WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi).dispose();
                    }
                    this.fQi.fCz.setEnabled(true);
                    WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQi).dismiss();
                    this.fQi.fQb.bkR().ehu().subscribe();
                }

                @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
                public void i(float f) {
                }

                @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
                public void iT(boolean z) {
                }

                public static void lambda$9iUM5_UrtqTPyOZWcccERZKxkfA(com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1 waypointActivity$10) {
                }

                public static void lambda$VpeM6aWD31QcAryyKpUstN-cBrY(com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1 waypointActivity$10, Throwable throwable0) {
                    waypointActivity$10.Illlllllllllllllllllllllllll(throwable0);
                }

                public static void lambda$iU2GYkfBdZ-Cdne7ObO1HX0l7ek(com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1 waypointActivity$10) {
                }

                @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
                public void retry() {

                    class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1.1 implements CompletableObserver {
                        final com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1 fQj;

                        com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1.1() {
                            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.1.this = waypointActivity$10;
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

                @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
                public void start() {
                }
            });
            this.fCF = new MissionCheckListDialog(this, this.fCG);
        }
        this.fCG.setValue(mappingCheckListModel0);
        this.fCG.iZ(this.getIntent().getBooleanExtra("waypoint_mission_create_on_fly", false));
        if(!this.fCF.isShowing()) {
            this.fCF.show();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrepareState prepareState0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep goAroundStep0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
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

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.13 extends BaseSwapBehavior {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.13(WaypointActivity waypointActivity0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
                if(view0 == this.fQi.fPX && swappableLayout$ViewState0 == ViewState.Maximal) {
                    this.fQi.fCH = true;
                    this.fQi.js(true);
                    this.fQi.fCx.setVisibility(0);
                }
                return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, swappableLayout$ViewState0);
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean aM(android.view.View view0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void aYP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void aYe() {
        if(!ProductTypeUtils.Illlllllllllllll(GlobalParamsManager.getInstance().bNK())) {
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)this.eQL.getLayoutParams();
            frameLayout$LayoutParams0.gravity = 0x800053;
            this.eQL.setLayoutParams(frameLayout$LayoutParams0);
            this.eQL.setVisible(true);
            return;
        }
        if(this.eQL != null) {
            FrameLayout.LayoutParams frameLayout$LayoutParams1 = (FrameLayout.LayoutParams)this.eQL.getLayoutParams();
            frameLayout$LayoutParams1.gravity = 0x800055;
            this.eQL.setLayoutParams(frameLayout$LayoutParams1);
            this.eQL.setVisible(false);
        }
        if(this.eQI != null) {
            this.eQI.setVisible(true);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public boolean aZn() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void bnE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public Single bnH() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public Single bnI() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void bnK() {
    }

    private void bnL() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.9 implements CompletableObserver {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.9(WaypointActivity waypointActivity0) {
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

    private void bnM() {
    }

    private void bnO() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.8 implements CompletableObserver {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.8(WaypointActivity waypointActivity0) {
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
        this.fQb.bkT().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final WaypointActivity fQi;

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                LogUtil.d("WaypointActivity", "onComplete: pauseMission");
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        });
    }

    private void bnQ() {
        this.fQb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType.BREAK_POINT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final WaypointActivity fQi;

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                LogUtil.d("WaypointActivity", "onComplete: resumeMission");
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        });
    }

    private void bnR() {
    }

    private void bnS() {
        if(LiveShareStreamManager.getInstance().avg()) {
            new Builder(this).fY(0x7F110102).gs(0x7F1100E4).gA(0x7F1100E0).gj(0x7F111103).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointActivity.ZmGFLpO8VW0HWegyA5FKIVVHUPc(this)).QZ();  // string:app_tip "Tips"
            return;
        }
        if(this.dro != MissionWorkMode.EDIT && this.dro != MissionWorkMode.EDIT_ON_FLY && this.dro != MissionWorkMode.EDIT_GO_AROUND) {
            if(this.dro != MissionWorkMode.RUNNING && this.dro != MissionWorkMode.PAUSED) {
                this.finish();
                return;
            }
            MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.WaypointActivity.YYFx0FmgQCWsxmy5KNwlvZidU1Y(this));
            return;
        }
        if(this.fQb.boe()) {
            MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.WaypointActivity.uoaxLHGuk8bfcSjvXHmAhFQZdlU(this), new -..Lambda.haERVNFrWMrHzO6NiTQvljNyr1k(this));
            return;
        }
        if(this.dro == MissionWorkMode.EDIT_GO_AROUND) {
            MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.WaypointActivity.CLhIvVQtBk_lZSmvmh1RNXWvaEc(this), null);
            return;
        }
        this.finish();
    }

    private void bnT() {
    }

    private void bnU() {
        this.iR(true);
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public Single bsA() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void bsB() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void bsC() {
        MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this, null);
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void bsD() {
        MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwww(this, null);
    }

    private void bsE() {
    }

    private void bsF() {
    }

    private void bsG() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.12 implements CompletableObserver {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.12(WaypointActivity waypointActivity0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
                this.fQi.fCC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(throwable0.getMessage(), true, false);
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private void bsH() throws Exception {
    }

    private void bsI() {
        this.fQb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode.PREVIEW);
    }

    public WaypointComponent bso() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void bsp() {
    }

    private void bsq() {
        if(this.fQe != null && (this.fQe.isShowing())) {
            this.fQe.dismiss();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public Completable bsr() {
    }

    private void bss() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.5 implements CompletableObserver {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.5() {
                WaypointActivity.this = waypointActivity0;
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

    private void bst() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.7 implements CompletableObserver {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.7(WaypointActivity waypointActivity0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                this.fQi.fCz.setEnabled(false);
                this.fQi.dMB = disposable0;
                this.fQi.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        }

    }

    private boolean bsu() {
        return this.dro == MissionWorkMode.RUNNING || this.dro == MissionWorkMode.PAUSED || this.dro == MissionWorkMode.RUNNING_MONITOR;
    }

    private void bsv() {
    }

    private void bsw() {
    }

    private void bsx() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.14 implements ActionListener {
            final WaypointActivity fQi;
            final List fQk;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.14(WaypointActivity waypointActivity0, List list0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog$ActionListener
            public void jt(boolean z) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog$ActionListener
            public void ju(boolean z) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog$ActionListener
            public void onCancel() {
            }
        }

    }

    private void bsy() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.15 implements com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundGuideDialog.ActionListener {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.15(WaypointActivity waypointActivity0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundGuideDialog$ActionListener
            public void bsJ() {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundGuideDialog$ActionListener
            public void onCancel() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public Completable bsz() {
    }

    private void iR(boolean z) {
        this.fQb.bof().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver(z) {
            final boolean fCN;
            final WaypointActivity fQi;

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

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void initializeInjector() {
    }

    private void jJ(String s) {
    }

    private void jK(String s) {
    }

    private void js(boolean z) {
        if(this.fCC != null) {
            int v = 8;
            if(this.bsu()) {
                MissionExecutionProgressPanel missionExecutionProgressPanel0 = this.fCC;
                if(z) {
                    v = 0;
                }
                missionExecutionProgressPanel0.setVisibility(v);
                return;
            }
            this.fCC.setVisibility(8);
        }
    }

    public static void lambda$1Ut4B1eZPOtQuaGyFuM4civdroU(WaypointActivity waypointActivity0) {
    }

    public static void lambda$54vwb8Yviji2qlHFYgsdAmQqhWk(WaypointActivity waypointActivity0) {
    }

    public static void lambda$CLhIvVQtBk_lZSmvmh1RNXWvaEc(WaypointActivity waypointActivity0) {
    }

    public static void lambda$Fdb7OoXjb0qap2OOYOwoSGW8CSI(SingleEmitter singleEmitter0, MaterialDialog materialDialog0, android.view.View view0, int v, CharSequence charSequence0) {
    }

    public static void lambda$G2BDOt_SahuvdRKGn0H99w-wzzk(WaypointActivity waypointActivity0) {
        waypointActivity0.bsI();
    }

    public static void lambda$N8Hvdnic4mimpHADgM8P9fyOXHA(WaypointActivity waypointActivity0) {
        waypointActivity0.bsG();
    }

    public static void lambda$Pem-zEMDmhfh2uH1hcEVnjxFwxk(WaypointActivity waypointActivity0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$YYFx0FmgQCWsxmy5KNwlvZidU1Y(WaypointActivity waypointActivity0) {
        waypointActivity0.bsE();
    }

    public static void lambda$ZiWONcZOYe5eMXz1XiwODE-jn8c(WaypointActivity waypointActivity0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$ZmGFLpO8VW0HWegyA5FKIVVHUPc(WaypointActivity waypointActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ojXszt1JUqXnblczaC17wanlMtk(SingleEmitter singleEmitter0, DialogInterface dialogInterface0) {
        WaypointActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleEmitter0, dialogInterface0);
    }

    public static void lambda$pzBiepbcuD5VFLZ7lRUG8Wxsx0w(WaypointActivity waypointActivity0, DialogInterface dialogInterface0) {
    }

    public static void lambda$uoaxLHGuk8bfcSjvXHmAhFQZdlU(WaypointActivity waypointActivity0) {
    }

    public static void lambda$wGFpEWG45q_IkCPgINhcpexDPAk(WaypointActivity waypointActivity0, EditType waypointEditBtnHintDialog$EditType0) {
        waypointActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointEditBtnHintDialog$EditType0);
    }

    public static void lambda$wyGM63tyoV4CGkbIYZc4Umm0m_c(WaypointActivity waypointActivity0, Model missionDroneCheckDialog$Model0, CompletableEmitter completableEmitter0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onActivityResult(int v, int v1, Intent intent0) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.17 extends TypeToken {
            final WaypointActivity fQi;

            com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.17(WaypointActivity waypointActivity0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onBackPressed() {
        if(this.mDrawerLayout.B(0x800003)) {
            this.mDrawerLayout.A(0x800003);
            return;
        }
        if(this.mDrawerLayout.B(0x800005)) {
            this.mDrawerLayout.A(0x800005);
            return;
        }
        this.bnS();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onDestroy() {
        WaypointSettingsManager waypointSettingsManager0 = this.fCn;
        if(waypointSettingsManager0 != null) {
            waypointSettingsManager0.destroy();
        }
        RxBus.aWN().unregister(this);
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onMultiRcControlFlightStateChanged(MultiRcAuthority multiRcAuthority0) {
        super.onMultiRcControlFlightStateChanged(multiRcAuthority0);
        if(!AircraftService.aiR()) {
            return;
        }
        if(!MultiRcManager.getInstance().Gz() && !PilotWaypointMissionOperator.getInstance().bkY()) {
            this.iR(true);
        }
    }

    public void onOverviewChange(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void sq(int v) {
    }

    private void tA(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void tB(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$View
    public void tC(int v) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.WaypointActivity.18 {
        static final int[] fCM;

        static {
        }
    }

}

