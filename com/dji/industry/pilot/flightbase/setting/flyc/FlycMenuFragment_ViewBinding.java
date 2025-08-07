package com.dji.industry.pilot.flightbase.setting.flyc;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class FlycMenuFragment_ViewBinding implements Unbinder {
    private FlycMenuFragment dTD;
    private View dTE;
    private View dTF;
    private View dTG;
    private View dTH;
    private View dTI;

    public FlycMenuFragment_ViewBinding(FlycMenuFragment flycMenuFragment0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final FlycMenuFragment dTJ;
            final FlycMenuFragment_ViewBinding dTK;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.1(FlycMenuFragment_ViewBinding flycMenuFragment_ViewBinding0, FlycMenuFragment flycMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final FlycMenuFragment dTJ;
            final FlycMenuFragment_ViewBinding dTK;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.2(FlycMenuFragment_ViewBinding flycMenuFragment_ViewBinding0, FlycMenuFragment flycMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.3 extends DebouncingOnClickListener {
            final FlycMenuFragment dTJ;
            final FlycMenuFragment_ViewBinding dTK;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.3(FlycMenuFragment_ViewBinding flycMenuFragment_ViewBinding0, FlycMenuFragment flycMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.4 extends DebouncingOnClickListener {
            final FlycMenuFragment dTJ;
            final FlycMenuFragment_ViewBinding dTK;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.4(FlycMenuFragment_ViewBinding flycMenuFragment_ViewBinding0, FlycMenuFragment flycMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.5 extends DebouncingOnClickListener {
            final FlycMenuFragment dTJ;
            final FlycMenuFragment_ViewBinding dTK;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment_ViewBinding.5(FlycMenuFragment_ViewBinding flycMenuFragment_ViewBinding0, FlycMenuFragment flycMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dTJ.onClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FlycMenuFragment flycMenuFragment0 = this.dTD;
        if(flycMenuFragment0 != null) {
            this.dTD = null;
            flycMenuFragment0.mGoHomeEditCell = null;
            flycMenuFragment0.mMaxHeightEditCell = null;
            flycMenuFragment0.mMaxRadiusEditorCell = null;
            flycMenuFragment0.mMaxRadiusCell = null;
            flycMenuFragment0.mFailSafeSpinnerCell = null;
            flycMenuFragment0.mSmartBackCell = null;
            flycMenuFragment0.mLowSeekCell = null;
            flycMenuFragment0.mSuperLowSeekCell = null;
            flycMenuFragment0.mOnBoardSDKCell = null;
            flycMenuFragment0.mHomeSetLayout = null;
            flycMenuFragment0.mFlightModeView = null;
            flycMenuFragment0.mScrollView = null;
            flycMenuFragment0.mUrgentStopMotorModeSpinnerCell = null;
            flycMenuFragment0.mStopMotorCaptionLayout = null;
            flycMenuFragment0.mStopMotorDescIv = null;
            flycMenuFragment0.mStopMotorCaptionTv = null;
            flycMenuFragment0.mMassCenterCell = null;
            flycMenuFragment0.rcAHomePointIv = null;
            flycMenuFragment0.rcBHomePointIv = null;
            this.dTE.setOnClickListener(null);
            this.dTE = null;
            this.dTF.setOnClickListener(null);
            this.dTF = null;
            this.dTG.setOnClickListener(null);
            this.dTG = null;
            this.dTH.setOnClickListener(null);
            this.dTH = null;
            this.dTI.setOnClickListener(null);
            this.dTI = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

