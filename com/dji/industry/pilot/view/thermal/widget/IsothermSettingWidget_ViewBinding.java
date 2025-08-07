package com.dji.industry.pilot.view.thermal.widget;

import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class IsothermSettingWidget_ViewBinding implements Unbinder {
    private View gLA;
    private View gLB;
    private IsothermSettingWidget gLu;
    private View gLv;
    private View gLw;
    private View gLx;
    private View gLy;
    private View gLz;

    public IsothermSettingWidget_ViewBinding(IsothermSettingWidget isothermSettingWidget0) {
    }

    public IsothermSettingWidget_ViewBinding(IsothermSettingWidget isothermSettingWidget0, View view0) {

        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.1(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gLC.onClick(view0);
            }
        }


        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.2 extends DebouncingOnClickListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.2(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gLC.onClick(view0);
            }
        }


        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.3 implements CompoundButton.OnCheckedChangeListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.3(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
                this.gLC.onChecked(compoundButton0, z);
            }
        }


        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.4 extends DebouncingOnClickListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.4(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.5 extends DebouncingOnClickListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.5(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.6 extends DebouncingOnClickListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.6(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.7 extends DebouncingOnClickListener {
            final IsothermSettingWidget gLC;
            final IsothermSettingWidget_ViewBinding gLD;

            com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget_ViewBinding.7(IsothermSettingWidget_ViewBinding isothermSettingWidget_ViewBinding0, IsothermSettingWidget isothermSettingWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gLC.onClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        IsothermSettingWidget isothermSettingWidget0 = this.gLu;
        if(isothermSettingWidget0 != null) {
            this.gLu = null;
            isothermSettingWidget0.mZoomInBtn = null;
            isothermSettingWidget0.mZoomOutBtn = null;
            isothermSettingWidget0.mRangeSeekBar = null;
            isothermSettingWidget0.mIsothermEnableBtn = null;
            this.gLv.setOnClickListener(null);
            this.gLv = null;
            this.gLw.setOnClickListener(null);
            this.gLw = null;
            ((CompoundButton)this.gLx).setOnCheckedChangeListener(null);
            this.gLx = null;
            this.gLy.setOnClickListener(null);
            this.gLy = null;
            this.gLz.setOnClickListener(null);
            this.gLz = null;
            this.gLA.setOnClickListener(null);
            this.gLA = null;
            this.gLB.setOnClickListener(null);
            this.gLB = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

