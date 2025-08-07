package com.dji.industry.pilot.view;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class CommonAlertDialog_ViewBinding implements Unbinder {
    private CommonAlertDialog gGC;
    private View gGD;
    private View gGE;

    public CommonAlertDialog_ViewBinding(CommonAlertDialog commonAlertDialog0) {
    }

    public CommonAlertDialog_ViewBinding(CommonAlertDialog commonAlertDialog0, View view0) {

        class com.dji.industry.pilot.view.CommonAlertDialog_ViewBinding.1 extends DebouncingOnClickListener {
            final CommonAlertDialog gGF;
            final CommonAlertDialog_ViewBinding gGG;

            com.dji.industry.pilot.view.CommonAlertDialog_ViewBinding.1(CommonAlertDialog_ViewBinding commonAlertDialog_ViewBinding0, CommonAlertDialog commonAlertDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gGF.onClick(view0);
            }
        }


        class com.dji.industry.pilot.view.CommonAlertDialog_ViewBinding.2 extends DebouncingOnClickListener {
            final CommonAlertDialog gGF;
            final CommonAlertDialog_ViewBinding gGG;

            com.dji.industry.pilot.view.CommonAlertDialog_ViewBinding.2(CommonAlertDialog_ViewBinding commonAlertDialog_ViewBinding0, CommonAlertDialog commonAlertDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

