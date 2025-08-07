package com.dji.industry.pilot.flightbase.checklist.sdcard;

import android.view.View;
import butterknife.internal.DebouncingOnClickListener;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout_ViewBinding;

public class SDCardStatusWidget_ViewBinding extends BaseCheckListItemLayout_ViewBinding {
    private View dur;
    private SDCardStatusWidget dwZ;

    public SDCardStatusWidget_ViewBinding(SDCardStatusWidget sDCardStatusWidget0) {
    }

    public SDCardStatusWidget_ViewBinding(SDCardStatusWidget sDCardStatusWidget0, View view0) {

        class com.dji.industry.pilot.flightbase.checklist.sdcard.SDCardStatusWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final SDCardStatusWidget dxa;
            final SDCardStatusWidget_ViewBinding dxb;

            com.dji.industry.pilot.flightbase.checklist.sdcard.SDCardStatusWidget_ViewBinding.1(SDCardStatusWidget sDCardStatusWidget0) {
                SDCardStatusWidget_ViewBinding.this = sDCardStatusWidget_ViewBinding0;
                this.dxa = sDCardStatusWidget0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout_ViewBinding
    public void unbind() {
    }
}

