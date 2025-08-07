package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import android.widget.EditText;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class MissionEditCoordinateView_ViewBinding implements Unbinder {
    private MissionEditCoordinateView fXd;
    private View fXe;
    private View fXf;
    private View fXg;
    private View fXh;

    public MissionEditCoordinateView_ViewBinding(MissionEditCoordinateView missionEditCoordinateView0) {
    }

    public MissionEditCoordinateView_ViewBinding(MissionEditCoordinateView missionEditCoordinateView0, View view0) {
        this.fXd = missionEditCoordinateView0;
        missionEditCoordinateView0.mLngEdit = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A087C, "field \'mLngEdit\'", EditText.class);  // id:mission_edit_coordinate_lng_edit
        missionEditCoordinateView0.mLatEdit = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A087A, "field \'mLatEdit\'", EditText.class);  // id:mission_edit_coordinate_lat_edit
        View view1 = Utils.findRequiredView(view0, 0x7F0A02E3, "field \'mArrowUp\' and method \'onArrowUpClick\'");  // id:coordinate_adjust_view_arrow_up
        missionEditCoordinateView0.mArrowUp = (LongClickButton)Utils.castView(view1, 0x7F0A02E3, "field \'mArrowUp\'", LongClickButton.class);  // id:coordinate_adjust_view_arrow_up
        this.fXe = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(missionEditCoordinateView0) {
            final MissionEditCoordinateView fXi;
            final MissionEditCoordinateView_ViewBinding fXj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A02E0, "field \'mArrowDown\' and method \'onArrowDownClick\'");  // id:coordinate_adjust_view_arrow_down
        missionEditCoordinateView0.mArrowDown = (LongClickButton)Utils.castView(view2, 0x7F0A02E0, "field \'mArrowDown\'", LongClickButton.class);  // id:coordinate_adjust_view_arrow_down
        this.fXf = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(missionEditCoordinateView0) {
            final MissionEditCoordinateView fXi;
            final MissionEditCoordinateView_ViewBinding fXj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fXi.onArrowDownClick();
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A02E1, "field \'mArrowLeft\' and method \'onArrowLeftClick\'");  // id:coordinate_adjust_view_arrow_left
        missionEditCoordinateView0.mArrowLeft = (LongClickButton)Utils.castView(view3, 0x7F0A02E1, "field \'mArrowLeft\'", LongClickButton.class);  // id:coordinate_adjust_view_arrow_left
        this.fXg = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(missionEditCoordinateView0) {
            final MissionEditCoordinateView fXi;
            final MissionEditCoordinateView_ViewBinding fXj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view4 = Utils.findRequiredView(view0, 0x7F0A02E2, "field \'mArrowRight\' and method \'onArrowRightClick\'");  // id:coordinate_adjust_view_arrow_right
        missionEditCoordinateView0.mArrowRight = (LongClickButton)Utils.castView(view4, 0x7F0A02E2, "field \'mArrowRight\'", LongClickButton.class);  // id:coordinate_adjust_view_arrow_right
        this.fXh = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(missionEditCoordinateView0) {
            final MissionEditCoordinateView fXi;
            final MissionEditCoordinateView_ViewBinding fXj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

