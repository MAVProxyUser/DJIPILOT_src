package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.injection.ActivityScope;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.Provides;

public class FirmwareUpgradeModule {
    private View gBk;

    public FirmwareUpgradeModule(View firmwareUpgradeContract$View0) {
    }

    @ActivityScope
    @Provides
    public ComponentVersionHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManagerDataRepository keyManagerDataRepository0, CameraRepository cameraRepository0) {
        return new ComponentVersionHelper(keyManagerDataRepository0, cameraRepository0);
    }

    public Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0, FirmwareAutoTestManager firmwareAutoTestManager0, UpgradeSelfRepository upgradeSelfRepository0) {
    }

    public View bLU() {
    }
}

