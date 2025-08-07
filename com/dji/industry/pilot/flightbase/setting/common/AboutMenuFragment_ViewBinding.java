package com.dji.industry.pilot.flightbase.setting.common;

import android.view.View;
import butterknife.Unbinder;

public class AboutMenuFragment_ViewBinding implements Unbinder {
    private AboutMenuFragment dQu;

    public AboutMenuFragment_ViewBinding(AboutMenuFragment aboutMenuFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        AboutMenuFragment aboutMenuFragment0 = this.dQu;
        if(aboutMenuFragment0 != null) {
            this.dQu = null;
            aboutMenuFragment0.mAppVerCell = null;
            aboutMenuFragment0.mRcVerCell = null;
            aboutMenuFragment0.mBsVerCell = null;
            aboutMenuFragment0.mGimbal1VerCell = null;
            aboutMenuFragment0.mGimbal2VerCell = null;
            aboutMenuFragment0.mGimbal3VerCell = null;
            aboutMenuFragment0.mCamera1VerCell = null;
            aboutMenuFragment0.mXT2CameraVerCell = null;
            aboutMenuFragment0.mCamera2VerCell = null;
            aboutMenuFragment0.mCamera3VerCell = null;
            aboutMenuFragment0.mSkyport1Version = null;
            aboutMenuFragment0.mSkyport2Version = null;
            aboutMenuFragment0.mSkyport3Version = null;
            aboutMenuFragment0.mSkyport1Sn = null;
            aboutMenuFragment0.mSkyport2Sn = null;
            aboutMenuFragment0.mSkyport3Sn = null;
            aboutMenuFragment0.mFlycSerialCell = null;
            aboutMenuFragment0.mFlycRidSerialCell = null;
            aboutMenuFragment0.mRcSerialCell = null;
            aboutMenuFragment0.mRtkSerialCell = null;
            aboutMenuFragment0.mBatterVersionLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

