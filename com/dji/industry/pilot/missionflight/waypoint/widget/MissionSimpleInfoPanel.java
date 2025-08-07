package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;

public class MissionSimpleInfoPanel extends RelativeLayout {
    public interface OnMissionControlListener {
        void bsK();

        void onClickCancel();

        void onClickSave();
    }

    private MissionWorkMode dro;
    private boolean drp;
    private GoAroundStep drq;
    private OnMissionControlListener fYr;
    private boolean fYs;
    ImageView mCancelBtn;
    TextView mNextBtn;
    TextView mPhotosContent;
    ImageView mSaveBtn;
    TextView mWaypointsContent;

    public MissionSimpleInfoPanel(Context context0) {
    }

    public MissionSimpleInfoPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MissionSimpleInfoPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ED() {
        if(this.dro == null) {
            this.setVisibility(8);
            return;
        }
        switch(com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel.1.drs[this.dro.ordinal()]) {
            case 1: {
                this.setVisibility(0);
                if(this.drp) {
                    this.mNextBtn.setVisibility(0);
                    this.mSaveBtn.setVisibility(8);
                }
                else {
                    this.mNextBtn.setVisibility(8);
                    this.mSaveBtn.setVisibility(0);
                }
                this.mCancelBtn.setVisibility(8);
                this.mPhotosContent.setVisibility(0);
                return;
            }
            case 2: {
                break;
            }
            default: {
                this.setVisibility(8);
                return;
            }
        }
        if(this.drq == GoAroundStep.WORKING) {
            this.setVisibility(0);
            this.mNextBtn.setVisibility(8);
            this.mSaveBtn.setVisibility(0);
            this.mCancelBtn.setVisibility(8);
            return;
        }
        if(this.drq == GoAroundStep.PREPARE) {
            this.setVisibility(0);
            this.mNextBtn.setVisibility(8);
            this.mSaveBtn.setVisibility(8);
            this.mCancelBtn.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0, boolean z, boolean z1) {
    }

    private void init() {
        MissionSimpleInfoPanel.inflate(this.getContext(), 0x7F0D01FF, this);  // layout:mission_simple_info_panel
        ButterKnife.bind(this);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    void onClickCancel() {
    }

    void onClickNextButton() {
    }

    void onClickSave() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_wpm_overview_change")}, thread = EventThread.MAIN_THREAD)
    public void onOverviewChange(Overview overview0) {
        if(overview0 != null) {
            this.uu(overview0.bqE());
            this.uv(overview0.getPhotoCount());
        }
    }

    public void setGoAroundStep(GoAroundStep goAroundStep0) {
    }

    public void setMissionControlListener(OnMissionControlListener missionSimpleInfoPanel$OnMissionControlListener0) {
    }

    private void uu(int v) {
    }

    private void uv(int v) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel.1 {
        static final int[] drs;

        static {
            com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel.1.drs = new int[MissionWorkMode.values().length];
            try {
                com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel.1.drs[MissionWorkMode.EDIT_ON_FLY.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.missionflight.waypoint.widget.MissionSimpleInfoPanel.1.drs[MissionWorkMode.EDIT_GO_AROUND.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

