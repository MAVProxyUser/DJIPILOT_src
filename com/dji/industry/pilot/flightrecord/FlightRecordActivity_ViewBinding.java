package com.dji.industry.pilot.flightrecord;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.mikepenz.iconics.view.IconicsImageView;

public class FlightRecordActivity_ViewBinding implements Unbinder {
    private FlightRecordActivity ezj;
    private View ezk;
    private View ezl;

    public FlightRecordActivity_ViewBinding(FlightRecordActivity flightRecordActivity0) {
        this(flightRecordActivity0, flightRecordActivity0.getWindow().getDecorView());
    }

    public FlightRecordActivity_ViewBinding(FlightRecordActivity flightRecordActivity0, View view0) {
        this.ezj = flightRecordActivity0;
        flightRecordActivity0.mUsernameTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0441, "field \'mUsernameTv\'", TextView.class);  // id:flight_record_view_username
        View view1 = Utils.findRequiredView(view0, 0x7F0A042A, "field \'mSyncSettingsIv\' and method \'onViewClicked\'");  // id:flight_record_sync_settings
        flightRecordActivity0.mSyncSettingsIv = (IconicsImageView)Utils.castView(view1, 0x7F0A042A, "field \'mSyncSettingsIv\'", IconicsImageView.class);  // id:flight_record_sync_settings
        this.ezk = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(flightRecordActivity0) {
            final FlightRecordActivity ezm;
            final FlightRecordActivity_ViewBinding ezn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        flightRecordActivity0.mUserAvatarIv = (IconicsImageView)Utils.findRequiredViewAsType(view0, 0x7F0A043F, "field \'mUserAvatarIv\'", IconicsImageView.class);  // id:flight_record_user_avatar
        flightRecordActivity0.mGrowthOfValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0411, "field \'mGrowthOfValueTv\'", TextView.class);  // id:flight_record_growth_of_value_tv
        flightRecordActivity0.mUserLevelBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0426, "field \'mUserLevelBar\'", ProgressBar.class);  // id:flight_record_profile_level_bar
        flightRecordActivity0.mUserLevelTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0422, "field \'mUserLevelTv\'", TextView.class);  // id:flight_record_level_tv
        flightRecordActivity0.mFlightRecordLeftLy = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0421, "field \'mFlightRecordLeftLy\'", LinearLayout.class);  // id:flight_record_left_ly
        View view2 = Utils.findRequiredView(view0, 0x7F0A0440, "method \'onViewClicked\'");  // id:flight_record_view_back
        this.ezl = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(flightRecordActivity0) {
            final FlightRecordActivity ezm;
            final FlightRecordActivity_ViewBinding ezn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

