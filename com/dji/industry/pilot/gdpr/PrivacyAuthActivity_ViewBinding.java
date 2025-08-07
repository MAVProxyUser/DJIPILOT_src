package com.dji.industry.pilot.gdpr;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class PrivacyAuthActivity_ViewBinding implements Unbinder {
    private PrivacyAuthActivity eDj;
    private View eDk;
    private View eDl;
    private View eDm;
    private View eDn;

    public PrivacyAuthActivity_ViewBinding(PrivacyAuthActivity privacyAuthActivity0) {
    }

    public PrivacyAuthActivity_ViewBinding(PrivacyAuthActivity privacyAuthActivity0, View view0) {

        class com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final PrivacyAuthActivity eDo;
            final PrivacyAuthActivity_ViewBinding eDp;

            com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.1(PrivacyAuthActivity_ViewBinding privacyAuthActivity_ViewBinding0, PrivacyAuthActivity privacyAuthActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.2 extends DebouncingOnClickListener {
            final PrivacyAuthActivity eDo;
            final PrivacyAuthActivity_ViewBinding eDp;

            com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.2(PrivacyAuthActivity privacyAuthActivity0) {
                PrivacyAuthActivity_ViewBinding.this = privacyAuthActivity_ViewBinding0;
                this.eDo = privacyAuthActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eDo.onPrivacyPolicyClick();
            }
        }


        class com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.3 extends DebouncingOnClickListener {
            final PrivacyAuthActivity eDo;
            final PrivacyAuthActivity_ViewBinding eDp;

            com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.3(PrivacyAuthActivity privacyAuthActivity0) {
                PrivacyAuthActivity_ViewBinding.this = privacyAuthActivity_ViewBinding0;
                this.eDo = privacyAuthActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.4 extends DebouncingOnClickListener {
            final PrivacyAuthActivity eDo;
            final PrivacyAuthActivity_ViewBinding eDp;

            com.dji.industry.pilot.gdpr.PrivacyAuthActivity_ViewBinding.4(PrivacyAuthActivity_ViewBinding privacyAuthActivity_ViewBinding0, PrivacyAuthActivity privacyAuthActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eDo.onImprovementBtnClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

