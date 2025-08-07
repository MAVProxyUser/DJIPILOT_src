package com.dji.industry.pilot.missionflight.mapping.checklist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.SimpleClickListener;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.flightbase.checklist.compass.CompassDialogManager;
import com.dji.industry.pilot.missionflight.common.checklist.MissionCheckItemView;
import com.dji.industry.pilot.missionflight.common.checklist.MissionCheckListItemModel;
import com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionCheckListWaylineInfoLayout;
import com.dji.industry.pilot.utils.Navigator;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.ui.utils.ViewUtils;
import java.util.ArrayList;
import java.util.List;

public class MappingCheckListView extends LinearLayout implements OnItemSelectedListener, View {
    public interface EventListener {
        void Pg();

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction arg1);

        void bnZ();

        void boa();

        void cancel();

        void i(float arg1);

        void iT(boolean arg1);

        void retry();

        void start();
    }

    private static final String TAG;
    WaypointSettingsManager fCn;
    private boolean fEQ;
    private static final int fFf;
    static final int fFg;
    private boolean fFh;
    private int fFi;
    private int fFj;
    private String fFk;
    private boolean fFl;
    MappingCheckListPresenter fFm;
    private EventListener fFn;
    private MappingCheckStatusAdapter fFo;
    MissionCheckItemView mBatteryCell;
    TextView mBottomCell;
    android.view.View mBottomCellContainer;
    TextView mCancelOrRetryBtn;
    RecyclerView mCheckStatusList;
    android.view.View mCreateFolderView;
    SpinnerCell mEndMissionActionCell;
    MissionCheckItemView mFlightModeCell;
    TextView mFolderCreateHint;
    EditText mFolderNameText;
    android.view.View mFolderWarningView;
    MissionCheckListWaylineInfoLayout mMissionWaylineInfoLayout;
    SpinnerCell mOutOfControlActionCell;
    MissionCheckRouteSpeedCell mRouteSpeedCell;
    private float mSpeed;
    MissionCheckItemView mTakeOffCell;
    android.view.View mUploadProgressStateLayout;
    TextView mUploadStatePercentTv;
    TextView mUploadStateTv;
    ProgressBar mUploadingBar;

    public MappingCheckListView(Context context0) {
    }

    public MappingCheckListView(Context context0, AttributeSet attributeSet0) {
    }

    private void Kkkkkkkkkkk(String s, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel mappingCheckListModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
        if(waypointMissionFinishedAction0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mEndMissionActionCell, waypointMissionFinishedAction0.value());
        }
    }

    static MappingCheckStatusAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListView mappingCheckListView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckListItemModel missionCheckListItemModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckListItemModel missionCheckListItemModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckListItemModel missionCheckListItemModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrepareState prepareState0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void ab(List list0) {
    }

    private void atQ() {
    }

    private void bpF() {
        ButterKnife.bind(this);
        this.mRouteSpeedCell.setVisibility(8);
        this.mRouteSpeedCell.setValueChangedListener(new -..Lambda.MappingCheckListView.A6dlFQ2e_sOd3PMsq8MI5RehpAU(this));
        this.fFo = new MappingCheckStatusAdapter(new ArrayList());
        this.mCheckStatusList.setAdapter(this.fFo);
        this.mCheckStatusList.addOnItemTouchListener(new SimpleClickListener() {
            final MappingCheckListView fFp;

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemLongClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
            }
        });
        this.mFolderNameText.setOnEditorActionListener(new -..Lambda.MappingCheckListView.vqBLUbAqXxSJYi_VlAxtEn4DaNs(this));
    }

    private void bpG() {
    }

    public void bpH() {
    }

    public void bpI() {
    }

    private void bpJ() {
    }

    private void bpK() {
    }

    private void bpL() {
    }

    private void bpM() {
    }

    private void bpN() {
        LogUtil.saveLog("MissionCheckListView", "showWrongState");
        this.mBottomCellContainer.setVisibility(8);
        this.setEditEnabled(true);
    }

    private void bpO() {
    }

    private CameraIndex bpP() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void bpa() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void bpb() {
        Navigator.aP(this.getContext());
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void bpc() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void bpd() {
        ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 4, 0x7F110194, "");  // string:camera_format_sd_card_success "SD Card Formatting Completed"
        this.fFm.bpD();
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void bpe() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void bpf() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void iW(boolean z) {
        if(z) {
            CompassDialogManager.getInstance().Ooooooooooo(this.getContext());
            return;
        }
        ToastBox.iU(0x7F1100E1);  // string:app_check_aircraft_connection "Please check if the aircraft is connected."
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void iX(boolean z) {
    }

    public void iZ(boolean z) {
        this.fFm.iZ(z);
    }

    public static void lambda$A6dlFQ2e_sOd3PMsq8MI5RehpAU(MappingCheckListView mappingCheckListView0, float f, boolean z) {
        mappingCheckListView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, z);
    }

    public static boolean lambda$vqBLUbAqXxSJYi_VlAxtEn4DaNs(MappingCheckListView mappingCheckListView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    void onBottomTextClick() {
    }

    void onCancelClick() {
    }

    @OnClick({0x7F0A022C})  // id:cancel_upload_btn
    void onCancelUploadClick() {
        if(com.dji.industry.pilot.utils.ViewUtils.xs(0x7F0A022C)) {  // id:cancel_upload_btn
            return;
        }
        EventListener mappingCheckListView$EventListener0 = this.fFn;
        if(mappingCheckListView$EventListener0 == null) {
            return;
        }
        if(this.fFl) {
            this.bpJ();
            this.fFn.bnZ();
            this.fEQ = true;
            this.fFm.jP(this.mFolderNameText.getText().toString());
            return;
        }
        mappingCheckListView$EventListener0.Pg();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void reset() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListContract$View
    public void sA(int v) {
    }

    private void sF(int v) {
    }

    private void setEditEnabled(boolean z) {
    }

    public void setMissionCheckListViewListener(EventListener mappingCheckListView$EventListener0) {
        this.fFn = mappingCheckListView$EventListener0;
    }

    public void setValue(MappingCheckListModel mappingCheckListModel0) {
    }

    private void sometimesNaive(float f) {
    }
}

