package com.dji.industry.pilot.flightbase.setting.onboard.fragments;

import android.view.View;
import butterknife.Unbinder;

public class OnBoardLocalConfigFragment_ViewBinding implements Unbinder {
    private OnBoardLocalConfigFragment efM;

    public OnBoardLocalConfigFragment_ViewBinding(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        OnBoardLocalConfigFragment onBoardLocalConfigFragment0 = this.efM;
        if(onBoardLocalConfigFragment0 != null) {
            this.efM = null;
            onBoardLocalConfigFragment0.mOnBoardLocalConfigRv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

