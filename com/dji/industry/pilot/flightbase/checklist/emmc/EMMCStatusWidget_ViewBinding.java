package com.dji.industry.pilot.flightbase.checklist.emmc;

import android.view.View;
import butterknife.internal.DebouncingOnClickListener;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout_ViewBinding;

public class EMMCStatusWidget_ViewBinding extends BaseCheckListItemLayout_ViewBinding {
    private EMMCStatusWidget duq;
    private View dur;

    public EMMCStatusWidget_ViewBinding(EMMCStatusWidget eMMCStatusWidget0) {
    }

    public EMMCStatusWidget_ViewBinding(EMMCStatusWidget eMMCStatusWidget0, View view0) {

        class com.dji.industry.pilot.flightbase.checklist.emmc.EMMCStatusWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final EMMCStatusWidget dus;
            final EMMCStatusWidget_ViewBinding dut;

            com.dji.industry.pilot.flightbase.checklist.emmc.EMMCStatusWidget_ViewBinding.1(EMMCStatusWidget_ViewBinding eMMCStatusWidget_ViewBinding0, EMMCStatusWidget eMMCStatusWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout_ViewBinding
    public void unbind() {
        if(this.duq != null) {
            this.duq = null;
            this.dur.setOnClickListener(null);
            this.dur = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

