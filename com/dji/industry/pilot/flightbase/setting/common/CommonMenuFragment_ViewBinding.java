package com.dji.industry.pilot.flightbase.setting.common;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class CommonMenuFragment_ViewBinding implements Unbinder {
    private View dQA;
    private View dQB;
    private View dQC;
    private View dQD;
    private View dQE;
    private CommonMenuFragment dQy;
    private View dQz;

    public CommonMenuFragment_ViewBinding(CommonMenuFragment commonMenuFragment0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final CommonMenuFragment dQF;
            final CommonMenuFragment_ViewBinding dQG;

            com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.1(CommonMenuFragment_ViewBinding commonMenuFragment_ViewBinding0, CommonMenuFragment commonMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final CommonMenuFragment dQF;
            final CommonMenuFragment_ViewBinding dQG;

            com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.2(CommonMenuFragment_ViewBinding commonMenuFragment_ViewBinding0, CommonMenuFragment commonMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.3 extends DebouncingOnClickListener {
            final CommonMenuFragment dQF;
            final CommonMenuFragment_ViewBinding dQG;

            com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.3(CommonMenuFragment_ViewBinding commonMenuFragment_ViewBinding0, CommonMenuFragment commonMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.4 extends DebouncingOnClickListener {
            final CommonMenuFragment dQF;
            final CommonMenuFragment_ViewBinding dQG;

            com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.4(CommonMenuFragment commonMenuFragment0) {
                CommonMenuFragment_ViewBinding.this = commonMenuFragment_ViewBinding0;
                this.dQF = commonMenuFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.5 extends DebouncingOnClickListener {
            final CommonMenuFragment dQF;
            final CommonMenuFragment_ViewBinding dQG;

            com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.5(CommonMenuFragment commonMenuFragment0) {
                CommonMenuFragment_ViewBinding.this = commonMenuFragment_ViewBinding0;
                this.dQF = commonMenuFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.6 extends DebouncingOnClickListener {
            final CommonMenuFragment dQF;
            final CommonMenuFragment_ViewBinding dQG;

            com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment_ViewBinding.6(CommonMenuFragment_ViewBinding commonMenuFragment_ViewBinding0, CommonMenuFragment commonMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        CommonMenuFragment commonMenuFragment0 = this.dQy;
        if(commonMenuFragment0 != null) {
            this.dQy = null;
            commonMenuFragment0.mSpinnerCell = null;
            commonMenuFragment0.mHdMapSwitchCell = null;
            commonMenuFragment0.mShowRouteSwitchCell = null;
            commonMenuFragment0.mShowGPSSwitchCell = null;
            commonMenuFragment0.mLedTextCell = null;
            commonMenuFragment0.mECSBeepingCell = null;
            commonMenuFragment0.mRenameCell = null;
            this.dQz.setOnClickListener(null);
            this.dQz = null;
            this.dQA.setOnClickListener(null);
            this.dQA = null;
            this.dQB.setOnClickListener(null);
            this.dQB = null;
            this.dQC.setOnClickListener(null);
            this.dQC = null;
            this.dQD.setOnClickListener(null);
            this.dQD = null;
            this.dQE.setOnClickListener(null);
            this.dQE = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

