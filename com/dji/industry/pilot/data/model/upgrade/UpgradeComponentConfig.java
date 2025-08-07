package com.dji.industry.pilot.data.model.upgrade;

import java.util.List;

public class UpgradeComponentConfig {
    private List mUpgradeComponentItems;
    private boolean rollback;

    public List getUpgradeComponentItems() {
    }

    public boolean isRollback() {
    }

    public void setRollback(boolean z) {
    }

    public void setUpgradeComponentItems(List list0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
        return "UpgradeComponentConfig{rollback=" + this.rollback + ", mUpgradeComponentItems=" + this.mUpgradeComponentItems + '}';
    }
}

