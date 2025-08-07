package dji.internal.version.component;

import dji.internal.version.DJIModelUpgradePackList.DJIUpgradePack;
import dji.internal.version.DJIModelUpgradePackList;
import dji.internal.version.DJIVersionBaseComponent;
import dji.midware.data.manager.P3.DataEvent;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIVersionP4RcComponent extends DJIVersionBaseComponent {
    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack dJIModelUpgradePackList$DJIUpgradePack0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIModelUpgradePackList dJIModelUpgradePackList0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String[] dhd() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String getComponentName() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        if(dji.internal.version.component.DJIVersionP4RcComponent.1.bHJ[dataEvent0.ordinal()] == 1) {
            this.dhh();
        }
    }

    class dji.internal.version.component.DJIVersionP4RcComponent.1 {
        static final int[] bHJ;

        static {
        }
    }

}

