package com.dji.industry.pilot.active;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class VerifyMobileActivity_ViewBinding implements Unbinder {
    private View csB;
    private View csC;
    private VerifyMobileActivity ctn;

    public VerifyMobileActivity_ViewBinding(VerifyMobileActivity verifyMobileActivity0) {
    }

    public VerifyMobileActivity_ViewBinding(VerifyMobileActivity verifyMobileActivity0, View view0) {

        class com.dji.industry.pilot.active.VerifyMobileActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final VerifyMobileActivity cto;
            final VerifyMobileActivity_ViewBinding ctp;

            com.dji.industry.pilot.active.VerifyMobileActivity_ViewBinding.1(VerifyMobileActivity verifyMobileActivity0) {
                VerifyMobileActivity_ViewBinding.this = verifyMobileActivity_ViewBinding0;
                this.cto = verifyMobileActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.active.VerifyMobileActivity_ViewBinding.2 extends DebouncingOnClickListener {
            final VerifyMobileActivity cto;
            final VerifyMobileActivity_ViewBinding ctp;

            com.dji.industry.pilot.active.VerifyMobileActivity_ViewBinding.2(VerifyMobileActivity_ViewBinding verifyMobileActivity_ViewBinding0, VerifyMobileActivity verifyMobileActivity0) {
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

