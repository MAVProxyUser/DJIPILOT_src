package com.dji.industry.pilot.upgrade2.controller.model;

import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import java.util.ArrayList;
import java.util.List;

public class FirmwareUpgradeStateModel {
    private FirmwareUpgradeStateCheckInfo cQR;
    private List gAj;

    public FirmwareUpgradeStateModel(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        this.gAj = new ArrayList();
        this.cQR = firmwareUpgradeStateCheckInfo0;
    }

    public FirmwareUpgradeStateModel(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0, List list0) {
    }

    public FirmwareUpgradeStateCheckInfo aia() {
    }

    public List bLh() {
    }
}

