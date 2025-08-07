package com.dji.industry.pilot.missionflight.strip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.exception.WaypointException;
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
import com.dji.industry.pilot.missionflight.strip.map.StripMapPanel;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionCheckListDialog;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil.DialogCompletionCallback;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionUploadToastDialog;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.view.SwappableLayout.Behavior;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import io.reactivex.CompletableObserver;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class StripActivity extends BaseFpvActivity implements View.OnClickListener, View {
    private static final String TAG;
    private Disposable dMB;
    private SimpleDialog dUG;
    private MissionWorkMode dro;
    private MissionExecutionProgressPanel fCC;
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
    private Button fJr;
    private StripMapPanel fJs;
    Presenter fJt;
    private StripComponent fJu;
    private Handler mHandler;

    private void Illll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void Wwwwwwwwww(Bundle bundle0) {
    }

    static void Wwwwwwwwwww(StripActivity stripActivity0) {
        stripActivity0.brh();
    }

    static CompositeDisposable Wwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static ControlButtonContainer Wwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static StripMapPanel Wwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwww(StripActivity stripActivity0) {
        return stripActivity0.mCompositeDisposable;
    }

    static MissionExecutionProgressPanel Wwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
        return stripActivity0.mCompositeDisposable;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static Button Wwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
        return stripActivity0.fJr;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static MappingCheckListView Wwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
        stripActivity0.bnN();
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static MissionCheckListDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogCompletionCallback missionDialogUtil$DialogCompletionCallback0, DialogCompletionCallback missionDialogUtil$DialogCompletionCallback1) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MissionType missionType0, long v) {
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0, SimpleDialog simpleDialog0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0, Disposable disposable0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0, Throwable throwable0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripActivity stripActivity0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecuteState executeState0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.1 implements EventListener {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.1(StripActivity stripActivity0) {
            }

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

            public static void lambda$MHfXuzz2xTq_rshsqoVqu_KTD2w(com.dji.industry.pilot.missionflight.strip.StripActivity.1 stripActivity$10) {
            }

            public static void lambda$PEsD-aEA1aBEXQjOVmqmmS9F3vA(com.dji.industry.pilot.missionflight.strip.StripActivity.1 stripActivity$10) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void retry() {

                class com.dji.industry.pilot.missionflight.strip.StripActivity.1.1 implements CompletableObserver {
                    final com.dji.industry.pilot.missionflight.strip.StripActivity.1 fJw;

                    com.dji.industry.pilot.missionflight.strip.StripActivity.1.1(com.dji.industry.pilot.missionflight.strip.StripActivity.1 stripActivity$10) {
                    }

                    @Override  // io.reactivex.CompletableObserver
                    public void onComplete() {
                    }

                    @Override  // io.reactivex.CompletableObserver
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // io.reactivex.CompletableObserver
                    public void onSubscribe(Disposable disposable0) {
                        StripActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJw.fJv, disposable0);
                        StripActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJw.fJv).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
                    }
                }

            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView$EventListener
            public void start() {
                this.fJv.bnO();
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrepareState prepareState0) {
        LogUtil.d("StripActivity", "updatePrepareState: " + prepareState0.getState());
        MappingCheckListView mappingCheckListView0 = this.fCG;
        if(mappingCheckListView0 != null) {
            mappingCheckListView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(prepareState0);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public int aXU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public boolean aXV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void aXW() {
        super.aXW();
        ImageView imageView0 = (ImageView)this.findViewById(0x7F0A0F93);  // id:toolbar_back_home
        imageView0.setImageResource(0x7F0805FC);  // drawable:mission_back_library
        imageView0.setOnClickListener(this);
        this.fCx = (ControlButtonContainer)this.findViewById(0x7F0A01BC);  // id:button_panel
        this.fCy = (RelativeLayout)this.findViewById(0x7F0A047A);  // id:fpv_main_container
        this.fCy.setBackgroundResource(0x7F060140);  // color:gray_highlight
        this.fCz = (Button)this.findViewById(0x7F0A0E7F);  // id:start_btn
        this.fJr = (Button)this.findViewById(0x7F0A0379);  // id:edit_btn
        this.fCz.setOnClickListener(this);
        this.fJr.setOnClickListener(this);
        this.findViewById(0x7F0A0C0F).setOnClickListener(this);  // id:save_btn
        this.findViewById(0x7F0A09E5).setOnClickListener(this);  // id:pause_btn
        this.findViewById(0x7F0A0E96).setOnClickListener(this);  // id:stop_btn
        this.findViewById(0x7F0A0B75).setOnClickListener(this);  // id:resume_btn
        this.findViewById(0x7F0A0C52).setOnClickListener(this);  // id:select_cancel_btn
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public Behavior aYF() {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.11 extends BaseSwapBehavior {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.11(StripActivity stripActivity0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, ViewState swappableLayout$ViewState0) {
            }

            @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity$BaseSwapBehavior
            public boolean aM(android.view.View view0) {
                return super.aM(view0);
            }
        }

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

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void bnE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void bnF() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void bnG() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public Single bnH() {
        return MissionDialogUtil.Uuuuu(this);
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public Single bnI() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void bnJ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void bnK() {
    }

    private void bnL() {
    }

    private void bnM() {
        this.fJt.boc().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final StripActivity fJv;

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

    private void bnN() {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.6 implements CompletableObserver {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.6(StripActivity stripActivity0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                LogUtil.d("StripActivity", "onComplete: loadMission");
                StripActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJv).setEnabled(true);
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

        class com.dji.industry.pilot.missionflight.strip.StripActivity.7 implements CompletableObserver {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.7(StripActivity stripActivity0) {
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

        class com.dji.industry.pilot.missionflight.strip.StripActivity.8 implements CompletableObserver {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.8() {
                StripActivity.this = stripActivity0;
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
                StripActivity.this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        }

    }

    private void bnQ() {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.9 implements CompletableObserver {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.9() {
                StripActivity.this = stripActivity0;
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
                StripActivity.Wwwwwwwwwwwwwww(StripActivity.this).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        }

    }

    private void bnR() {
        MissionDialogUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.StripActivity.2u5OwH8CcblPTvIaLnj9tJd2k_4(this));
    }

    private void bnS() {
    }

    private void bnT() {
    }

    private void bnY() {
    }

    public StripComponent brg() {
    }

    private void brh() {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.3 implements CompletableObserver {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.3() {
                StripActivity.this = stripActivity0;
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

    private void bri() {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.5 implements CompletableObserver {
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.5() {
                StripActivity.this = stripActivity0;
                super();
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                StripActivity.Wwwwwwwwwwwwwwwwwwwwww(StripActivity.this).setEnabled(true);
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private void brj() {
        Navigator.ar(this);
    }

    private void brk() {
    }

    private void brl() {
        this.fJt.bkU().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final StripActivity fJv;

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

    private void brm() {
    }

    private void handleError(Throwable throwable0) {
        if((throwable0 instanceof WaypointException)) {
            switch(((WaypointException)throwable0).getWaypointMissionError()) {
                case AIRCRAFT_NOT_CONNECTED: {
                    this.jJ(throwable0.getMessage());
                    return;
                }
                case WRONG_WAYPOINT_MISSION_STATE: {
                    this.jK(throwable0.getMessage());
                    return;
                }
                case NAME_EXISTS: 
                case NAME_IS_EMPTY: 
                case NAME_IS_TOO_LONG: {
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
        if(!(throwable0 instanceof MissionInternalException) && throwable0 != null) {
            ToastBox.dh(throwable0.getMessage());
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void iQ(boolean z) {
        int v = 8;
        if(this.fCH) {
            ControlButtonContainer controlButtonContainer0 = this.fCx;
            if(z) {
                v = 0;
            }
            controlButtonContainer0.setVisibility(v);
            return;
        }
        this.fCx.setVisibility(8);
    }

    private void iR(boolean z) {

        class com.dji.industry.pilot.missionflight.strip.StripActivity.4 implements CompletableObserver {
            final boolean fCN;
            final StripActivity fJv;

            com.dji.industry.pilot.missionflight.strip.StripActivity.4(StripActivity stripActivity0, boolean z) {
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

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void jI(String s) {
    }

    public void jJ(String s) {
    }

    public void jK(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void jl(boolean z) {
    }

    public static void lambda$2u5OwH8CcblPTvIaLnj9tJd2k_4(StripActivity stripActivity0) {
    }

    public static void lambda$HOkKMbPe9S7jpAWhPdxTegfhkdw(StripActivity stripActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        stripActivity0.Illll(materialDialog0, dialogAction0);
    }

    public static void lambda$W3HKm-i14IGwDe4iezER72jMhP8(StripActivity stripActivity0) {
    }

    public static void lambda$_o-3RZ9Ljupcv43q7bfGjTkwKCg(StripActivity stripActivity0) {
    }

    public static void lambda$gAVvX4ZAwZNAeZQh9whD1c2k5XM(StripActivity stripActivity0) {
    }

    public static void lambda$ivu9VwmOkF5turcnpxdThHY7QAE(StripActivity stripActivity0) {
    }

    public static void lambda$qlKCFERPDod_rjj72U-iFnzY0PQ(StripActivity stripActivity0) {
        stripActivity0.brk();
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
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onMultiRcControlFlightStateChanged(MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
        if(this.dro == MissionWorkMode.EDIT) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dro);
            return;
        }
        super.showLiveVideo(liveVideoStream0, liveVideoStream1);
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void sq(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$View
    public void sr(int v) {
    }
}

