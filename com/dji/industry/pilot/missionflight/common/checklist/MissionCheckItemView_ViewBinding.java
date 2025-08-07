package com.dji.industry.pilot.missionflight.common.checklist;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class MissionCheckItemView_ViewBinding implements Unbinder {
    private MissionCheckItemView fvQ;
    private View fvR;

    public MissionCheckItemView_ViewBinding(MissionCheckItemView missionCheckItemView0) {
    }

    public MissionCheckItemView_ViewBinding(MissionCheckItemView missionCheckItemView0, View view0) {
        this.fvQ = missionCheckItemView0;
        missionCheckItemView0.mTitleTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0884, "field \'mTitleTv\'", TextView.class);  // id:mission_execution_check_item_title
        View view1 = Utils.findRequiredView(view0, 0x7F0A0882, "field \'mBtn\' and method \'onButtonClick\'");  // id:mission_execution_check_item_btn
        missionCheckItemView0.mBtn = (Button)Utils.castView(view1, 0x7F0A0882, "field \'mBtn\'", Button.class);  // id:mission_execution_check_item_btn
        this.fvR = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(missionCheckItemView0) {
            final MissionCheckItemView fvS;
            final MissionCheckItemView_ViewBinding fvT;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fvS.onButtonClick();
            }
        });
        missionCheckItemView0.mContentTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0883, "field \'mContentTv\'", TextView.class);  // id:mission_execution_check_item_content
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

