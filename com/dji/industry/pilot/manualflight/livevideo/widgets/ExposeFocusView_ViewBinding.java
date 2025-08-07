package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pilot.view.OffsetVSeekBar;

public class ExposeFocusView_ViewBinding implements Unbinder {
    private ExposeFocusView fdE;

    public ExposeFocusView_ViewBinding(ExposeFocusView exposeFocusView0) {
    }

    public ExposeFocusView_ViewBinding(ExposeFocusView exposeFocusView0, View view0) {
        this.fdE = exposeFocusView0;
        exposeFocusView0.mExposeVSeekBar = (OffsetVSeekBar)Utils.findRequiredViewAsType(view0, 0x7F0A03AC, "field \'mExposeVSeekBar\'", OffsetVSeekBar.class);  // id:expose_level_seekbar
        exposeFocusView0.mExposeFocusIv = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0725, "field \'mExposeFocusIv\'", ImageView.class);  // id:livevideo_expose_focus_iv
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

