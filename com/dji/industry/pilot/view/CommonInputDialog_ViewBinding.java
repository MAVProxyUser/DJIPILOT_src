package com.dji.industry.pilot.view;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class CommonInputDialog_ViewBinding implements Unbinder {
    private CommonInputDialog gGI;
    private View gGJ;
    private View gGK;

    public CommonInputDialog_ViewBinding(CommonInputDialog commonInputDialog0) {
    }

    public CommonInputDialog_ViewBinding(CommonInputDialog commonInputDialog0, View view0) {

        class com.dji.industry.pilot.view.CommonInputDialog_ViewBinding.1 extends DebouncingOnClickListener {
            final CommonInputDialog gGL;
            final CommonInputDialog_ViewBinding gGM;

            com.dji.industry.pilot.view.CommonInputDialog_ViewBinding.1(CommonInputDialog_ViewBinding commonInputDialog_ViewBinding0, CommonInputDialog commonInputDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.view.CommonInputDialog_ViewBinding.2 extends DebouncingOnClickListener {
            final CommonInputDialog gGL;
            final CommonInputDialog_ViewBinding gGM;

            com.dji.industry.pilot.view.CommonInputDialog_ViewBinding.2(CommonInputDialog commonInputDialog0) {
                CommonInputDialog_ViewBinding.this = commonInputDialog_ViewBinding0;
                this.gGL = commonInputDialog0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gGL.onClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

