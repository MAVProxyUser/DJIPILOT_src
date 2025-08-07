package dji.internal.version.component;

import dji.internal.version.DJIModelUpgradePackList.DJIUpgradePack;
import dji.internal.version.DJIModelUpgradePackList;
import dji.internal.version.DJIVersionBaseComponent;
import dji.midware.data.manager.P3.ServiceManager;
import java.util.ArrayList;

public class DJIVersionOSMOMobileComponent extends DJIVersionBaseComponent {
    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack dJIModelUpgradePackList$DJIUpgradePack0) {
        return dJIModelUpgradePackList$DJIUpgradePack0 == null ? null : dJIModelUpgradePackList$DJIUpgradePack0.version;
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIModelUpgradePackList dJIModelUpgradePackList0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String[] dhd() {
    }

    protected boolean dht() {
        return ServiceManager.getInstance().isConnected();
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String getComponentName() {
    }
}

