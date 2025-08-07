package com.dji.industry.pilot.flightbase.setting.perception;

import android.view.View;
import butterknife.Unbinder;

public class PerceptionExplanationFragment_ViewBinding implements Unbinder {
    private PerceptionExplanationFragment ehx;

    public PerceptionExplanationFragment_ViewBinding(PerceptionExplanationFragment perceptionExplanationFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        PerceptionExplanationFragment perceptionExplanationFragment0 = this.ehx;
        if(perceptionExplanationFragment0 != null) {
            this.ehx = null;
            perceptionExplanationFragment0.mTabLayout = null;
            perceptionExplanationFragment0.mViewPager = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

