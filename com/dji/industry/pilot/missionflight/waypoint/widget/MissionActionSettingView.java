package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter.MissionAddedActionAdapterListener;
import com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter.OnDragItemListener;
import com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter;
import com.dji.industry.pilot.missionflight.waypoint.adapter.MissionEditActionItemModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Action;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionCamera;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionConfig;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionSettingModel;
import java.util.List;

public class MissionActionSettingView extends FrameLayout implements OnDragItemListener {
    public interface OnActionsChangeListener {
        void onActionsChange(List arg1, int arg2);
    }

    private MissionAddedActionAdapter fWa;
    private final List fWb;
    private OnActionsChangeListener fWc;
    private MissionActionChooseDialog fWd;
    private ActionSettingModel fWe;
    View mActionListLayout;
    View mAddActionBtn;
    RecyclerView mAddedActionsList;
    View mCollapseBtn;
    View mCollapseLayout;
    TextView mExpandBtn;
    private ItemTouchHelper mItemTouchHelper;

    public MissionActionSettingView(Context context0) {
        this(context0, null);
    }

    public MissionActionSettingView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionActionSettingView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter$OnDragItemListener
    public void Kkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    static ActionSettingModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView missionActionSettingView0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView missionActionSettingView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView missionActionSettingView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView missionActionSettingView0) {
        missionActionSettingView0.bvT();
    }

    static MissionAddedActionAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView missionActionSettingView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionSettingModel actionSettingModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditActionItemModel missionEditActionItemModel0) {
        if((this.fWe.bvg()) && this.fWb.size() >= this.fWe.bvh()) {
            ToastBox.dh(this.getResources().getString(0x7F111628, new Object[]{this.fWe.bvh()}));  // string:over_max_added_actions "You can only add %d actions for one waypoint."
            return;
        }
        if(missionEditActionItemModel0.btC().buR() == PilotWaypointActionType.CAMERA_MKDIR && (this.fWe.bvj())) {
            ToastBox.dh("Create Folder action can only be added once per waypoint");
            return;
        }
        this.fWa.addData(missionEditActionItemModel0);
        this.bvT();
        this.bvW();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView missionActionSettingView0, MissionEditActionItemModel missionEditActionItemModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter$OnDragItemListener
    public void btB() {
    }

    private void bvS() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionActionSettingView.1 implements MissionAddedActionAdapterListener {
            final MissionActionSettingView fWf;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionActionSettingView.1(MissionActionSettingView missionActionSettingView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter$MissionAddedActionAdapterListener
            public void Wwwwwwwww(int v, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter$MissionAddedActionAdapterListener
            public void Wwwwwwwwwwww(int v, String s) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter$MissionAddedActionAdapterListener
            public void oS(int v) {
            }
        }

    }

    private void bvT() {
        if(this.fWb.size() == 0) {
            this.bvV();
        }
        else {
            this.bvU();
        }
        this.fWa.notifyDataSetChanged();
    }

    private void bvU() {
    }

    private void bvV() {
    }

    private void bvW() {
    }

    private void initialize() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    void onCollapseList() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    void onExpandList() {
    }

    @OnClick({0x7F0A0102, 0x7F0A0082})  // id:add_action_btn
    void onShowActionList() {
        if(this.fWe == null) {
            return;
        }
        if(this.fWd == null) {
            this.fWd = new MissionActionChooseDialog(this.getContext());
            this.fWd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ChooseListener() {
                final MissionActionSettingView fWf;

                {
                    MissionActionSettingView.this = missionActionSettingView0;
                    super();
                }

                @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionActionChooseDialog$ChooseListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionConfig actionConfig0) {
                }

                @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionActionChooseDialog$ChooseListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionConfig actionConfig0, ActionCamera actionCamera0) {
                    Action action0 = new Action(actionConfig0.buR(), actionConfig0.buY(), actionCamera0.buU().getCameraIndex(), actionConfig0.getPayloadIndex(), actionConfig0.getPayloadType());
                    MissionEditActionItemModel missionEditActionItemModel0 = new MissionEditActionItemModel();
                    missionEditActionItemModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionConfig0);
                    missionEditActionItemModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(action0);
                    missionEditActionItemModel0.jw(MissionActionSettingView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView.this).bvi());
                    MissionActionSettingView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionSettingView.this, missionEditActionItemModel0);
                }
            });
        }
        if((this.fWe.bvi()) && (this.fWe.getCameras().isEmpty())) {
            ToastBox.iU(0x7F1111CE);  // string:mapping_no_camera_notice "Please choose a camera"
            return;
        }
        this.fWd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fWe);
    }

    public void setActionChangeListener(OnActionsChangeListener missionActionSettingView$OnActionsChangeListener0) {
    }
}

