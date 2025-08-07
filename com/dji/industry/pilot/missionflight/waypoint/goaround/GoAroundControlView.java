package com.dji.industry.pilot.missionflight.waypoint.goaround;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.widget.ToastBox;

public class GoAroundControlView extends RelativeLayout implements GoAroundControl {
    public interface GoAroundStepListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep arg1, boolean arg2);

        void onCancelGoAround();
    }

    TextView cancelControlBtn;
    RelativeLayout endPointControlView;
    TextView endPointPreBtn;
    TextView endPointStartBtn;
    private GoAroundStepListener fRd;
    private GoAroundStep fRe;
    private boolean fRf;
    private int fRg;
    private int fRh;
    private int fRi;
    CheckBox startPointCheckbox;
    TextView startPointControlBtn;
    RelativeLayout startPointControlView;
    TextView tipsView;
    TextView tipsViewIndex;
    View tipsViewLayout;

    public GoAroundControlView(Context context0) {
        super(context0);
        this.fRe = GoAroundStep.WAIT_SELECT_START_POINT;
        this.fRf = true;
        this.init();
    }

    public GoAroundControlView(Context context0, AttributeSet attributeSet0) {
    }

    public GoAroundControlView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fRe = GoAroundStep.WAIT_SELECT_START_POINT;
        this.fRf = true;
        this.init();
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoAroundStep goAroundStep0, int v, int v1) {
    }

    private void aDS() {
        switch(com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView.1.fRj[this.fRe.ordinal()]) {
            case 1: {
                this.setVisibility(0);
                this.tipsViewLayout.setVisibility(0);
                this.tipsView.setText(0x7F112129);  // string:waypoint_go_around_start_tip "Tap a waypoint to set it as the start point 
                                                    // for flight route editing"
                this.tipsViewIndex.setText("1");
                this.startPointControlView.setVisibility(0);
                this.cancelControlBtn.setVisibility(0);
                this.endPointControlView.setVisibility(8);
                this.startPointControlBtn.setEnabled(false);
                this.startPointControlBtn.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getContext(), 0x7F060389));  // color:white
                this.startPointCheckbox.setVisibility(8);
                return;
            }
            case 2: {
                this.setVisibility(0);
                this.startPointControlView.setVisibility(0);
                this.cancelControlBtn.setVisibility(0);
                this.endPointControlView.setVisibility(8);
                this.startPointControlBtn.setEnabled(true);
                this.startPointControlBtn.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getContext(), 0x7F060158));  // color:hms_faq_text_header_darker
                this.startPointCheckbox.setVisibility(0);
                return;
            }
            case 3: {
                this.setVisibility(0);
                this.tipsViewLayout.setVisibility(0);
                this.tipsView.setText(0x7F112123);  // string:waypoint_go_around_end_tip "Tap a waypoint to set as the end point of the 
                                                    // flight route"
                this.tipsViewIndex.setText("2");
                this.startPointControlView.setVisibility(8);
                this.cancelControlBtn.setVisibility(8);
                this.endPointControlView.setVisibility(0);
                this.endPointStartBtn.setEnabled(false);
                return;
            }
            case 4: {
                this.setVisibility(0);
                this.startPointControlView.setVisibility(8);
                this.cancelControlBtn.setVisibility(8);
                this.endPointControlView.setVisibility(0);
                this.endPointStartBtn.setEnabled(true);
                return;
            }
            default: {
                this.setVisibility(8);
                return;
            }
        }
    }

    private boolean btF() {
    }

    private void init() {
        GoAroundControlView.inflate(this.getContext(), 0x7F0D033F, this);  // layout:view_go_around_control
        ButterKnife.bind(this);
    }

    public void onCancelControl() {
    }

    public void onNextStep(View view0) {
    }

    public void onPreStep(View view0) {
    }

    public void onStartEdit(View view0) {
    }

    public void onStartPointCheckChange(CompoundButton compoundButton0, boolean z) {
    }

    private void setGoAroundStep(GoAroundStep goAroundStep0) {
        this.fRe = goAroundStep0;
        if(this.fRe == GoAroundStep.WAIT_SELECT_START_POINT) {
            this.fRf = true;
            this.startPointCheckbox.setChecked(true);
        }
        this.aDS();
    }

    public void setListener(GoAroundStepListener goAroundControlView$GoAroundStepListener0) {
    }

    public void tB(int v) {
        if(v <= this.fRg) {
            ToastBox.iT(0x7F112121);  // string:waypoint_go_around_end_point_after_s "Select a waypoint following the start 
                                      // point to set as the end point"
        }
    }

    public void tC(int v) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView.1 {
        static final int[] fRj;

        static {
        }
    }

}

