package com.dji.industry.pilot.upgrade2.check.banner;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class UpgradeTipBannerView_ViewBinding implements Unbinder {
    private UpgradeTipBannerView gyS;
    private View gyT;

    public UpgradeTipBannerView_ViewBinding(UpgradeTipBannerView upgradeTipBannerView0) {
    }

    public UpgradeTipBannerView_ViewBinding(UpgradeTipBannerView upgradeTipBannerView0, View view0) {

        class com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerView_ViewBinding.1 extends DebouncingOnClickListener {
            final UpgradeTipBannerView gyU;
            final UpgradeTipBannerView_ViewBinding gyV;

            com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerView_ViewBinding.1(UpgradeTipBannerView_ViewBinding upgradeTipBannerView_ViewBinding0, UpgradeTipBannerView upgradeTipBannerView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gyU.onClickDetail();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

