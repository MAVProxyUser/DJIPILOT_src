package com.dji.industry.pilot.homepage.upgrade;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class UpgradeDialog_ViewBinding implements Unbinder {
    private UpgradeDialog eMi;
    private View eMj;
    private View eMk;

    public UpgradeDialog_ViewBinding(UpgradeDialog upgradeDialog0) {
    }

    public UpgradeDialog_ViewBinding(UpgradeDialog upgradeDialog0, View view0) {

        class com.dji.industry.pilot.homepage.upgrade.UpgradeDialog_ViewBinding.1 extends DebouncingOnClickListener {
            final UpgradeDialog eMl;
            final UpgradeDialog_ViewBinding eMm;

            com.dji.industry.pilot.homepage.upgrade.UpgradeDialog_ViewBinding.1(UpgradeDialog_ViewBinding upgradeDialog_ViewBinding0, UpgradeDialog upgradeDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eMl.onClick(view0);
            }
        }


        class com.dji.industry.pilot.homepage.upgrade.UpgradeDialog_ViewBinding.2 extends DebouncingOnClickListener {
            final UpgradeDialog eMl;
            final UpgradeDialog_ViewBinding eMm;

            com.dji.industry.pilot.homepage.upgrade.UpgradeDialog_ViewBinding.2(UpgradeDialog_ViewBinding upgradeDialog_ViewBinding0, UpgradeDialog upgradeDialog0) {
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

