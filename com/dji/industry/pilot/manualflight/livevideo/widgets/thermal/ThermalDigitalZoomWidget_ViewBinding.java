package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class ThermalDigitalZoomWidget_ViewBinding implements Unbinder {
    private ThermalDigitalZoomWidget ftk;
    private View ftl;
    private View ftm;

    public ThermalDigitalZoomWidget_ViewBinding(ThermalDigitalZoomWidget thermalDigitalZoomWidget0) {
    }

    public ThermalDigitalZoomWidget_ViewBinding(ThermalDigitalZoomWidget thermalDigitalZoomWidget0, View view0) {
        this.ftk = thermalDigitalZoomWidget0;
        thermalDigitalZoomWidget0.mZoomText = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1172, "field \'mZoomText\'", TextView.class);  // id:zoom_tv
        View view1 = Utils.findRequiredView(view0, 0x7F0A0682, "field \'mUpLevelBtn\' and method \'onClickUp\'");  // id:level_up
        thermalDigitalZoomWidget0.mUpLevelBtn = (ImageView)Utils.castView(view1, 0x7F0A0682, "field \'mUpLevelBtn\'", ImageView.class);  // id:level_up
        this.ftl = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(thermalDigitalZoomWidget0) {
            final ThermalDigitalZoomWidget ftn;
            final ThermalDigitalZoomWidget_ViewBinding fto;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0681, "field \'mDownLevelBtn\' and method \'onClickDown\'");  // id:level_down
        thermalDigitalZoomWidget0.mDownLevelBtn = (ImageView)Utils.castView(view2, 0x7F0A0681, "field \'mDownLevelBtn\'", ImageView.class);  // id:level_down
        this.ftm = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(thermalDigitalZoomWidget0) {
            final ThermalDigitalZoomWidget ftn;
            final ThermalDigitalZoomWidget_ViewBinding fto;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        thermalDigitalZoomWidget0.mDisplayModeTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0349, "field \'mDisplayModeTv\'", TextView.class);  // id:display_mode_tv
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

