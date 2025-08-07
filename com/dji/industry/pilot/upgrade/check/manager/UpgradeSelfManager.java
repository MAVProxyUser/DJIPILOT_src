package com.dji.industry.pilot.upgrade.check.manager;

public class UpgradeSelfManager {
    static class LazyHolder {
        private static UpgradeSelfManager gtm;

        static {
        }

        static UpgradeSelfManager bGK() {
            return LazyHolder.gtm;
        }
    }

    private boolean gtl;

    private UpgradeSelfManager() {
    }

    UpgradeSelfManager(com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager.1 upgradeSelfManager$10) {
    }

    public static UpgradeSelfManager getInstance() {
    }

    public boolean isUpgrading() {
        return this.gtl;
    }

    public void kG(boolean z) {
    }

    class com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager.1 {
    }

}

