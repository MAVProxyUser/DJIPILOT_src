package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SimpleTimeFormatGPSEditView_ViewBinding implements Unbinder {
    private SimpleTimeFormatGPSEditView fZc;

    public SimpleTimeFormatGPSEditView_ViewBinding(SimpleTimeFormatGPSEditView simpleTimeFormatGPSEditView0) {
    }

    public SimpleTimeFormatGPSEditView_ViewBinding(SimpleTimeFormatGPSEditView simpleTimeFormatGPSEditView0, View view0) {
        this.fZc = simpleTimeFormatGPSEditView0;
        simpleTimeFormatGPSEditView0.mClTimeFormat = (ConstraintLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0278, "field \'mClTimeFormat\'", ConstraintLayout.class);  // id:cl_time_format
        simpleTimeFormatGPSEditView0.mEtTFLongitudeDegree = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0395, "field \'mEtTFLongitudeDegree\'", EditText.class);  // id:et_time_format_longitude_degree
        simpleTimeFormatGPSEditView0.mEtTFLongitudeMin = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0396, "field \'mEtTFLongitudeMin\'", EditText.class);  // id:et_time_format_longitude_min
        simpleTimeFormatGPSEditView0.mEtTFLongitudeSecond = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0397, "field \'mEtTFLongitudeSecond\'", EditText.class);  // id:et_time_format_longitude_second
        simpleTimeFormatGPSEditView0.mEtTFLatitudeDegree = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0392, "field \'mEtTFLatitudeDegree\'", EditText.class);  // id:et_time_format_latitude_degree
        simpleTimeFormatGPSEditView0.mEtTFLatitudeMin = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0393, "field \'mEtTFLatitudeMin\'", EditText.class);  // id:et_time_format_latitude_min
        simpleTimeFormatGPSEditView0.mEtTFLatitudeSecond = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0394, "field \'mEtTFLatitudeSecond\'", EditText.class);  // id:et_time_format_latitude_second
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

