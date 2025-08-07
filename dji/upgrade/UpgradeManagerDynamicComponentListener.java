package dji.upgrade;

import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;

public interface UpgradeManagerDynamicComponentListener {
    void onUpgradeComponent(UpgradeComponent arg1, UpgradeDynamicComponentChangeState arg2);
}

